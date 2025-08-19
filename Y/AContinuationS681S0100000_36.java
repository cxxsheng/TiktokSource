package Y;

import X.AbstractC1859050yMu;
import X.AbstractC2246591Cpi;
import X.C15AS;
import X.C1718820uij;
import X.C1745020vOz;
import X.C1824700xTV;
import X.C1836420xmP;
import X.C1837350xnu;
import X.C1838840xqJ;
import X.C1849320y7D;
import X.C1859830yOA;
import X.C1866710yZG;
import X.C568800MCl;
import X.InterfaceC1836980xnJ;
import Y.ACListenerS23S1300000_8;
import Y.ACListenerS58S1200000_8;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.view.MotionEventCompat;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.xr.impl.notification.MissCallNotificationUtils;
import com.bytedance.android.xr.xrsdk_api.model.VoipMissCallInfo;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.livefansgroupownerinvite.LiveFansGroupOwnerInviteCellUI;
import com.ss.android.ugc.aweme.im.feedguide.BeSharedPromoteFeedImShareGuidePresenter;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordV2Helper;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.PwdState;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseGroupEditDialog;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ui.BaseChatProfileGroupChatRenameDialog;
import com.ss.android.ugc.aweme.im.sdk.detail.model.GroupShareInfo;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupNameEditDialog;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.ImFastReplyFragment;
import com.ss.android.ugc.aweme.im.sdk.notification.reform.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lab.ui.DouLabActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public class AContinuationS681S0100000_36 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            case 10:
                return then$10(this, task);
            case 11:
                return then$11(this, task);
            case 12:
                return then$12(this, task);
            case 13:
                return then$13(this, task);
            case 14:
                return then$14(this, task);
            case 15:
                return then$15(this, task);
            case 16:
                return then$16(this, task);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return then$17(this, task);
            case 18:
                return then$18(this, task);
            case 19:
                return then$19(this, task);
            case 20:
                return then$20(this, task);
            case 21:
                return then$21(this, task);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return then$22(this, task);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return then$23(this, task);
            case 24:
                return then$24(this, task);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return then$25(this, task);
            case 26:
                return then$26(this, task);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return then$27(this, task);
            case 28:
                return then$28(this, task);
            case 29:
                return then$29(this, task);
            case 30:
                return then$30(this, task);
            case 31:
                return then$31(this, task);
            case 32:
                return then$32(this, task);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return then$33(this, task);
            default:
                return null;
        }
    }

    public AContinuationS681S0100000_36(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$1(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        return Boolean.valueOf(((FollowTopBarLogic) aContinuationS681S0100000_36.l0).requestToHide());
    }

    public static final Object then$22(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        ((ImFastReplyFragment) aContinuationS681S0100000_36.l0).cleanDraft();
        return Unit.INSTANCE;
    }

    public static final Object then$23(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        ((ImFastReplyFragment) aContinuationS681S0100000_36.l0).dismissDialog();
        return Unit.INSTANCE;
    }

    public static final Object then$24(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        ((ImFastReplyFragment) aContinuationS681S0100000_36.l0).cleanDraft();
        return Unit.INSTANCE;
    }

    public static final Object then$25(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        ((ImFastReplyFragment) aContinuationS681S0100000_36.l0).dismissDialog();
        return Unit.INSTANCE;
    }

    public static final Object then$26(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        NotificationManager.LJFF((AbstractC2246591Cpi) aContinuationS681S0100000_36.l0);
        return Unit.INSTANCE;
    }

    public static final Object then$27(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        NotificationManager.LJFF((AbstractC2246591Cpi) aContinuationS681S0100000_36.l0);
        return Unit.INSTANCE;
    }

    public static final Object then$30(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        ((DouLabActivity) aContinuationS681S0100000_36.l0).X3();
        return null;
    }

    public static final Object then$6(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        ((BeSharedPromoteFeedImShareGuidePresenter) aContinuationS681S0100000_36.l0).checkAndBindUserAndShowBtn();
        return Unit.INSTANCE;
    }

    public static final Object then$10(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) aContinuationS681S0100000_36.l0;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.addAll((Collection) task.getResult());
            return null;
        }
        IMLog.LIZJ("imSharedUserList is null,不符合预期");
        return null;
    }

    public static final Object then$11(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) aContinuationS681S0100000_36.l0;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.addAll(0, (Collection) task.getResult());
            return null;
        }
        IMLog.LIZJ("imSharedUserList is null,不符合预期");
        return null;
    }

    public static final Object then$16(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        ((BaseGroupEditDialog) aContinuationS681S0100000_36.l0).getInput().requestFocus();
        ((BaseGroupEditDialog) aContinuationS681S0100000_36.l0).showKeyBoard();
        return null;
    }

    public static final Object then$17(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) aContinuationS681S0100000_36.l0;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.addAll((Collection) task.getResult());
            return null;
        }
        IMLog.LIZJ("imSharedUserList is null,不符合预期");
        return null;
    }

    public static final Object then$18(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) aContinuationS681S0100000_36.l0;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.addAll(0, (Collection) task.getResult());
            return null;
        }
        IMLog.LIZJ("imSharedUserList is null,不符合预期");
        return null;
    }

    public static final Object then$19(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) aContinuationS681S0100000_36.l0;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.addAll((Collection) task.getResult());
            return null;
        }
        IMLog.LIZJ("imSharedUserList is null,不符合预期");
        return null;
    }

    public static final Object then$20(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        DmtEditText dmtEditText = ((BaseChatProfileGroupChatRenameDialog) aContinuationS681S0100000_36.l0).mInput;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInput");
            dmtEditText = null;
        }
        dmtEditText.requestFocus();
        ((BaseChatProfileGroupChatRenameDialog) aContinuationS681S0100000_36.l0).showKeyBoard();
        return null;
    }

    public static final Object then$4(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        return ((Continuation) aContinuationS681S0100000_36.l0).then(Task.forResult(task.getResult()));
    }

    public static final Object then$5(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        return ((Continuation) aContinuationS681S0100000_36.l0).then(Task.forResult(task.getResult()));
    }

    public static final Object then$7(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        CopyOnWriteArrayList<FastShareTarget> copyOnWriteArrayList = ((BeSharedPromoteFeedImShareGuidePresenter) aContinuationS681S0100000_36.l0).imSharedUserList;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.addAll(0, (Collection) task.getResult());
            return null;
        }
        IMLog.LIZJ("imSharedUserList is null,不符合预期");
        return null;
    }

    public static final Object then$8(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        CopyOnWriteArrayList<FastShareTarget> copyOnWriteArrayList = ((BeSharedPromoteFeedImShareGuidePresenter) aContinuationS681S0100000_36.l0).imSharedUserList;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.addAll((Collection) task.getResult());
            return null;
        }
        IMLog.LIZJ("imSharedUserList is null,不符合预期");
        return null;
    }

    public static final Object then$9(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) aContinuationS681S0100000_36.l0;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.addAll((Collection) task.getResult());
            return null;
        }
        IMLog.LIZJ("imSharedUserList is null,不符合预期");
        return null;
    }

    public static final Object then$0(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        Map linkedHashMap = (Map) task.getResult();
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        for (VoipMissCallInfo voipMissCallInfo : (List) aContinuationS681S0100000_36.l0) {
            MissCallNotificationUtils missCallNotificationUtils = MissCallNotificationUtils.LIZ;
            C1824700xTV c1824700xTV = (C1824700xTV) linkedHashMap.get(voipMissCallInfo.getSecUid());
            missCallNotificationUtils.getClass();
            MissCallNotificationUtils.LIZ(voipMissCallInfo, c1824700xTV);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$21(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        EventBusWrapper.post(new C1718820uij(4));
        DmtEditText dmtEditText = ((GroupNameEditDialog) aContinuationS681S0100000_36.l0).mNameEdit;
        if (dmtEditText != null) {
            dmtEditText.requestFocus();
            ((GroupNameEditDialog) aContinuationS681S0100000_36.l0).showKeyBoard();
            return null;
        }
        return null;
    }

    public static final Object then$31(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        if (task.isCompleted()) {
            AObjectS326S0100000_36 aObjectS326S0100000_36 = (AObjectS326S0100000_36) aContinuationS681S0100000_36.l0;
            Object result = task.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
            aObjectS326S0100000_36.LIZ$0((List) result);
        } else if (task.isFaulted()) {
            Exception error = task.getError();
            Intrinsics.checkNotNullExpressionValue(error, "getError(...)");
            IMLog.e(error);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043 A[PHI: r1
      0x0043: PHI (r1v4 java.lang.String) = (r1v2 java.lang.String), (r1v5 java.lang.String) binds: [B:16:0x0041, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$28(Y.AContinuationS681S0100000_36 r4, bolts.Task r5) {
        /*
            com.im.platform.PlatformAbility r2 = com.im.platform.PlatformAbility.LIZIZ
            com.im.platform.aweme.ug.IShareAbility r1 = r2.getShare()
            java.lang.Object r0 = r4.l0
            X.0y1j r0 = (X.C1845920y1j) r0
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r0.LIZJ
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r1.extractAwemeFromSharePackage(r0)
            java.lang.Object r0 = r4.l0
            X.0y1j r0 = (X.C1845920y1j) r0
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r0.LIZJ
            java.lang.String r4 = ""
            if (r0 == 0) goto L28
            android.os.Bundle r1 = r0.getExtras()
            if (r1 == 0) goto L28
            java.lang.String r0 = "enter_from"
            java.lang.String r3 = r1.getString(r0)
            if (r3 != 0) goto L29
        L28:
            r3 = r4
        L29:
            X.0xse r1 = r2.getJingxuanBiz()
            r0 = 0
            boolean r0 = r1.LIZ(r3, r0)
            if (r0 == 0) goto L53
            X.0xse r2 = r2.getJingxuanBiz()
            if (r5 == 0) goto L40
            java.lang.String r1 = r5.getAid()
            if (r1 != 0) goto L43
        L40:
            r1 = r4
            if (r5 == 0) goto L50
        L43:
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.getAuthor()
            if (r0 == 0) goto L50
            java.lang.String r0 = r0.getUid()
            if (r0 == 0) goto L50
            r4 = r0
        L50:
            r2.LIZIZ(r3, r1, r4)
        L53:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS681S0100000_36.then$28(Y.AContinuationS681S0100000_36, bolts.Task):java.lang.Object");
    }

    public static final Object then$29(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        int size;
        if (((Number) ((Function0) aContinuationS681S0100000_36.l0).invoke()).intValue() == 0) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(C1859830yOA.LJIIIIZZ().d ? 1 : 0, "has_callback");
            c1849320y7D.LJIL(C1859830yOA.LJIIIIZZ().e ? 1 : 0, "has_sdk_data_in_map");
            Map<String, AbstractC1859050yMu> map = C1859830yOA.LJIIIIZZ().f;
            if (map != null) {
                size = ((ConcurrentHashMap) map).size();
            } else {
                size = 0;
            }
            c1849320y7D.LJIL(size, "session_map_data_size");
            C1866710yZG.LJFF("im_sdk_conv_list_query_error", c1849320y7D.builder());
        }
        return Unit.INSTANCE;
    }

    public static final Object then$13(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        boolean z;
        String errorMsg;
        String str;
        BaseResponse baseResponse;
        if (task != null && task.isCompleted()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (baseResponse = (BaseResponse) task.getResult()) != null && baseResponse.status_code == 0) {
            ((GroupInvitePasswordV2Helper) aContinuationS681S0100000_36.l0).LIZIZ((GroupShareInfo) task.getResult());
        } else {
            IMExtKt.setValueSafely(((GroupInvitePasswordV2Helper) aContinuationS681S0100000_36.l0).LJ, TuplesKt.to(PwdState.FAILED, null));
            GroupInvitePasswordV2Helper groupInvitePasswordV2Helper = (GroupInvitePasswordV2Helper) aContinuationS681S0100000_36.l0;
            groupInvitePasswordV2Helper.LJII = "get_token_net_fail";
            groupInvitePasswordV2Helper.LJIIIIZZ = Integer.valueOf(IMExtKt.LIZLLL(task.getError()));
            GroupInvitePasswordV2Helper groupInvitePasswordV2Helper2 = (GroupInvitePasswordV2Helper) aContinuationS681S0100000_36.l0;
            C15AS network = PlatformAbility.LIZIZ.getNetwork();
            Exception error = task.getError();
            Intrinsics.checkNotNullExpressionValue(error, "getError(...)");
            groupInvitePasswordV2Helper2.LJIIIZ = Integer.valueOf(network.LIZIZ(error));
            String str2 = "";
            if (!(task.getError() instanceof ApiServerException)) {
                errorMsg = "";
            } else {
                Exception error2 = task.getError();
                Intrinsics.checkNotNull(error2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
                errorMsg = ((ApiServerException) error2).getErrorMsg();
                Intrinsics.checkNotNullExpressionValue(errorMsg, "getErrorMsg(...)");
            }
            if (TextUtils.isEmpty(errorMsg)) {
                BaseResponse baseResponse2 = (BaseResponse) task.getResult();
                if (baseResponse2 != null && (str = baseResponse2.status_msg) != null) {
                    str2 = str;
                }
                errorMsg = str2;
            }
            if (!StringsKt__StringsKt.isBlank(errorMsg)) {
                C1745020vOz.LJIIIIZZ(((GroupInvitePasswordV2Helper) aContinuationS681S0100000_36.l0).LIZ, errorMsg, 0, 12);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$15(Y.AContinuationS681S0100000_36 r7, bolts.Task r8) throws android.content.res.Resources.NotFoundException {
        /*
            boolean r0 = r8.isCompleted()
            r6 = 0
            if (r0 == 0) goto L51
            java.lang.Object r0 = r8.getResult()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r8.getResult()
            com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyResponse r0 = (com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyResponse) r0
            com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyInfo r5 = r0.getGroupVerifyInfo()
        L17:
            if (r5 == 0) goto Le7
            java.util.List r0 = r5.getEntryLimit()
            r4 = 1
            if (r0 == 0) goto Lc1
            java.util.List r0 = r5.getEntryLimit()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lc1
            java.util.List r0 = r5.getEntryLimit()
            if (r0 == 0) goto L85
            java.util.Iterator r1 = r0.iterator()
        L37:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L85
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.im.service.model.EntryInfo r0 = (com.ss.android.ugc.aweme.im.service.model.EntryInfo) r0
            java.lang.Integer r0 = r0.getStatus()
            if (r0 == 0) goto L37
            int r0 = r0.intValue()
            if (r0 != 0) goto L37
            r4 = 0
            goto L37
        L51:
            java.lang.Exception r0 = r8.getError()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto Le7
            java.lang.Exception r0 = r8.getError()
            java.lang.String r1 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r0 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r0
            java.lang.Object r0 = r0.getRawResponse()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyResponse
            if (r0 == 0) goto Le7
            java.lang.Exception r0 = r8.getError()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r0 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r0
            java.lang.Object r1 = r0.getRawResponse()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyResponse"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyResponse r1 = (com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyResponse) r1
            com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyInfo r5 = r1.getGroupVerifyInfo()
            goto L17
        L85:
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.GroupEntryLimitUnReachBottomDialog r0 = (com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.GroupEntryLimitUnReachBottomDialog) r0
            r3 = 2131379611(0x7f0a459b, float:1.8379488E38)
            android.view.View r0 = r0._$_findCachedViewById(r3)
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            androidx.recyclerview.widget.RecyclerView$Adapter r2 = r0.getAdapter()
            boolean r0 = r2 instanceof X.C1836830xn4
            if (r0 == 0) goto Lac
            X.0xn4 r2 = (X.C1836830xn4) r2
            if (r2 == 0) goto Lac
            java.util.List r1 = r5.getEntryLimit()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.a = r1
        Lac:
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.GroupEntryLimitUnReachBottomDialog r0 = (com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.GroupEntryLimitUnReachBottomDialog) r0
            android.view.View r0 = r0._$_findCachedViewById(r3)
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
            if (r0 == 0) goto Lbf
            r0.notifyDataSetChanged()
        Lbf:
            if (r4 == 0) goto Le7
        Lc1:
            java.lang.Object r3 = r7.l0
            com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.GroupEntryLimitUnReachBottomDialog r3 = (com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.GroupEntryLimitUnReachBottomDialog) r3
            int r2 = r3.statusCode
            r0 = 9007(0x232f, float:1.2621E-41)
            java.lang.String r1 = ""
            if (r2 != r0) goto Le8
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            r0.getClass()
            r0 = 2131837154(0x7f1140e2, float:1.9307495E38)
            java.lang.String r0 = X.C817760Vvn.LJFF(r0)
            if (r0 == 0) goto Ldc
            r1 = r0
        Ldc:
            r3.showText = r1
        Lde:
            java.lang.Object r1 = r7.l0
            com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.GroupEntryLimitUnReachBottomDialog r1 = (com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.GroupEntryLimitUnReachBottomDialog) r1
            r0 = 9
            r1.updateConfirmBtn(r0)
        Le7:
            return r6
        Le8:
            r0 = 9008(0x2330, float:1.2623E-41)
            if (r2 != r0) goto Lde
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            r0.getClass()
            r0 = 2131837164(0x7f1140ec, float:1.9307515E38)
            java.lang.String r0 = X.C817760Vvn.LJFF(r0)
            if (r0 == 0) goto Lfb
            r1 = r0
        Lfb:
            r3.showText = r1
            goto Lde
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS681S0100000_36.then$15(Y.AContinuationS681S0100000_36, bolts.Task):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$33(Y.AContinuationS681S0100000_36 r13, bolts.Task r14) {
        /*
            boolean r0 = r14.isCompleted()
            r10 = 0
            if (r0 == 0) goto La0
            java.lang.Object r0 = r14.getResult()
            if (r0 == 0) goto La0
            java.lang.Object r1 = r13.l0
            X.0xnj r1 = (X.C1837240xnj) r1
            java.lang.Object r0 = r14.getResult()
            com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupCheckResponse r0 = (com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupCheckResponse) r0
            com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupCheckInfo r0 = r0.getGroupCheckInfo()
            r1.f = r0
            java.lang.Object r1 = r13.l0
            X.0xnj r1 = (X.C1837240xnj) r1
            java.lang.Object r0 = r14.getResult()
            com.ss.android.ugc.aweme.base.api.BaseResponse r0 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r0
            int r0 = r0.status_code
            r1.e = r0
        L2b:
            java.lang.Object r0 = r13.l0
            X.0xnj r0 = (X.C1837240xnj) r0
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.h
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
            java.lang.Object r2 = r13.l0
            X.0xnj r2 = (X.C1837240xnj) r2
            com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupCheckInfo r0 = r2.f
            if (r0 == 0) goto L44
            java.lang.String r4 = r0.getConversationId()
            if (r4 != 0) goto L46
        L44:
            java.lang.String r4 = ""
        L46:
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r2.g
            java.lang.Object r3 = r0.getValue()
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto L6d
            int r0 = r3.intValue()
            if (r0 != 0) goto L6e
            java.lang.String r5 = X.C0FQE.LIZ()
            r5.toString()
            java.lang.String r6 = X.C0FQE.LIZ()
            r6.toString()
            java.lang.String r7 = "send"
            java.util.Map<java.lang.String, java.lang.String> r9 = r2.c
            java.lang.String r8 = r2.d
            X.C1854550yFe.LJJLL(r4, r5, r6, r7, r8, r9)
        L6d:
            return r10
        L6e:
            int r1 = r3.intValue()
            r0 = 2
            if (r1 != r0) goto L87
            java.lang.String r11 = X.C0FQE.LIZ()
            r11.toString()
            java.lang.String r12 = "expired"
            java.util.Map<java.lang.String, java.lang.String> r14 = r2.c
            java.lang.String r13 = r2.d
            r9 = r4
            X.C1854550yFe.LJJLL(r9, r10, r11, r12, r13, r14)
            return r10
        L87:
            int r1 = r3.intValue()
            r0 = 1
            if (r1 != r0) goto L6d
            java.lang.String r11 = X.C0FQE.LIZ()
            r11.toString()
            java.lang.String r12 = "join"
            java.util.Map<java.lang.String, java.lang.String> r14 = r2.c
            java.lang.String r13 = r2.d
            r9 = r4
            X.C1854550yFe.LJJLL(r9, r10, r11, r12, r13, r14)
            return r10
        La0:
            java.lang.Exception r0 = r14.getError()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto Le5
            java.lang.Exception r0 = r14.getError()
            java.lang.String r1 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r0 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r0
            java.lang.Object r0 = r0.getRawResponse()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupCheckResponse
            if (r0 == 0) goto Le5
            java.lang.Exception r3 = r14.getError()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r1)
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r3 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r3
            java.lang.Object r2 = r3.getRawResponse()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupCheckResponse"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupCheckResponse r2 = (com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupCheckResponse) r2
            java.lang.Object r1 = r13.l0
            X.0xnj r1 = (X.C1837240xnj) r1
            com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupCheckInfo r0 = r2.getGroupCheckInfo()
            r1.f = r0
            java.lang.Object r1 = r13.l0
            X.0xnj r1 = (X.C1837240xnj) r1
            int r0 = r3.getErrorCode()
            r1.e = r0
            goto L2b
        Le5:
            java.lang.Object r1 = r13.l0
            X.0xnj r1 = (X.C1837240xnj) r1
            r1.f = r10
            r0 = -1
            r1.e = r0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS681S0100000_36.then$33(Y.AContinuationS681S0100000_36, bolts.Task):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0098 A[PHI: r8
      0x0098: PHI (r8v2 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String) binds: [B:46:0x0096, B:44:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$12(Y.AContinuationS681S0100000_36 r15, bolts.Task r16) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS681S0100000_36.then$12(Y.AContinuationS681S0100000_36, bolts.Task):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$14(Y.AContinuationS681S0100000_36 r6, bolts.Task r7) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS681S0100000_36.then$14(Y.AContinuationS681S0100000_36, bolts.Task):java.lang.Object");
    }

    public static final Object then$2(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        if (task.isCompleted()) {
            ArrayList arrayList = (ArrayList) ((Pair) task.getResult()).first;
            ArrayList arrayList2 = (ArrayList) ((Pair) task.getResult()).second;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("followedUidList: ");
            sb.append(arrayList);
            sb.append(", followingUidList: ");
            sb.append(arrayList2);
            IMLog.i("LiveFansGroupOwnerInviteViewHolder", StringBuilderCache.release(sb));
            if ((arrayList == null || arrayList.isEmpty()) && (arrayList2 == null || arrayList2.isEmpty())) {
                C1745020vOz.LJII(((LiveFansGroupOwnerInviteCellUI) aContinuationS681S0100000_36.l0).getItemView().getContext(), R.string.__res_0x7f1143ce, 0, 12);
            } else {
                InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
                String str = ((LiveFansGroupOwnerInviteCellUI) aContinuationS681S0100000_36.l0).mConversationId;
                String str2 = null;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mConversationId");
                    str = null;
                }
                AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(str);
                final LiveFansGroupOwnerInviteCellUI liveFansGroupOwnerInviteCellUI = (LiveFansGroupOwnerInviteCellUI) aContinuationS681S0100000_36.l0;
                addGroupMemberParams.LIZ(C1836420xmP.LIZ(6, C568800MCl.LIZLLL(), null));
                addGroupMemberParams.LJII("LiveFansGroupOwnerInviteViewHolder");
                addGroupMemberParams.LJI("group_live_fans_owner_invite");
                Intrinsics.checkNotNull(arrayList);
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList3.add(Long.valueOf(Long.parseLong((String) it.next())));
                }
                addGroupMemberParams.LIZJ(arrayList3);
                addGroupMemberParams.LJI = new IRequestListener2<List<? extends Member>>() { // from class: X.0xkh
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Object obj) {
                        IMLog.i("LiveFansGroupOwnerInviteViewHolder", "doRealInviteCoreMember addGroupMemberList onSuccess.");
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("doRealInviteCoreMember addGroupMemberList onFailure: ");
                        sb2.append(iMError);
                        IMLog.e("LiveFansGroupOwnerInviteViewHolder", StringBuilderCache.release(sb2));
                        DmtTextView dmtTextView = liveFansGroupOwnerInviteCellUI.mInviteTxt;
                        if (dmtTextView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
                            dmtTextView = null;
                        }
                        C1835800xlP.LJ(C398470Fd4.LIZJ(dmtTextView.getContext(), iMError, true), iMError);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener2
                    public final void onSuccessWithInfo(List<? extends Member> list, IMError iMError) throws Resources.NotFoundException {
                        liveFansGroupOwnerInviteCellUI.checkAndShowInviteDialogIfNeed(iMError);
                    }
                };
                addGroupMemberParams.LJII("LiveFansGroupOwnerInviteViewHolder");
                interfaceC1836980xnJJoin.LJIIIIZZ(addGroupMemberParams);
                LiveFansGroupOwnerInviteCellUI liveFansGroupOwnerInviteCellUI2 = (LiveFansGroupOwnerInviteCellUI) aContinuationS681S0100000_36.l0;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("followingUidList, mConversation: ");
                String str3 = liveFansGroupOwnerInviteCellUI2.mConversationId;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mConversationId");
                } else {
                    str2 = str3;
                }
                sb2.append(str2);
                sb2.append(", list: ");
                sb2.append(arrayList2);
                IMLog.i("LiveFansGroupOwnerInviteViewHolder", StringBuilderCache.release(sb2));
                InterfaceC1836980xnJ interfaceC1836980xnJJoin2 = C1838840xqJ.LIZIZ.join();
                String str4 = liveFansGroupOwnerInviteCellUI2.mConversationId;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mConversationId");
                    Object obj = Unit.INSTANCE;
                    if (obj != null) {
                        str4 = (String) obj;
                    } else {
                        str4 = "";
                    }
                }
                Intrinsics.checkNotNull(arrayList2);
                interfaceC1836980xnJJoin2.LJIIIZ(str4, arrayList2, false, 0, null, null);
            }
        } else if (task.isFaulted()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("doRealInviteCoreMember, ui task error: ");
            sb3.append(task.getError());
            IMLog.i("LiveFansGroupOwnerInviteViewHolder", StringBuilderCache.release(sb3));
        } else {
            IMLog.i("LiveFansGroupOwnerInviteViewHolder", "doRealInviteCoreMember, unknown ui task error");
        }
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS681S0100000_36 aContinuationS681S0100000_36, Task task) {
        if (task.isCompleted()) {
            ArrayList arrayList = (ArrayList) ((Pair) task.getResult()).first;
            ArrayList arrayList2 = (ArrayList) ((Pair) task.getResult()).second;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("followedUidList: ");
            sb.append(arrayList);
            sb.append(", followingUidList: ");
            sb.append(arrayList2);
            IMLog.i("LiveFansGroupOwnerInviteViewHolder", StringBuilderCache.release(sb));
            if ((arrayList == null || arrayList.isEmpty()) && (arrayList2 == null || arrayList2.isEmpty())) {
                C1745020vOz.LJII(((C1837350xnu) aContinuationS681S0100000_36.l0).itemView.getContext(), R.string.__res_0x7f1143ce, 0, 12);
            } else {
                InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
                String str = ((C1837350xnu) aContinuationS681S0100000_36.l0).M4;
                String str2 = null;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mConversationId");
                    str = null;
                }
                AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(str);
                final C1837350xnu c1837350xnu = (C1837350xnu) aContinuationS681S0100000_36.l0;
                addGroupMemberParams.LIZ(C1836420xmP.LIZ(6, C568800MCl.LIZLLL(), null));
                addGroupMemberParams.LJII("LiveFansGroupOwnerInviteViewHolder");
                addGroupMemberParams.LJI("group_live_fans_owner_invite");
                Intrinsics.checkNotNull(arrayList);
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList3.add(Long.valueOf(Long.parseLong((String) it.next())));
                }
                addGroupMemberParams.LIZJ(arrayList3);
                addGroupMemberParams.LJI = new IRequestListener2<List<? extends Member>>() { // from class: X.0xkg
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Object obj) {
                        IMLog.i("LiveFansGroupOwnerInviteViewHolder", "doRealInviteCoreMember addGroupMemberList onSuccess.");
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("doRealInviteCoreMember addGroupMemberList onFailure: ");
                        sb2.append(iMError);
                        IMLog.e("LiveFansGroupOwnerInviteViewHolder", StringBuilderCache.release(sb2));
                        DmtTextView dmtTextView = c1837350xnu.S4;
                        if (dmtTextView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
                            dmtTextView = null;
                        }
                        C1835800xlP.LJ(C398470Fd4.LIZJ(dmtTextView.getContext(), iMError, true), iMError);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener2
                    public final void onSuccessWithInfo(List<? extends Member> list, IMError iMError) throws Resources.NotFoundException {
                        String checkMsg;
                        String string;
                        C1837350xnu c1837350xnu2 = c1837350xnu;
                        c1837350xnu2.getClass();
                        DmtTextView dmtTextView = null;
                        if (iMError != null) {
                            checkMsg = iMError.getCheckMsg();
                        } else {
                            checkMsg = null;
                        }
                        CheckMsgInfo checkMsgInfo = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, checkMsg);
                        if (checkMsgInfo != null) {
                            Integer statusCode = checkMsgInfo.getStatusCode();
                            if (statusCode == null || statusCode.intValue() != 0) {
                                C1835800xlP.LJFF(iMError, checkMsgInfo.getStatusCode());
                                List<IMUser> invalidMembers = checkMsgInfo.getInvalidMembers();
                                if (invalidMembers != null) {
                                    StringBuilder sb2 = new StringBuilder();
                                    for (IMContact iMContact : invalidMembers) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(iMContact.getDisplayName());
                                        sb3.append((char) 12289);
                                        sb2.append(StringBuilderCache.release(sb3));
                                    }
                                    if (sb2.length() > 0) {
                                        sb2.setLength(sb2.length() - 1);
                                    }
                                    if (invalidMembers.size() > 1) {
                                        string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114128, sb2.toString(), Integer.valueOf(invalidMembers.size()));
                                    } else {
                                        string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114127, sb2.toString());
                                    }
                                    Intrinsics.checkNotNull(string);
                                    DmtTextView dmtTextView2 = c1837350xnu2.S4;
                                    if (dmtTextView2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
                                    } else {
                                        dmtTextView = dmtTextView2;
                                    }
                                    Context context = dmtTextView.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    List<IMUser> invalidMembers2 = checkMsgInfo.getInvalidMembers();
                                    Intrinsics.checkNotNull(invalidMembers2);
                                    DmtDialog.Builder builder = new DmtDialog.Builder(context);
                                    builder.setMessage(string);
                                    builder.setThemeRes(R.style.Theme_AppCompat_Light_Dialog_Alert);
                                    builder.setPositiveButton(R.string.__res_0x7f11433b, new ACListenerS23S1300000_8(c1837350xnu2, invalidMembers2, context, 1));
                                    builder.setNegativeButton(R.string.__res_0x7f113bee, new ACListenerS58S1200000_8(invalidMembers2, c1837350xnu2, 1));
                                    DmtDialog dmtDialogCreate = builder.create();
                                    Intrinsics.checkNotNullExpressionValue(dmtDialogCreate, "create(...)");
                                    dmtDialogCreate.showDefaultDialog();
                                }
                            }
                        }
                    }
                };
                addGroupMemberParams.LJII("LiveFansGroupOwnerInviteViewHolder");
                interfaceC1836980xnJJoin.LJIIIIZZ(addGroupMemberParams);
                C1837350xnu c1837350xnu2 = (C1837350xnu) aContinuationS681S0100000_36.l0;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("followingUidList, mConversation: ");
                String str3 = c1837350xnu2.M4;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mConversationId");
                } else {
                    str2 = str3;
                }
                sb2.append(str2);
                sb2.append(", list: ");
                sb2.append(arrayList2);
                IMLog.i("LiveFansGroupOwnerInviteViewHolder", StringBuilderCache.release(sb2));
                InterfaceC1836980xnJ interfaceC1836980xnJJoin2 = C1838840xqJ.LIZIZ.join();
                String str4 = c1837350xnu2.M4;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mConversationId");
                    Object obj = Unit.INSTANCE;
                    if (obj != null) {
                        str4 = (String) obj;
                    } else {
                        str4 = "";
                    }
                }
                Intrinsics.checkNotNull(arrayList2);
                interfaceC1836980xnJJoin2.LJIIIZ(str4, arrayList2, false, 0, null, null);
            }
        } else if (task.isFaulted()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("doRealInviteCoreMember, ui task error: ");
            sb3.append(task.getError());
            IMLog.i("LiveFansGroupOwnerInviteViewHolder", StringBuilderCache.release(sb3));
        } else {
            IMLog.i("LiveFansGroupOwnerInviteViewHolder", "doRealInviteCoreMember, unknown ui task error");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$32(Y.AContinuationS681S0100000_36 r8, bolts.Task r9) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS681S0100000_36.then$32(Y.AContinuationS681S0100000_36, bolts.Task):java.lang.Object");
    }
}
