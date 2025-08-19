package X;

import android.net.Uri;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.util.ECLynxBuildUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593860NAv {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJI(Uri schemaUri) {
        Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
        return schemaUri.getQueryParameter("surl");
    }

    public static boolean LIZ(Uri schemaUri) {
        Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
        String queryParameter = schemaUri.getQueryParameter("enable_code_cache");
        if (queryParameter != null && Integer.parseInt(queryParameter) == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Uri schemaUri) {
        Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
        String queryParameter = schemaUri.getQueryParameter("enable_js_runtime");
        if (queryParameter != null) {
            return Boolean.parseBoolean(queryParameter);
        }
        return true;
    }

    public static boolean LIZJ(Uri schemaUri) {
        Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
        String queryParameter = schemaUri.getQueryParameter("enable_lynx_strict_mode");
        if (queryParameter != null) {
            return Boolean.parseBoolean(queryParameter);
        }
        return false;
    }

    public static int LIZLLL(Uri schemaUri) {
        Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
        String queryParameter = schemaUri.getQueryParameter("thread_strategy");
        if (queryParameter != null) {
            return Integer.parseInt(queryParameter);
        }
        return 0;
    }

    public static Uri LJ(ECLynxLoadParam loadParam) {
        Intrinsics.checkNotNullParameter(loadParam, "loadParam");
        Uri element = Uri.parse(loadParam.LIZLLL);
        C592370N5c c592370N5c = loadParam.LJIJJLI;
        if (c592370N5c != null) {
            Intrinsics.checkNotNullExpressionValue(element, "element");
            element = LJFF(element, c592370N5c);
        }
        Intrinsics.checkNotNullExpressionValue(element, "element");
        return element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Uri LJFF(Uri originSchema, C592370N5c groupParams) {
        Uri uri;
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        Intrinsics.checkNotNullParameter(groupParams, "groupParams");
        try {
            Uri uriLIZJ = ECLynxBuildUtilKt.LIZJ(originSchema, groupParams);
            Result.m1866constructorimpl(uriLIZJ);
            uri = uriLIZJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.car.uti.ecl33", "grea1scwgr", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            uri = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(uri)) {
            originSchema = uri;
        }
        return originSchema;
    }
}
