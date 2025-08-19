package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.027h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5786027h {
    public static String LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (uri.isHierarchical()) {
            String queryParameter = uri.getQueryParameter("a_surl");
            if (queryParameter != null && queryParameter.length() > 0) {
                return queryParameter;
            }
            String queryParameter2 = uri.getQueryParameter("surl");
            if (queryParameter2 != null && queryParameter2.length() > 0) {
                return queryParameter2;
            }
            String queryParameter3 = uri.getQueryParameter("url");
            if (queryParameter3 != null && queryParameter3.length() > 0) {
                return queryParameter3;
            }
            return null;
        }
        return null;
    }

    public static Pair LIZ(String str) {
        Object objCreateFailure;
        Uri uri;
        if (str != null) {
            try {
                uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "uri");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.a.lok24.res2.ResourceLoader$Companion", "getChannelBundleFromSUrl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!uri.isHierarchical()) {
                return null;
            }
            List<String> pathSegments = uri.getPathSegments();
            int size = pathSegments.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if (Intrinsics.areEqual(pathSegments.get(i), "gecko") && Intrinsics.areEqual(pathSegments.get(i + 1), "resource")) {
                    String str2 = pathSegments.get(i + 2);
                    if (str2 != null && str2.length() != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("/gecko/resource/");
                        sb.append(str2);
                        sb.append('/');
                        String strRelease = StringBuilderCache.release(sb);
                        String strSubstring = str.substring(StringsKt__StringsKt.indexOf$default((CharSequence) str, strRelease, 0, false, 6, (Object) null) + strRelease.length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
                        return TuplesKt.to(str2, strSubstring);
                    }
                } else {
                    i++;
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1869exceptionOrNullimpl(objCreateFailure);
        }
        return null;
    }
}
