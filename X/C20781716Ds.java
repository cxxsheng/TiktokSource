package X;

import android.net.Uri;
import com.bytedance.locallife.service.LocalLifePdpService;
import com.bytedance.locallife.service.LocalLifeService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20781716Ds {
    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r5, java.lang.String r6) {
        /*
            java.lang.String r3 = "prefetch_request_data_key"
            java.lang.String r0 = "paramsValue"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            if (r5 != 0) goto Lb
            r0 = 0
            return r0
        Lb:
            android.net.Uri r2 = android.net.Uri.parse(r5)     // Catch: java.lang.Exception -> L2d
            java.util.Set r0 = r2.getQueryParameterNames()     // Catch: java.lang.Exception -> L2d
            if (r0 == 0) goto L1d
            boolean r1 = r0.contains(r3)     // Catch: java.lang.Exception -> L2d
            r0 = 1
            if (r1 != r0) goto L1d
            goto L1e
        L1d:
            r0 = 0
        L1e:
            if (r0 != 0) goto L2c
            android.net.Uri$Builder r0 = r2.buildUpon()     // Catch: java.lang.Exception -> L2d
            android.net.Uri$Builder r0 = r0.appendQueryParameter(r3, r6)     // Catch: java.lang.Exception -> L2d
            java.lang.String r5 = r0.toString()     // Catch: java.lang.Exception -> L2d
        L2c:
            return r5
        L2d:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.int2.goo51"
            java.lang.String r2 = "app"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20781716Ds.LIZ(java.lang.String, java.lang.String):java.lang.String");
    }

    public static void LIZIZ(Uri uri, String str, Function1 saveKey) {
        Intrinsics.checkNotNullParameter(saveKey, "saveKey");
        if (!C01BF.LIZ() || uri == null || str == null) {
            return;
        }
        LocalLifeService.LIZIZ().LJIIL();
        LocalLifePdpService.LIZ.LJFF(uri, str, saveKey);
    }
}
