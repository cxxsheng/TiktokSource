package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.node.RouteSceneDetector;
import com.bytedance.squirtle.security.route.api.RouteLogType;
import com.bytedance.squirtle.security.sfw.SFWManager;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i9L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235600i9L {
    public final C1235610i9M LIZ;
    public final RouteSceneDetector LIZIZ;

    public final void LIZIZ(Activity activity) {
        Object objCreateFailure;
        C02G4 c02g4;
        int i;
        String str;
        String str2;
        String str3;
        C02G4 c02g42;
        C1235750i9a c1235750i9a;
        C1235460i97 c1235460i97;
        Uri data;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("One Page landed: name = ");
        sb.append(activity.getClass().getName());
        StringBuilderCache.release(sb);
        long jNanoTime = System.nanoTime();
        C1235360i8x c1235360i8xLJ = this.LIZ.LJ();
        String str4 = null;
        if (c1235360i8xLJ == null) {
            try {
                Intent intent = activity.getIntent();
                Intrinsics.checkExpressionValueIsNotNull(intent, "page.intent");
                String strLIZIZ = C0H25.LIZIZ(intent, "__inlet_traffic_route_through__");
                if (strLIZIZ != null) {
                    objCreateFailure = Uri.parse(strLIZIZ);
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.nod.InternalRouteGuard", "checkout", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Uri uri = (Uri) objCreateFailure;
            if (uri != null) {
                c1235360i8xLJ = new C1235360i8x(new C02G4(uri), null, 0L, false, null, "internal", null, new C1235470i98("trans_miss", 6), null, null, 257406);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Maybe Process Changed, Checkout Generate New PageNode=");
                sb2.append(c1235360i8xLJ);
                StringBuilderCache.release(sb2);
            } else {
                return;
            }
        }
        activity.getIntent().removeExtra("__inlet_traffic_route_through__");
        Intent intent2 = activity.getIntent();
        if (intent2 != null && (data = intent2.getData()) != null) {
            c02g4 = new C02G4(data);
        } else {
            c02g4 = null;
        }
        c1235360i8xLJ.LJIILL = c02g4;
        c1235360i8xLJ.LJFF = C1235740i9Z.LIZ(activity);
        C1235810i9g c1235810i9g = C1235590i9K.LIZ;
        C1235430i94 c1235430i94 = c1235360i8xLJ.LIZIZ;
        if (c1235430i94 != null && (c1235460i97 = c1235430i94.LJI) != null) {
            i = c1235460i97.LIZIZ;
        } else {
            i = -100;
        }
        c1235360i8xLJ.LJI = C1235590i9K.LIZ(c1235360i8xLJ, i);
        c1235360i8xLJ.LJIIJ += (System.nanoTime() - jNanoTime) / 1000;
        C1235610i9M c1235610i9M = this.LIZ;
        c1235610i9M.LIZ = c1235360i8xLJ;
        c1235610i9M.LIZIZ(c1235360i8xLJ);
        this.LIZ.LJII(c1235360i8xLJ);
        C1233800i6R c1233800i6R = SFWManager.LIZ;
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("schema", String.valueOf(c1235360i8xLJ.LJIILL));
        pairArr[1] = TuplesKt.to("is_external", Boolean.FALSE);
        C1235470i98 c1235470i98 = c1235360i8xLJ.LJII;
        if (c1235470i98 != null) {
            str = c1235470i98.LIZ;
        } else {
            str = null;
        }
        pairArr[2] = TuplesKt.to("from_external_biz", str);
        pairArr[3] = TuplesKt.to("action", c1235360i8xLJ.LJ);
        C1235430i94 c1235430i942 = c1235360i8xLJ.LIZIZ;
        if (c1235430i942 != null && (c1235750i9a = c1235430i942.LJFF) != null) {
            str2 = c1235750i9a.LIZ;
        } else {
            str2 = null;
        }
        pairArr[4] = TuplesKt.to("from_page", str2);
        C1235750i9a c1235750i9a2 = c1235360i8xLJ.LJFF;
        if (c1235750i9a2 != null) {
            str3 = c1235750i9a2.LIZ;
        } else {
            str3 = null;
        }
        pairArr[5] = TuplesKt.to("to_page", str3);
        pairArr[6] = TuplesKt.to("trace_risk", Integer.valueOf(c1235360i8xLJ.LJI.LIZIZ));
        SFWManager.LIZ("route", "route_finish", "internal_route_finish", MapsKt__MapsKt.mapOf(pairArr));
        if (c1235360i8xLJ.LJIILL != null && (c02g42 = c1235360i8xLJ.LJIILJJIL) != null) {
            C1235610i9M c1235610i9M2 = this.LIZ;
            Uri uri2 = c02g42.LIZJ;
            C1235750i9a c1235750i9a3 = c1235360i8xLJ.LJFF;
            if (c1235750i9a3 != null) {
                str4 = c1235750i9a3.LIZ;
            }
            c1235610i9M2.LJFF(uri2, str4, c02g42.toString(), c1235360i8xLJ.LJIIIIZZ, RouteLogType.InternalCheckout, null);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("CheckoutFinish Once Route, Result=");
        sb3.append(c1235360i8xLJ.LJI);
        StringBuilderCache.release(sb3);
    }

    public C1235600i9L(C1235610i9M c1235610i9M, RouteSceneDetector routeSceneDetector) {
        this.LIZ = c1235610i9M;
        this.LIZIZ = routeSceneDetector;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1235450i96 LIZ(android.app.Activity r31, java.lang.String r32, java.lang.String r33) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1235600i9L.LIZ(android.app.Activity, java.lang.String, java.lang.String):X.0i96");
    }
}
