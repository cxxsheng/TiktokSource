package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.028A, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028A {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String url) {
        Uri uri;
        String queryParameter;
        Intrinsics.checkNotNullParameter(url, "url");
        if (!StringsKt__StringsJVMKt.startsWith$default(url, "http", false, 2, null)) {
            try {
                uri = Uri.parse(url);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                queryParameter = uri.getQueryParameter("url");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.mar.sd.im.ut.hyb19", "grea1ur", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (queryParameter == null) {
                String queryParameter2 = uri.getQueryParameter("surl");
                if (queryParameter2 == null) {
                    return "";
                }
                return queryParameter2;
            }
            return queryParameter;
        }
        return url;
    }
}
