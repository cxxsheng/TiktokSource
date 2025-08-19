package X;

import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.utils.XrtcAppEnvUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0qjY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565570qjY {
    public static final String LIZ;
    public static final String LIZIZ;

    static {
        String str;
        if (((Boolean) XrtcAppEnvUtils.LIZIZ.getValue()).booleanValue()) {
            C1565590qja.LIZ().getGeckoConfig().LIZ.getClass();
            str = "37d5588e463f49ff4c69f54280b99b95";
        } else {
            C1565590qja.LIZ().getGeckoConfig().LIZ.getClass();
            str = "2373bbcf94c1b893dad48961d0a2d086";
        }
        LIZ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()).getCanonicalPath());
        sb.append("/offlineX/");
        LIZIZ = StringBuilderCache.release(sb);
    }
}
