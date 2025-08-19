package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.GsonHolder;

/* renamed from: X.02Yj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C649002Yj {
    public static final Keva LIZ;
    public static volatile String LIZIZ = AccountProxyService.get().userService().getCurUserId();
    public static final Gson LIZJ = GsonHolder.LIZIZ().getGson();

    static {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchaibase_model");
        sb.append(LIZIZ);
        LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(applicationContext, StringBuilderCache.release(sb), 0);
    }

    public static C649102Yk LIZ() {
        String string;
        try {
            Keva keva = LIZ;
            String str = "";
            if (keva != null && (string = keva.getString("current_aigc_model_config", "")) != null) {
                str = string;
            }
            if (str.length() == 0) {
                return null;
            }
            return (C649102Yk) LIZJ.fromJson(str, C649102Yk.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.bottomagent.deepseek.SearchAiDeepSeekSpUtils", "getModelConfigRsp", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e);
            return null;
        }
    }
}
