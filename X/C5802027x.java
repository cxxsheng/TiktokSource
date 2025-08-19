package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.027x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5802027x {
    @JvmStatic
    public static final String LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uriBuild = Uri.parse(url);
        String queryParameter = uriBuild.getQueryParameter("fallback_url");
        if (TextUtils.isEmpty(queryParameter)) {
            return url;
        }
        Uri uri = Uri.parse(queryParameter);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            if (!Intrinsics.areEqual(str, "fallback_url") && !Intrinsics.areEqual(str, "mega_object")) {
                try {
                } catch (UnsupportedOperationException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.ut.ech32", "apqpar1tfalur", "java/lang/UnsupportedOperationException", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
                if (TextUtils.isEmpty(uri.getQueryParameter(str))) {
                    builderBuildUpon.appendQueryParameter(str, uriBuild.getQueryParameter(str));
                }
            }
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!TextUtils.isEmpty(uriBuild.getQueryParameter("fallback_url"))) {
            Uri.Builder builderBuildUpon2 = uriBuild.buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon2, "buildUpon(...)");
            builderBuildUpon2.clearQuery();
            for (String str2 : uriBuild.getQueryParameterNames()) {
                if (!Intrinsics.areEqual(str2, "fallback_url")) {
                    Iterator<String> it = uriBuild.getQueryParameters(str2).iterator();
                    while (it.hasNext()) {
                        builderBuildUpon2.appendQueryParameter(str2, it.next());
                    }
                } else {
                    builderBuildUpon2.appendQueryParameter(str2, string);
                }
            }
            uriBuild = builderBuildUpon2.build();
        }
        return String.valueOf(uriBuild);
    }
}
