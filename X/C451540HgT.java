package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushBody;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.awemepushlib.manager.MessageShowHandler;
import com.ss.android.ugc.awemepushlib.model.PushMsg;
import java.util.HashMap;

/* renamed from: X.0HgT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C451540HgT implements InterfaceC448950HcI {
    public final void LIZ(Context context, int i, PushBody pushBody) {
        PushMsg pushMsgFrom;
        String strLIZIZ = pushBody.LIZIZ();
        if (!StringUtils.isEmpty(strLIZIZ) && (pushMsgFrom = PushMsg.from(strLIZIZ)) != null) {
            boolean z = false;
            Intent intent = MessageShowHandler.getIntent(context, i, pushMsgFrom, 0);
            if (intent != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start by push activity, activity is ");
                sb.append(context.getClass().getSimpleName());
                CrashlyticsWrapper.log("MessageClickOpt", StringBuilderCache.release(sb));
                intent.putExtra("log_data_extra_to_adsapp", (HashMap) C454150Hkg.LIZIZ(i, pushMsgFrom, true));
                if (pushMsgFrom.pass_through == 1) {
                    z = true;
                }
                intent.putExtra("is_pass_through", z);
                if (pushMsgFrom.pass_through == 0) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                        CrashlyticsWrapper.log(4, "MessageShowHandler", "start with deeplink activity");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.awe.t.awe8", "hpasthr", "java/lang/Exception", ProfileManager.VERSION);
                        C454080HkZ.LIZLLL(pushMsgFrom, "deeplink_exception", e.getMessage());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
    }
}
