package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.ApplyErrorCode;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.abtest.ImEnterGroupApplySetting;
import com.ss.android.ugc.aweme.im.abtest.ImPublicGroupSupportMultipleChoiceApplyExp;
import com.ss.android.ugc.aweme.im.group.api.model.common.GroupOwnerABConstantsKt;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lsm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561090Lsm extends ViewModel {
    public static final /* synthetic */ int h = 0;
    public final String a;
    public final int b;
    public final MutableLiveData<C557170LmS> c;
    public final MutableLiveData<List<Long>> d;
    public final MutableLiveData<Boolean> e;
    public final TransmitHandler f;
    public InterfaceC557150LmQ g;

    public C561090Lsm() {
        this("", "");
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.g = null;
    }

    public final boolean al1() {
        int size;
        List<Long> value = this.d.getValue();
        if (value != null) {
            size = value.size();
        } else {
            size = 0;
        }
        if (size < Yk1()) {
            return false;
        }
        return true;
    }

    public final boolean hl1() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.a);
        if (ImPublicGroupSupportMultipleChoiceApplyExp.LIZ() && ConversationExtKt.LLILZ(conversationLJII)) {
            return true;
        }
        return false;
    }

    public final int Yk1() {
        int size;
        List<Object> adapterData;
        InterfaceC557150LmQ interfaceC557150LmQ = this.g;
        if (interfaceC557150LmQ != null && (adapterData = interfaceC557150LmQ.getAdapterData()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : adapterData) {
                if (obj instanceof C561140Lsr) {
                    arrayList.add(obj);
                }
            }
            size = arrayList.size();
        } else {
            size = 0;
        }
        return Math.min(this.b, size);
    }

    public final boolean Zk1() {
        String conversationId;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.a);
        if (!ConversationExtKt.LLILZ(conversationLJII) || !GroupOwnerABConstantsKt.LIZIZ(conversationLJII)) {
            return false;
        }
        C1838840xqJ.LIZIZ.LIZJ().LJIIIIZZ();
        C531960Kmt c531960Kmt = C531960Kmt.LIZ;
        if (conversationLJII != null) {
            conversationId = conversationLJII.getConversationId();
        } else {
            conversationId = null;
        }
        if (!((Boolean) c531960Kmt.LIZIZ(conversationId, GroupOwnerABConstantsKt.LJIIIZ)).booleanValue()) {
            return false;
        }
        return true;
    }

    public static boolean el1(Integer num) {
        int value = ApplyErrorCode.APPLY_SUCCESS.getValue();
        if (num == null || num.intValue() != value) {
            int value2 = ApplyErrorCode.UPDATE_STATUS_ERR.getValue();
            if (num == null || num.intValue() != value2) {
                int value3 = ApplyErrorCode.APPLY_NOT_EXIST.getValue();
                if (num == null || num.intValue() != value3) {
                    int value4 = ApplyErrorCode.CONV_SWITCH_CLOSED.getValue();
                    if (num == null || num.intValue() != value4) {
                        int value5 = ApplyErrorCode.USER_ALREADY_IN_GROUP.getValue();
                        if (num == null || num.intValue() != value5) {
                            int value6 = ApplyErrorCode.CALLBACK_NO_NEED_AUDIT.getValue();
                            if (num == null || num.intValue() != value6) {
                                int value7 = ApplyErrorCode.APPLY_CONVERSATION_NOT_FOUND.getValue();
                                if (num != null && num.intValue() == value7) {
                                    return true;
                                }
                                return false;
                            }
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void fl1(C561140Lsr c561140Lsr, List<Object> list) {
        List<Object> adapterData;
        InterfaceC557150LmQ interfaceC557150LmQ;
        InterfaceC557150LmQ interfaceC557150LmQ2 = this.g;
        if (interfaceC557150LmQ2 != null && (adapterData = interfaceC557150LmQ2.getAdapterData()) != null) {
            int i = 0;
            for (Object obj : adapterData) {
                if ((obj instanceof C561140Lsr) && ((C561140Lsr) obj).LJ == c561140Lsr.LJ) {
                    if (i >= 0 && (interfaceC557150LmQ = this.g) != null) {
                        interfaceC557150LmQ.LLLLLILLIL(i, list);
                        return;
                    }
                    return;
                }
                i++;
            }
        }
    }

    public C561090Lsm(String conversationId, String enterFrom) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = conversationId;
        this.b = ((ImEnterGroupApplySetting.Config) ImEnterGroupApplySetting.LIZIZ.getValue()).getMultipleChoiceCount();
        this.c = new MutableLiveData<>(new C557170LmS(0));
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>(Boolean.FALSE);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "EnterGroupReviewViewModel_<init>_mainThreadHandler");
        this.f = transmitHandler;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        r8.remove(java.lang.Long.valueOf(r9));
        r4 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void il1(java.util.List<? extends java.lang.Object> r13, boolean r14) {
        /*
            r12 = this;
            java.lang.String r0 = "list"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            androidx.lifecycle.MutableLiveData<java.util.List<java.lang.Long>> r0 = r12.d
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L15
            java.util.List r8 = kotlin.collections.CollectionsKt.toMutableList(r0)
            if (r8 != 0) goto L1a
        L15:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L1a:
            androidx.lifecycle.MutableLiveData<java.util.List<java.lang.Long>> r0 = r12.d
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            r5 = 0
            r3 = 0
            if (r0 == 0) goto L67
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r0)
            if (r0 == 0) goto L67
            java.util.Iterator r11 = r0.iterator()
            r4 = 0
        L31:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L69
            java.lang.Object r0 = r11.next()
            java.lang.Number r0 = (java.lang.Number) r0
            long r9 = r0.longValue()
            java.util.Iterator r7 = r13.iterator()
        L45:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L5e
            java.lang.Object r6 = r7.next()
            boolean r0 = r6 instanceof X.C561140Lsr
            if (r0 == 0) goto L45
            r0 = r6
            X.0Lsr r0 = (X.C561140Lsr) r0
            long r1 = r0.LJ
            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r0 != 0) goto L45
            if (r6 != 0) goto L31
        L5e:
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            r8.remove(r0)
            r4 = 1
            goto L31
        L67:
            r4 = 0
            goto L70
        L69:
            if (r4 == 0) goto L70
            androidx.lifecycle.MutableLiveData<java.util.List<java.lang.Long>> r0 = r12.d
            r0.setValue(r8)
        L70:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.ENTER_GROUP_REVIEW
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateData needAdapterNotify:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", selectDataUpdate:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r5)
            androidx.lifecycle.MutableLiveData<X.0LmS> r1 = r12.c
            X.0LmS r0 = new X.0LmS
            if (r4 == 0) goto L94
            r3 = 1
        L94:
            r0.<init>(r3, r13)
            r1.setValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C561090Lsm.il1(java.util.List, boolean):void");
    }

    public final void bl1(String selectType, int i, C561140Lsr c561140Lsr) {
        String str;
        String str2;
        Member member;
        Intrinsics.checkNotNullParameter(selectType, "selectType");
        if (c561140Lsr == null) {
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.a);
        String strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
        String strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII);
        String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
        String str3 = "";
        if (strLJJLIIIJLLLLLLLZ == null) {
            strLJJLIIIJLLLLLLLZ = "";
        }
        String conversationId = this.a;
        if (conversationLJII != null && (member = conversationLJII.getMember()) != null && member.getRole() == GroupRole.OWNER.getValue()) {
            str = "group_owner";
        } else {
            str = "group_manager";
        }
        String str4 = c561140Lsr.LIZIZ;
        if (str4 != null) {
            str3 = str4;
        }
        boolean zIsNonNullOrEmpty = IMExtensionsKt.isNonNullOrEmpty(c561140Lsr.LJIILL);
        String str5 = C1848800y6N.LIZ;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("select_type", selectType);
        c1849320y7D.LJIL(i, "status");
        c1849320y7D.LJJIFFI("group_category", strLJJJI);
        c1849320y7D.LJJIFFI("group_create_type", strLJJJJ);
        c1849320y7D.LJJIFFI("group_create_type_new", strLJJLIIIJLLLLLLLZ);
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("chat_authority", str);
        c1849320y7D.LJJIFFI("to_user_id", str3);
        if (zIsNonNullOrEmpty) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c1849320y7D.LJJIFFI("is_show_group_entry_answer", str2);
        C1866710yZG.LJFF("im_confirm_apply_enter_group", c1849320y7D.builder());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void gl1(X.C561140Lsr r7, com.bytedance.im.core.model.IMError r8, boolean r9) {
        /*
            r6 = this;
            r4 = 1
            r3 = 0
            if (r8 == 0) goto La9
            int r1 = r8.getStatus()
            com.bytedance.im.core.proto.ApplyErrorCode r0 = com.bytedance.im.core.proto.ApplyErrorCode.USER_ALREADY_IN_GROUP
            int r0 = r0.getValue()
            if (r1 != r0) goto La6
            r0 = 1
        L11:
            r5 = 12
            if (r0 == 0) goto L58
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131837407(0x7f1141df, float:1.9308008E38)
            X.C1745020vOz.LIZIZ(r1, r0, r3, r5)
            com.bytedance.im.core.proto.ApplyStatusCode r0 = com.bytedance.im.core.proto.ApplyStatusCode.AGREE
            r7.LJFF = r0
        L23:
            if (r9 == 0) goto L34
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1[r3] = r0
            java.util.List r0 = kotlin.collections.CollectionsKt.mutableListOf(r1)
            r6.fl1(r7, r0)
        L34:
            if (r8 == 0) goto L56
            int r0 = r8.getStatus()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L3e:
            boolean r0 = el1(r0)
            if (r0 == 0) goto L52
            if (r9 == 0) goto L53
            r2 = 300(0x12c, double:1.48E-321)
        L48:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r6.f
            X.0LmR r0 = new X.0LmR
            r0.<init>(r6, r7)
            r1.postDelayed(r0, r2)
        L52:
            return
        L53:
            r2 = 0
            goto L48
        L56:
            r0 = 0
            goto L3e
        L58:
            if (r8 == 0) goto La9
            int r1 = r8.getStatus()
            com.bytedance.im.core.proto.ApplyErrorCode r0 = com.bytedance.im.core.proto.ApplyErrorCode.USER_NO_PERMISSION
            int r0 = r0.getValue()
            if (r1 != r0) goto L71
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131837411(0x7f1141e3, float:1.9308016E38)
            X.C1745020vOz.LIZIZ(r1, r0, r3, r5)
            goto L23
        L71:
            int r1 = r8.getStatus()
            com.bytedance.im.core.proto.ApplyErrorCode r0 = com.bytedance.im.core.proto.ApplyErrorCode.UPDATE_STATUS_ERR
            int r0 = r0.getValue()
            if (r1 != r0) goto La9
            int r0 = com.ss.android.ugc.aweme.im.sdk.group.review.EnterGroupReviewViewHolder.x
            java.lang.String r0 = r8.LJI
            int r1 = X.C561210Lsy.LIZ(r0)
            com.bytedance.im.core.proto.ApplyStatusCode r2 = com.bytedance.im.core.proto.ApplyStatusCode.DENY
            int r0 = r2.getValue()
            if (r1 != r0) goto L9a
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131837406(0x7f1141de, float:1.9308006E38)
            X.C1745020vOz.LIZIZ(r1, r0, r3, r5)
            r7.LJFF = r2
            goto L23
        L9a:
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131837409(0x7f1141e1, float:1.9308012E38)
            X.C1745020vOz.LIZIZ(r1, r0, r3, r5)
            goto L23
        La6:
            r0 = 0
            goto L11
        La9:
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            X.C398470Fd4.LIZJ(r0, r8, r4)
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C561090Lsm.gl1(X.0Lsr, com.bytedance.im.core.model.IMError, boolean):void");
    }

    public final void cl1(boolean z, boolean z2, boolean z3, Long l, IMError iMError, String str, Integer num, long j) {
        String statusMsg;
        Integer numValueOf;
        String logId;
        String str2;
        String str3;
        C561220Lsz c561220Lsz = C561220Lsz.LIZIZ;
        String str4 = this.a;
        if (num == null) {
            if (iMError != null) {
                num = Integer.valueOf(iMError.getStatus());
                statusMsg = iMError.getStatusMsg();
                numValueOf = Integer.valueOf(iMError.getCode());
                logId = iMError.getLogId();
            } else {
                num = null;
                statusMsg = null;
                numValueOf = null;
                logId = null;
            }
        } else if (iMError != null) {
            statusMsg = iMError.getStatusMsg();
            numValueOf = Integer.valueOf(iMError.getCode());
            logId = iMError.getLogId();
        } else {
            statusMsg = null;
            numValueOf = null;
            logId = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(logId) && logId != null) {
            str = logId;
        }
        c561220Lsz.getClass();
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, str4);
        C561120Lsp.LIZIZ(interfaceC559030LpSLIZLLL, str4);
        C1849320y7D c1849320y7DLJJIFFI = interfaceC559030LpSLIZLLL.LJJIFFI(Scene.SCENE_SERVICE, "scene_setting_apply_approve");
        if (z) {
            str2 = "v1/conversation/ack_apply";
        } else {
            str2 = "v1/conversation/multi_ack_apply";
        }
        c1849320y7DLJJIFFI.LJJIFFI(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str2);
        String str5 = ProfileManager.VERSION;
        if (!z2) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        c1849320y7DLJJIFFI.LJJIFFI("is_agree", str3);
        if (!z3) {
            str5 = "0";
        }
        c1849320y7DLJJIFFI.LJJIFFI("is_success", str5);
        c1849320y7DLJJIFFI.LJI(l, "apply_id");
        c1849320y7DLJJIFFI.LJI(num, "status_code");
        c1849320y7DLJJIFFI.LJJIFFI("status_message", statusMsg);
        c1849320y7DLJJIFFI.LJI(numValueOf, "error_code");
        c1849320y7DLJJIFFI.LJJIFFI("action_id", str);
        c1849320y7DLJJIFFI.LJIJJLI(j, "duration");
        c1849320y7DLJJIFFI.LJJIFFI("ext", null);
        C561100Lsn.LIZ(c1849320y7DLJJIFFI, "im_group_monitor_api");
    }
}
