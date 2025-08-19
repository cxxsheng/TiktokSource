package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema.ExchangeAnswerRoute;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgDetailActivity;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeSession;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.internal.IMiniAppService;
import com.ss.android.ugc.aweme.im.sdk.MiniAppServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImOnceViewShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMiniAppContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.textd.edit.ImAbMessageModifyCodeSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0v4g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732430v4g {
    public static void LJIIIZ(ShareLongVideoContent shareLongVideoContent) {
        PlatformAbility.LIZIZ.getRelatedVideo().LIZ(shareLongVideoContent);
    }

    public static void LIZIZ(ShareAwemeContent shareAwemeContent) throws JSONException {
        if (!TextUtils.isEmpty(shareAwemeContent.getUser())) {
            new C1854550yFe();
            C1854550yFe.LJIJ(shareAwemeContent.getUser(), shareAwemeContent.getItemId(), "others");
            new C1854550yFe().LJIILIIL(shareAwemeContent.getUser(), "chat", "click_head");
            C1748700vUv.LIZ.LIZIZ(null, shareAwemeContent.getUser(), shareAwemeContent.getSecUid());
        }
    }

    public static boolean LIZ(Message message, SessionInfo sessionInfo) {
        if (MsgExtKt.LIZIZ(message) && (sessionInfo instanceof ShareMergeSession) && ((ShareMergeSession) sessionInfo).getOriginMsg() != null) {
            return true;
        }
        return false;
    }

    public static C1732450v4i LIZJ(final Message message, final String str, final String str2) {
        if (message == null) {
            return null;
        }
        C1732450v4i c1732450v4i = new C1732450v4i();
        c1732450v4i.LIZJ = new InterfaceC1732470v4k() { // from class: X.0v4h
            @Override // X.InterfaceC1732470v4k
            public final void onFailed(String str3) {
                C1847680y4Z.LIZIZ.LJIIJJI(str, str2, null, message, Boolean.TRUE, str3, "");
            }
        };
        return c1732450v4i;
    }

    public static void LJI(Message message, ExchangeAnswerContent exchangeAnswerContent, String str, String str2) {
        if (message != null && exchangeAnswerContent != null) {
            ExchangeAnswerRoute.openExchangeAnswerDetailPage(message, exchangeAnswerContent, str, str2, "direct_shoot");
        } else {
            IMLog.e("ClickUtils", "handleExchangeAnswerClick message or content is null");
        }
    }

    public static void LJII(ShareMiniAppContent shareMiniAppContent, SessionInfo sessionInfo, View view, Message message) {
        IMiniAppService iMiniAppServiceLIZLLL;
        if (shareMiniAppContent.getType() == 2403) {
            C1848800y6N.LJLL("click", sessionInfo.getConversationId(), shareMiniAppContent.getContentType());
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniAppService.class, false);
        if (serviceFromMap != null) {
            iMiniAppServiceLIZLLL = (IMiniAppService) serviceFromMap;
        } else {
            iMiniAppServiceLIZLLL = MiniAppServiceImpl.LIZLLL();
        }
        iMiniAppServiceLIZLLL.LIZIZ(view.getContext(), shareMiniAppContent, sessionInfo, view, message);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.CharSequence] */
    public static void LJIIJJI(Message message, BaseContent baseContent, String str, View view, int i) {
        Context context = view.getContext();
        if (C1712290uYC.LIZ(baseContent, Long.valueOf(message.getCreatedAt()))) {
            C1745020vOz.LJI(context, context.getResources().getString(R.string.__res_0x7f114483));
            return;
        }
        String strLIZ = str;
        if (CommonExtKt.LJIILJJIL(message)) {
            strLIZ = str;
            if (ImAbMessageModifyCodeSettings.LIZ()) {
                MessageEditManager.l.getClass();
                strLIZ = C576840Md5.LIZ(context, str, false);
            }
        }
        Intent intent = new Intent(view.getContext(), (Class<?>) RefMsgDetailActivity.class);
        intent.putExtra("key_msg_type", i);
        intent.putExtra("key_text", (CharSequence) strLIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(view.getContext(), intent);
    }

    public static void LJIIIIZZ(Message message, View view, boolean z, List list, AbstractC1714740uc9 abstractC1714740uc9, SessionInfo sessionInfo) {
        SessionInfo correctSessionInfo = sessionInfo;
        if (C539450Kyy.LIZLLL(message) && (C539450Kyy.LIZJ(message) || !ImOnceViewShowExperiment.LIZ())) {
            return;
        }
        Intrinsics.checkNotNullParameter(message, "message");
        if (!C574620MYv.LIZJ(message, false)) {
            return;
        }
        if (correctSessionInfo != null) {
            correctSessionInfo = correctSessionInfo.getCorrectSessionInfo();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(message.getMsgId());
        LJ(view, message, StringBuilderCache.release(sb), !z, abstractC1714740uc9, correctSessionInfo, list, null);
    }

    public static void LJ(View view, Message message, String str, boolean z, AbstractC1714740uc9 abstractC1714740uc9, SessionInfo sessionInfo, List<Message> list, Bundle bundle) {
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        LJFF(view, message, str, z, abstractC1714740uc9, sessionInfo, list, bundle, false, false, null);
    }

    public static void LJIIJ(View view, Object obj, Message message, View view2, boolean z, List list, AbstractC1714740uc9 abstractC1714740uc9, SessionInfo sessionInfo) {
        List arrayList = list;
        SessionInfo correctSessionInfo = sessionInfo;
        if (obj != null && message != null && view2 != null) {
            if ((C539450Kyy.LIZLLL(message) && (C539450Kyy.LIZJ(message) || !ImOnceViewShowExperiment.LIZ())) || !C574620MYv.LIZJ(message, false)) {
                return;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (correctSessionInfo != null) {
                correctSessionInfo = correctSessionInfo.getCorrectSessionInfo();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(message.getMsgId());
            LJFF(view, message, StringBuilderCache.release(sb), !z, abstractC1714740uc9, correctSessionInfo, arrayList, null, false, z, null);
        }
    }

    public static void LJFF(View view, Message message, String str, boolean z, AbstractC1714740uc9 abstractC1714740uc9, SessionInfo sessionInfo, List<Message> list, Bundle bundle, boolean z2, boolean z3, C1732450v4i c1732450v4i) {
        LIZLLL(view, view.getContext(), message, str, z, abstractC1714740uc9, sessionInfo, list, bundle, z2, z3, c1732450v4i, null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(36:30|(1:34)|35|(2:37|(1:48)(1:43))(5:(1:50)(1:58)|51|(1:53)(1:57)|54|(32:56|45|(1:47)|157|60|(1:62)|63|66|(1:68)|69|(2:71|(2:73|(1:75))(2:143|(2:145|(1:151))))|76|(1:78)|79|(1:83)|84|(1:86)(1:142)|87|(1:89)|90|(1:92)|(1:94)(1:141)|95|(1:140)(6:(1:100)|101|(1:103)|104|(1:106)(1:139)|(2:108|(1:110)(1:138)))|111|(1:114)|115|(1:117)|118|(1:120)|121|(4:123|(1:131)|132|133)(2:134|(2:136|137)(1:163)))(1:59))|44|45|(0)|157|60|(0)|63|66|(0)|69|(0)|76|(0)|79|(2:81|83)|84|(0)(0)|87|(0)|90|(0)|(0)(0)|95|(2:97|140)(0)|111|(1:114)|115|(0)|118|(0)|121|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0203, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0204, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r13, "c.s.a.u.aw.i.bu.cha.msgcell.cli16", "genfesomet", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r13);
        r9 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01eb A[Catch: JSONException -> 0x0203, TryCatch #0 {JSONException -> 0x0203, blocks: (B:60:0x01d4, B:62:0x01eb, B:63:0x01f7), top: B:157:0x01d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(android.view.View r26, android.content.Context r27, com.bytedance.im.core.model.Message r28, java.lang.String r29, boolean r30, X.AbstractC1714740uc9 r31, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r32, java.util.List<com.bytedance.im.core.model.Message> r33, android.os.Bundle r34, boolean r35, boolean r36, X.C1732450v4i r37, X.C1732480v4l r38) {
        /*
            Method dump skipped, instructions count: 1168
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1732430v4g.LIZLLL(android.view.View, android.content.Context, com.bytedance.im.core.model.Message, java.lang.String, boolean, X.0uc9, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo, java.util.List, android.os.Bundle, boolean, boolean, X.0v4i, X.0v4l):void");
    }
}
