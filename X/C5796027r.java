package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.027r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5796027r {
    public static final String LIZ(String url, List<String> cleanArgs) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cleanArgs, "cleanArgs");
        try {
            Uri uri = Uri.parse(url);
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.clearQuery();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                if (!cleanArgs.contains(str)) {
                    builderBuildUpon.appendQueryParameter(str, uri.getQueryParameter(str));
                }
            }
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.f.dra5.ut.url11", "cle1ur", "java/lang/Throwable", ProfileManager.VERSION);
            return url;
        }
    }
}
