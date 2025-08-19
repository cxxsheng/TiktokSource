package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.027y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5803027y {
    public static final String LIZIZ(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNull(uri);
            String string = LIZ(uri, str2, str3).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mar.sd.im.ut.ecm24", "aporreppar1", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    public static final String LIZLLL(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNull(uri);
            String string = LIZJ(uri, str2, str3).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mar.sd.im.ut.ecm24", "reppar1", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    public static final Uri LIZ(Uri uri, String str, String str2) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (str2 != null) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
            builderBuildUpon.clearQuery();
            boolean z = false;
            for (String str3 : uri.getQueryParameterNames()) {
                if (!Intrinsics.areEqual(str3, str)) {
                    Iterator<String> it = uri.getQueryParameters(str3).iterator();
                    while (it.hasNext()) {
                        builderBuildUpon.appendQueryParameter(str3, it.next());
                    }
                } else {
                    builderBuildUpon.appendQueryParameter(str3, str2);
                    z = true;
                }
            }
            if (!z) {
                builderBuildUpon.appendQueryParameter(str, str2);
            }
            Uri uriBuild = builderBuildUpon.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            return uriBuild;
        }
        return uri;
    }

    public static final Uri LIZJ(Uri uri, String str, String str2) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (str2 != null) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
            builderBuildUpon.clearQuery();
            for (String str3 : uri.getQueryParameterNames()) {
                if (!Intrinsics.areEqual(str3, str)) {
                    Iterator<String> it = uri.getQueryParameters(str3).iterator();
                    while (it.hasNext()) {
                        builderBuildUpon.appendQueryParameter(str3, it.next());
                    }
                } else {
                    Iterator<String> it2 = uri.getQueryParameters(str3).iterator();
                    while (it2.hasNext()) {
                        it2.next();
                        builderBuildUpon.appendQueryParameter(str3, str2);
                    }
                }
            }
            Uri uriBuild = builderBuildUpon.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            return uriBuild;
        }
        return uri;
    }
}
