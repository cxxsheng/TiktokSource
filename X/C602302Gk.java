package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionConfigManager;

/* renamed from: X.02Gk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C602302Gk {
    public static String LIZ(String str) {
        if (!TokenUnionConfigManager.getInstance().LIZLLL) {
            return str;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Uri uri = Uri.parse(str.trim());
            Uri.Builder builder = new Uri.Builder();
            builder.scheme("http");
            builder.encodedPath(uri.getPath());
            builder.encodedAuthority("boe.i.snssdk.com");
            builder.encodedQuery(uri.getEncodedQuery());
            return builder.build().toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.ut.TokenUrlUtils", "replaceBoeHost", "java/lang/Throwable", ProfileManager.VERSION);
            return str;
        }
    }
}
