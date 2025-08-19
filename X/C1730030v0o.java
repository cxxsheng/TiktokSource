package X;

import Y.AComparatorS66S0000000_12;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.xrtc.host.XrtcImProxyImpl$checkInNotBotherbMode$1;
import com.bytedance.ies.im.core.service.IMCoreProxyService;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.ChatRoomExternalServiceImpl;
import com.ss.android.ugc.aweme.im.external.IChatRoomExternalService;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.SettingsMateApplyConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HalfFastReplyInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.MateApplyInfo;
import com.ss.android.ugc.aweme.im.sdk.core.AwemeImManager;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.StartChatHelper;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMAdLog;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IImConversationService;
import com.ss.android.ugc.aweme.im.service.share.model.IMGameSharePackage;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v0o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1730030v0o implements IImConversationService {
    public final IChatRoomExternalService LIZ = ChatRoomExternalServiceImpl.LIZIZ();

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final boolean LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final String LIZ() {
        String strLIZ = this.LIZ.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "checkAndGetTopChatConversationId(...)");
        return strLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final void LJ() {
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Activity topActivity = ActivityStack.getTopActivity();
        c1736950vByLIZJ.getClass();
        C1754270vdu.LIZIZ().LJJIZ(topActivity, true, false);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final boolean LJFF(Activity activity) {
        return this.LIZ.LJFF(activity);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final boolean LJII(FragmentActivity fragmentActivity) {
        return this.LIZ.LJII(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final void LJIIL(AppCompatActivity appCompatActivity) {
        this.LIZ.LJIIL(appCompatActivity);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final EnterChatParamsV2 LJIIIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.LIZ.LJIIIZ(uri);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final String LJIJJLI(String str) {
        return String.valueOf(C1754620veT.LJ(str));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final LifecycleOwner LJJIII(Activity activity) {
        C579310Mh4.LIZJ().getClass();
        return C1736950vBy.LIZLLL(activity);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final String LJIJJ(String str) {
        if (str != null && str.length() != 0) {
            C1754270vdu.LIZ().LJI();
            return C1754620veT.LIZIZ(Long.parseLong(str));
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final boolean canShowOnceViewForCamera(String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (ConversationExtKt.LLJJIJIL(conversationLJII) || (conversationLJII != null && conversationLJII.isThreadChat())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final DialogFragment LIZIZ(Activity activity) {
        C579310Mh4.LIZJ().getClass();
        Fragment fragmentLIZJ = C1736950vBy.LIZJ(activity);
        if (fragmentLIZJ instanceof DialogFragment) {
            return (DialogFragment) fragmentLIZJ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the fragment is ");
        sb.append(fragmentLIZJ);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final long LJIILIIL(String str) {
        if (str != null && str.length() != 0) {
            AwemeImManager.instance().getClass();
            C1730050v0q.LIZ().getClass();
            C20434714qs.a.LIZ();
            return C1754620veT.LIZLLL(Long.parseLong(str));
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final void LJIIZILJ(int i) {
        C1754050vdY.LJ().LIZ.storeInt("key_chat_milestone_switch", i);
        int i2 = C1730140v0z.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("chatmilestone-updateSettingValue:");
        sb.append(i);
        IMLog.i(StringBuilderCache.release(sb));
        C1730140v0z.LIZ = i;
        EventBusWrapper.post(new C1730060v0r());
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final void LIZLLL(Context context, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1754270vdu.LIZIZ().LIZLLL(context, callback);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final void LJJIIJ(String str, final XrtcImProxyImpl$checkInNotBotherbMode$1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1723450uqC.LIZ().LJIIIIZZ(str, new IRequestListener<Conversation>() { // from class: X.0Luv
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                callback.invoke(Boolean.FALSE);
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(com.bytedance.im.core.model.Conversation r3) {
                /*
                    r2 = this;
                    com.bytedance.im.core.model.Conversation r3 = (com.bytedance.im.core.model.Conversation) r3
                    if (r3 == 0) goto L33
                    boolean r0 = r3.isMute()
                    if (r0 != 0) goto L33
                    com.bytedance.im.core.model.ConversationSettingInfo r0 = r3.getSettingInfo()
                    if (r0 == 0) goto L31
                    java.util.Map r1 = r0.getExt()
                    if (r1 == 0) goto L31
                    java.lang.String r0 = "a:s_awe_push_close"
                    java.lang.Object r1 = r1.get(r0)
                L1c:
                    java.lang.String r0 = "1"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L33
                    r0 = 1
                L25:
                    kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r1
                    r0 = r0 ^ 1
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    r1.invoke(r0)
                    return
                L31:
                    r1 = 0
                    goto L1c
                L33:
                    r0 = 0
                    goto L25
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C562420Luv.onSuccess(java.lang.Object):void");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final void LJJIIZ(FragmentActivity fragmentActivity, Intent intent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMainActivityNewIntent intent=");
        sb.append(intent);
        IMLog.i("ImConversationService", StringBuilderCache.release(sb));
        if (fragmentActivity != null) {
            C579310Mh4.LIZJ().getClass();
            C1754270vdu.LIZIZ().LJJJJ(fragmentActivity);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final void getIMContactListForFGShare(int i, final Function1<? super List<? extends IMContact>, Unit> function1) {
        if (i <= 0) {
            if (function1 != null) {
                function1.invoke(CollectionsKt__CollectionsKt.emptyList());
            }
        } else {
            C1754660veX c1754660veXLIZ = IMCoreProxyService.LIZJ().LIZ();
            int[] iArr = {IMEnum.ConversationType.SINGLE_CHAT};
            InterfaceC20414914ng interfaceC20414914ng = new InterfaceC20414914ng() { // from class: X.0Kn0
                @Override // X.InterfaceC20414914ng
                public final void LIZ(List list, boolean z, long j) {
                    Function1<List<? extends IMContact>, Unit> function12 = function1;
                    if (function12 != null) {
                        Intrinsics.checkNotNull(list);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            if (((Conversation) obj).isSingleChat()) {
                                arrayList.add(obj);
                            }
                        }
                        List<Conversation> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS66S0000000_12(8)), new AComparatorS66S0000000_12(9));
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
                        for (Conversation conversation : listSortedWith) {
                            Intrinsics.checkNotNull(conversation);
                            arrayList2.add(ConversationExtKt.LJIILIIL(conversation, "FGShare"));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            IMUser iMUser = (IMUser) next;
                            if (iMUser != null && !iMUser.isBlock()) {
                                arrayList3.add(next);
                            }
                        }
                        function12.invoke(arrayList3);
                    }
                }
            };
            c1754660veXLIZ.getClass();
            C20433414qf.LIZIZ.LJIIL(iArr, Long.MAX_VALUE, i, false, interfaceC20414914ng);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final void LJIJ(Context context, String str, IMGameSharePackage iMGameSharePackage) {
        StartChatHelper.startChatFromThirdApp(context, str, null, iMGameSharePackage);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final void LJIILL(Context context, EnterChatParamsV2 enterChatParams, Function1<? super C1835810xlQ, Unit> function1) {
        Intrinsics.checkNotNullParameter(enterChatParams, "enterChatParams");
        C1754270vdu.LIZIZ().LJJLIIIJJI(context, enterChatParams, function1);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    @Deprecated(message = "")
    public final void LJJI(String str, String str2, Function1<? super C1835810xlQ, Unit> function1) {
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
        c0lkr.LIZIZ = str2;
        c0lkr.LJI = str;
        iChatRoomServiceLIZIZ.LJJLIIIJJI(null, c0lkr.LIZ(), function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final HalfFastReplyInfo LJJII(List list, Long l, String str, boolean z) {
        String strLJFF;
        String strLJI;
        String strLJ;
        HalfFastReplyInfo halfFastReplyInfo = new HalfFastReplyInfo();
        ExternalRefInfo externalRefInfo = new ExternalRefInfo();
        externalRefInfo.setSceneType(67);
        externalRefInfo.setContentType(8001);
        MateApplyInfo mateApplyInfo = new MateApplyInfo();
        if (list == null) {
            list = CollectionsKt__CollectionsJVMKt.listOf(SettingsMateApplyConfig.LIZ().LIZ());
        }
        mateApplyInfo.setApplyMessages(list);
        mateApplyInfo.setApplyUid(l);
        mateApplyInfo.setApplyName(str);
        if (z) {
            strLJFF = SettingsMateApplyConfig.LIZ().LJFF();
        } else {
            strLJFF = "回复对方的朋友申请";
        }
        mateApplyInfo.setRefTitle(strLJFF);
        if (z) {
            strLJI = SettingsMateApplyConfig.LIZ().LJI();
        } else {
            strLJI = "回复了对方的朋友申请";
        }
        mateApplyInfo.setSenderMention(strLJI);
        if (z) {
            strLJ = SettingsMateApplyConfig.LIZ().LJ();
        } else {
            strLJ = "对方回复了你的朋友申请";
        }
        mateApplyInfo.setReceiverMention(strLJ);
        mateApplyInfo.setShareMergeMention(SettingsMateApplyConfig.LIZ().LJII());
        externalRefInfo.setMateApplyInfo(mateApplyInfo);
        halfFastReplyInfo.setExternalRef(externalRefInfo);
        return halfFastReplyInfo;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final boolean LJIILJJIL(Context context, String str, String str2, String str3, boolean z) {
        Intrinsics.checkNotNull(context);
        return StartChatHelper.startChatFromOutside(context, str, str2, str3, z);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    public final void LJIJI(Context context, int i, String str, Map<String, String> map, Function0<Unit> function0) {
        C1754740vef.LIZ.getClass();
        C1754740vef.LIZJ(context, i, str, null, null, function0);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x017c  */
    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(android.content.Context r92, java.lang.String r93, com.ss.android.ugc.aweme.im.service.model.IMUser r94, java.lang.String r95, java.lang.String r96, kotlin.jvm.functions.Function1 r97) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1730030v0o.LJIIIIZZ(android.content.Context, java.lang.String, com.ss.android.ugc.aweme.im.service.model.IMUser, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1):void");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImConversationService
    @Deprecated(message = "AdsCommands专用，其他业务请使用SmartRouter，方便快捷功能更全，维护有保障")
    public final boolean LJJIIJZLJL(long j, Activity activity, IMAdLog iMAdLog, String str, String str2, String str3, String str4) {
        this.LIZ.LJJI(j, activity, iMAdLog, str, str2, str3, str4);
        return true;
    }
}
