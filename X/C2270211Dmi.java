package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dmi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270211Dmi {
    public static final C2270211Dmi LIZ = new C2270211Dmi();
    public static int LIZIZ = 1;

    public static boolean LIZ(Uri uri) {
        String queryParameter;
        Object objCreateFailure;
        if (Intrinsics.areEqual(uri.getHost(), "ffh.jinritemai.com") && Intrinsics.areEqual(uri.getPath(), "/render/transfer")) {
            return true;
        }
        if (Intrinsics.areEqual(uri.getHost(), "webview") && (queryParameter = uri.getQueryParameter("url")) != null) {
            try {
                Uri uri2 = Uri.parse(queryParameter);
                if (uri2 != null) {
                    if (Intrinsics.areEqual(uri2.getHost(), "ffh.jinritemai.com") && Intrinsics.areEqual(uri2.getPath(), "/render/transfer")) {
                        return true;
                    }
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.int12.tra21", "ch", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
            return false;
        }
        return false;
    }

    public static JavaOnlyMap LIZJ(Uri schema, boolean z) throws UnsupportedEncodingException {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(schema, "schema");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Set<String> queryParameterNames = schema.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            javaOnlyMap.put(str, schema.getQueryParameter(str));
        }
        javaOnlyMap.remove("url");
        String queryParameter = schema.getQueryParameter("url");
        if (queryParameter != null) {
            if (z) {
                queryParameter = URLDecoder.decode(queryParameter, "UTF-8");
                Intrinsics.checkNotNullExpressionValue(queryParameter, "decode(...)");
            }
            try {
                C2270211Dmi c2270211Dmi = LIZ;
                Uri uri = Uri.parse(queryParameter);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                c2270211Dmi.getClass();
                Set<String> queryParameterNames2 = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames2, "getQueryParameterNames(...)");
                for (String str2 : queryParameterNames2) {
                    javaOnlyMap.put(str2, uri.getQueryParameter(str2));
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.int12.tra21", "tacouqtma", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        return javaOnlyMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013b  */
    /* JADX WARN: Type inference failed for: r0v57, types: [kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(android.content.Context r16, java.lang.String r17, android.net.Uri r18, boolean r19, kotlin.jvm.functions.Function0 r20) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2270211Dmi.LIZIZ(android.content.Context, java.lang.String, android.net.Uri, boolean, kotlin.jvm.functions.Function0):boolean");
    }
}
