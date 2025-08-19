package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06l2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1740906l2 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
            Uri uri2 = Uri.parse(uri.getQueryParameter("url"));
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
            loaderUtil.getClass();
            return LoaderUtil.LIZLLL(uri) + '_' + LoaderUtil.LIZLLL(uri2) + ')';
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.deb.moc.map6", "gk", "java/lang/Exception", ProfileManager.VERSION);
            LoaderUtil.INSTANCE.getClass();
            return LoaderUtil.LIZLLL(uri);
        }
    }

    public static Uri LIZIZ(Uri uri, String newValue) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderBuildUpon = uri.buildUpon();
        if (queryParameterNames.contains("url")) {
            builderBuildUpon.clearQuery();
            for (String str : queryParameterNames) {
                if (!TextUtils.isEmpty(str)) {
                    if (Intrinsics.areEqual(str, "url")) {
                        queryParameter = newValue;
                    } else {
                        queryParameter = uri.getQueryParameter(str);
                    }
                    builderBuildUpon.appendQueryParameter(str, queryParameter);
                }
            }
        } else {
            builderBuildUpon.appendQueryParameter("url", newValue);
        }
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}
