package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.lang.ref.WeakReference;
import java.net.URL;

/* renamed from: X.0IG5, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IG5 {
    public static C0IG5 LIZIZ;
    public volatile WeakReference<SharedPreferences> LIZ;

    public static synchronized C0IG5 LIZIZ() {
        if (LIZIZ == null) {
            LIZIZ = new C0IG5();
        }
        return LIZIZ;
    }

    public final String LIZ(Context context, String str) {
        if (this.LIZ == null || this.LIZ.get() == null) {
            this.LIZ = new WeakReference<>(KevaSpAopHook.getSharedPreferences(context, "ServerPrefs", 0));
        }
        try {
            String host = new URL(str).getHost();
            if (host == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Get host error. url=");
                sb.append(str);
                C0IFT.LIZJ("openSDK_LOG.ServerSetting", StringBuilderCache.release(sb));
                return str;
            }
            String string = this.LIZ.get().getString(host, null);
            if (string != null && !host.equals(string)) {
                String strReplace = str.replace(host, string);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("return environment url : ");
                sb2.append(strReplace);
                C0IFT.LJII("openSDK_LOG.ServerSetting", StringBuilderCache.release(sb2));
                return strReplace;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("host=");
            sb3.append(host);
            sb3.append(", envHost=");
            sb3.append(string);
            C0IFT.LJII("openSDK_LOG.ServerSetting", StringBuilderCache.release(sb3));
            return str;
        } catch (Exception e) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("getEnvUrl url=");
            sb4.append(str);
            sb4.append("error.: ");
            sb4.append(e.getMessage());
            C0IFT.LIZJ("openSDK_LOG.ServerSetting", StringBuilderCache.release(sb4));
            return str;
        }
    }
}
