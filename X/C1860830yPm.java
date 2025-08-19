package X;

import X.C0LKR;
import X.C1754270vdu;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.abtest.ABIMSmartPreloadChatRoomExp;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.BizStickTopCommonAbility;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.smartclient.ImSmartClientScene;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.push.IPushParamsManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yPm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860830yPm extends C1730030v0o implements IExternalConversationService {
    public static final C1860830yPm LIZJ = new C1860830yPm();
    public TransmitHandler LIZIZ;

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalConversationService
    public final void LJJIFFI() {
        BizStickTopCommonAbility.LIZ(true);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalConversationService
    public final Integer LJIIJ(String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null) {
            return Integer.valueOf(conversationLJII.getConversationType());
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalConversationService
    public final String LJIIJJI(String str) {
        String strValueOf = String.valueOf(C1754620veT.LJ(str));
        if (Intrinsics.areEqual(strValueOf, GeckoXAdapter.INVALID_BUCKET_ID)) {
            return "";
        }
        return strValueOf;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalConversationService
    public final void LJIL(IMUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (!ABIMSmartPreloadChatRoomExp.LIZ()) {
            return;
        }
        final String strLIZJ = C1754620veT.LIZJ(user.getUid());
        if (this.LIZIZ == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ImConversationServiceExtImpl_clearExpirePreloadData_delayHandler");
            this.LIZIZ = transmitHandler;
        }
        TransmitHandler transmitHandler2 = this.LIZIZ;
        if (transmitHandler2 != null) {
            transmitHandler2.postDelayed(new Runnable() { // from class: X.0Lr9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
                    ImPreloadHelper.LIZ(strLIZJ);
                }
            }, PageSessionHandleDelay.DEFAULT);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalConversationService
    public final void LJI(IMUser user, String level) {
        long unreadCount;
        String str;
        String string;
        String str2;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(level, "level");
        if (!ABIMSmartPreloadChatRoomExp.LIZ()) {
            return;
        }
        String strLIZJ = C1754620veT.LIZJ(user.getUid());
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(strLIZJ);
        if (conversationLJII != null) {
            unreadCount = conversationLJII.getUnreadCount();
        } else {
            unreadCount = 0;
        }
        String str3 = "";
        if (unreadCount <= 0) {
            str = "";
        } else if (conversationLJII != null && conversationLJII.isMute()) {
            str = "yellow_dot";
        } else {
            str = "number_dot";
        }
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        C1860820yPl c1860820yPl = new C1860820yPl(ImSmartClientScene.HOMEPAGE_SCENE);
        c1860820yPl.LIZIZ(strLIZJ);
        c1860820yPl.LIZIZ.LIZJ.put("notice_type", str);
        if (conversationLJII != null) {
            string = Long.valueOf(conversationLJII.getUnreadCount()).toString();
        } else {
            string = null;
        }
        Map<String, String> map = c1860820yPl.LIZIZ.LIZJ;
        String str4 = GeckoXAdapter.INVALID_BUCKET_ID;
        if (string == null) {
            string = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        map.put("show_cnt", string);
        c1860820yPl.LIZIZ.LIZJ.put("chat_type", "private");
        Lazy lazy = TopKFriendsManager.LIZ;
        String strValueOf = String.valueOf(TopKFriendsManager.LIZJ(user.getSecUid()));
        Map<String, String> map2 = c1860820yPl.LIZIZ.LIZJ;
        if (strValueOf == null) {
            strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        map2.put("topk_friend_index", strValueOf);
        String strValueOf2 = String.valueOf(user.getFollowStatus());
        if (strValueOf2 != null) {
            str4 = strValueOf2;
        }
        c1860820yPl.LIZIZ.LIZJ.put("follow_status", str4);
        String secUid = user.getSecUid();
        if (secUid != null) {
            str3 = secUid;
        }
        boolean zBooleanValue = UserActiveStatusManager.LJIILLIIL(str3, "other_home_page").getFirst().booleanValue();
        String str5 = ProfileManager.VERSION;
        if (!zBooleanValue) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c1860820yPl.LIZIZ.LIZJ.put("is_online", str2);
        if (conversationLJII == null || !conversationLJII.isStickTop()) {
            str5 = "0";
        }
        c1860820yPl.LIZIZ.LIZJ.put("is_stick_top", str5);
        c1860820yPl.LIZIZ.LIZJ.put("level", level);
        iChatRoomServiceLIZIZ.LJLJJLL(c1860820yPl.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalConversationService
    @Deprecated(message = "")
    public final void LJJ(final Context context, final String str, final C1361160lPr c1361160lPr) throws Throwable {
        if (!C709802j7.LIZIZ()) {
            String strLIZ = C709802j7.LIZ();
            Intrinsics.checkNotNull(strLIZ);
            C1848800y6N.LJJIZ(strLIZ, "startLocalChat()");
        }
        C580930Mjg.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.service.ImConversationServiceExtImpl$startLocalChat$1
            public CallbackRunnable _d_p;
            public final /* synthetic */ String c = "face_to_face";

            @Override // java.lang.Runnable
            public final void run() {
                IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                Context context2 = context;
                C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
                c0lkr.LIZLLL = str;
                c0lkr.LJI = this.c;
                c0lkr.LJII = MiPushCommandMessage.KEY_COMMAND;
                EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                businessExtra.setLocalGroupChatOnly(true);
                c0lkr.LJIIIIZZ = businessExtra;
                iChatRoomServiceLIZIZ.LJJLIIIJJI(context2, c0lkr.LIZ(), new ALambdaS897S0100000_13(c1361160lPr, (Callback<Boolean>) 526));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalConversationService
    @Deprecated(message = "")
    public final boolean LIZJ(Context context, EnterChatParamsV2 enterChatParamsV2, String str, String str2, String str3, C038P c038p) {
        this.LIZ.LIZJ(context, enterChatParamsV2, str, str2, str3, c038p);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalConversationService
    public final boolean LJJIIZI(Context context, String str, long j, String str2, String str3, boolean z, IPushParamsManager.Params params) {
        return this.LIZ.LJIJJLI(context, str, j, str2, str3, z, C1BQO.LIZ(params));
    }
}
