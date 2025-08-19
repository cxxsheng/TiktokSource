package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.log.parser.BizTraceInterceptor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18NE, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18NE {
    public static C18NG LIZ;

    public static void LIZ(AbstractC21288118Cm tracePoint) {
        Intrinsics.checkNotNullParameter(tracePoint, "tracePoint");
        C18NG c18ng = LIZ;
        if (c18ng != null) {
            c18ng.LIZ(tracePoint);
            SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tracePoint.LIZ);
            sb.append(": ");
            sb.append(tracePoint.LIZ());
            splashAdLogger.i("splash_ad_tracer", StringBuilderCache.release(sb));
        }
    }

    public static void LIZIZ(final int i) {
        if (!(!AnonymousClass0174.LIZ())) {
            return;
        }
        final C18NG c18ng = LIZ;
        if (c18ng != null) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.13FB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C18NE.LJ(c18ng, i);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.log.SplashAdNewTracer$end$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                }
            });
            SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("end: ");
            sb.append(i);
            splashAdLogger.i("splash_ad_tracer", StringBuilderCache.release(sb));
        }
        LIZ = null;
    }

    public static void LIZJ(C18NI traceParams) {
        C18NI c18ni;
        Intrinsics.checkNotNullParameter(traceParams, "traceParams");
        C18NG c18ng = LIZ;
        if (c18ng != null && (c18ni = c18ng.LIZ) != null) {
            String str = traceParams.LIZLLL;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c18ni.LIZLLL = str;
            c18ni.LJ = traceParams.LJ;
            c18ni.LJFF = traceParams.LJFF;
            c18ni.LJI = traceParams.LJI;
            c18ni.LJII = traceParams.LJII;
            c18ni.LJIIIIZZ = traceParams.LJIIIIZZ;
        }
    }

    public static void LIZLLL(boolean z) {
        if (!(!AnonymousClass0174.LIZ()) || LIZ != null) {
            return;
        }
        C18NI c18ni = new C18NI();
        c18ni.LIZ = z;
        LIZ = new C18NG(c18ni, CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC21287518Cg[]{new C21287618Ch(), new AbstractC21287518Cg() { // from class: X.18ME
            @Override // X.AbstractC21287518Cg
            public final boolean LIZIZ(AbstractC21288118Cm tracePoint) {
                Intrinsics.checkNotNullParameter(tracePoint, "tracePoint");
                if (!(tracePoint instanceof C18MI) && !(tracePoint instanceof C1783030wOI) && !(tracePoint instanceof MobTracePoint)) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
            @Override // X.AbstractC21287518Cg
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.util.List<? extends X.AbstractC21288118Cm> r13, java.util.Map<java.lang.String, java.lang.Object> r14) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 236
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C18ME.LIZ(java.util.List, java.util.Map):void");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(X.C18MI r3, com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint r4, java.util.Map<java.lang.String, java.lang.Object> r5) {
                /*
                    r2 = this;
                    if (r4 == 0) goto L3d
                    com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint$Mob r0 = r4.LIZLLL
                    if (r0 == 0) goto L3d
                    int[] r1 = X.C18MG.LIZ
                    int r0 = r0.ordinal()
                    r1 = r1[r0]
                    r0 = 1
                    if (r1 == r0) goto L2e
                    r0 = 2
                    if (r1 != r0) goto L3d
                    int r0 = r3.LIZJ()
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    java.lang.String r0 = "show_failed"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                L22:
                    java.lang.Object r1 = r0.getFirst()
                    java.lang.Object r0 = r0.getSecond()
                    r5.put(r1, r0)
                    return
                L2e:
                    int r0 = r3.LIZJ()
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    java.lang.String r0 = "check_filter"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                    goto L22
                L3d:
                    int r0 = r3.LIZJ()
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    java.lang.String r0 = "show_filter"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                    goto L22
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C18ME.LIZJ(X.18MI, com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint, java.util.Map):void");
            }
        }, new AbstractC21287518Cg() { // from class: X.18Ci
            public final String LIZ = "snap_shot";

            @Override // X.AbstractC21287518Cg
            public final boolean LIZIZ(AbstractC21288118Cm tracePoint) {
                Intrinsics.checkNotNullParameter(tracePoint, "tracePoint");
                if (!(tracePoint instanceof C18MI) && !(tracePoint instanceof C1783030wOI)) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC21287518Cg
            public final void LIZ(List<? extends AbstractC21288118Cm> targetList, Map<String, Object> dataMap) {
                Intrinsics.checkNotNullParameter(targetList, "targetList");
                Intrinsics.checkNotNullParameter(dataMap, "dataMap");
                String str = this.LIZ;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(targetList, 10));
                Iterator<? extends AbstractC21288118Cm> it = targetList.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().LIZ);
                }
                dataMap.put(str, arrayList);
            }
        }, new C21287418Cf(), new BizTraceInterceptor()}));
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start: ");
        sb.append(z);
        splashAdLogger.i("splash_ad_tracer", StringBuilderCache.release(sb));
    }

    public static void LJ(C18NG c18ng, int i) {
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "splash_ad_tracer", null, null, null, null, null, 124));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c18ng.LIZIZ(linkedHashMap);
        linkedHashMap.put("end_from", Integer.valueOf(i));
        c1570200qr1LIZ.LJIILIIL.LIZ(linkedHashMap);
        SplashAdServices.LIZLLL().updateSplashAdTrace(linkedHashMap);
        c1570200qr1LIZ.LIZIZ();
    }
}
