package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18NF, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18NF {
    public static Map<String, C18NG> LIZ;
    public static boolean LIZIZ;

    public static void LIZJ() {
        if (!(!AnonymousClass0174.LIZ())) {
            return;
        }
        final Map<String, C18NG> map = LIZ;
        if (map != null) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0WCZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C18NF.LJFF(map);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.log.TopViewTracer$end$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                }
            });
            SplashAdLogger.COMMON.i("top_view_tracer", "end");
        }
        LIZ = null;
    }

    public static void LJFF(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            ((C18NG) entry.getValue()).LIZ.LIZIZ = LIZIZ;
            C18NG c18ng = (C18NG) entry.getValue();
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "top_view_tracer", null, null, null, null, null, 124));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            c18ng.LIZIZ(linkedHashMap);
            c1570200qr1LIZ.LJIILIIL.LIZ(linkedHashMap);
            SplashAdServices.LIZLLL().updateTopViewTrace(linkedHashMap);
            c1570200qr1LIZ.LIZIZ();
        }
    }

    public static void LIZLLL(final String key, final AbstractC21288118Cm tracePoint) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(tracePoint, "tracePoint");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.18NL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C18NF.LIZ(key, tracePoint);
            }
        });
    }

    public static void LIZ(String key, AbstractC21288118Cm tracePoint) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(tracePoint, "tracePoint");
        Map<String, C18NG> map = LIZ;
        if (map != null) {
            C18NG c18ng = (C18NG) ((LinkedHashMap) map).get(key);
            if (c18ng != null) {
                c18ng.LIZ(tracePoint);
            }
            SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("adId: ");
            sb.append(key);
            sb.append(" - ");
            sb.append(tracePoint.LIZ);
            sb.append(": ");
            sb.append(tracePoint.LIZ());
            splashAdLogger.i("top_view_tracer", StringBuilderCache.release(sb));
        }
    }

    public static void LIZIZ(String key, C18MI tracePoint) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(tracePoint, "tracePoint");
        Map<String, C18NG> map = LIZ;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                if (true ^ Intrinsics.areEqual(entry.getKey(), key)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                C18NG c18ng = (C18NG) entry2.getValue();
                c18ng.getClass();
                Iterator it = ((ArrayList) c18ng.LIZJ).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((AbstractC21288118Cm) next).LIZ, "error")) {
                        if (next != null) {
                        }
                    }
                }
                ((C18NG) entry2.getValue()).LIZ(tracePoint);
                SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("adId: ");
                sb.append((String) entry2.getKey());
                sb.append(" - ");
                sb.append(tracePoint.LIZ);
                sb.append(": ");
                sb.append((Object) tracePoint.LIZ());
                splashAdLogger.i("top_view_tracer", StringBuilderCache.release(sb));
            }
        }
    }

    public static void LJ(String key, C18NI traceParams) {
        C18NG c18ng;
        C18NI c18ni;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(traceParams, "traceParams");
        if (!(!AnonymousClass0174.LIZ())) {
            return;
        }
        if (LIZ == null) {
            LIZ = new LinkedHashMap();
        }
        Map<String, C18NG> map = LIZ;
        if (map != null && ((LinkedHashMap) map).get(key) != null) {
            Map<String, C18NG> map2 = LIZ;
            if (map2 != null && (c18ng = (C18NG) ((LinkedHashMap) map2).get(key)) != null && (c18ni = c18ng.LIZ) != null) {
                c18ni.LIZJ = traceParams.LIZJ;
                return;
            }
            return;
        }
        C18NG c18ng2 = new C18NG(traceParams, CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC21287518Cg[]{new C21287618Ch(), new AbstractC21287518Cg() { // from class: X.18MD
            @Override // X.AbstractC21287518Cg
            public final boolean LIZIZ(AbstractC21288118Cm tracePoint) {
                Intrinsics.checkNotNullParameter(tracePoint, "tracePoint");
                if (!(tracePoint instanceof C18MI) && !(tracePoint instanceof MobTracePoint)) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
            @Override // X.AbstractC21287518Cg
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.util.List<? extends X.AbstractC21288118Cm> r13, java.util.Map<java.lang.String, java.lang.Object> r14) {
                /*
                    r12 = this;
                    java.lang.String r0 = "targetList"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    java.lang.String r0 = "dataMap"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    java.util.Iterator r11 = r13.iterator()
                    r4 = 0
                    r10 = 0
                    r3 = r4
                L11:
                    boolean r0 = r11.hasNext()
                    java.lang.String r6 = "show_filter"
                    java.lang.String r5 = "show_failed"
                    r8 = 2
                    java.lang.String r2 = "pick_failed"
                    r1 = -1
                    r7 = 1
                    if (r0 == 0) goto L79
                    java.lang.Object r9 = r11.next()
                    X.18Cm r9 = (X.AbstractC21288118Cm) r9
                    boolean r0 = r9 instanceof com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint
                    if (r0 == 0) goto L2b
                    r3 = r9
                L2b:
                    boolean r0 = r9 instanceof X.C18MI
                    if (r0 == 0) goto L11
                    X.18MI r9 = (X.C18MI) r9
                    r0 = r3
                    com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint r0 = (com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint) r0
                    if (r0 == 0) goto L6c
                    com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint$Mob r0 = r0.LIZLLL
                    if (r0 == 0) goto L6c
                    int[] r1 = X.C18MF.LIZ
                    int r0 = r0.ordinal()
                    r0 = r1[r0]
                    if (r0 == r7) goto L5f
                    if (r0 != r8) goto L6c
                    int r0 = r9.LIZJ()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r5, r0)
                L52:
                    java.lang.Object r1 = r0.getFirst()
                    java.lang.Object r0 = r0.getSecond()
                    r14.put(r1, r0)
                    r10 = 1
                    goto L11
                L5f:
                    int r0 = r9.LIZJ()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
                    goto L52
                L6c:
                    int r0 = r9.LIZJ()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r6, r0)
                    goto L52
                L79:
                    if (r10 != 0) goto Lac
                    com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint r3 = (com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint) r3
                    if (r3 == 0) goto L81
                    com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint$Mob r4 = r3.LIZLLL
                L81:
                    com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint$Mob r0 = com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint.Mob.SHOW_SUCCESS
                    if (r4 == r0) goto Lac
                    if (r3 == 0) goto L93
                    com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint$Mob r0 = r3.LIZLLL
                    if (r0 == 0) goto L93
                    int[] r1 = X.C18MF.LIZ
                    int r0 = r0.ordinal()
                    r1 = r1[r0]
                L93:
                    r0 = 10502(0x2906, float:1.4716E-41)
                    if (r1 == r7) goto Lb6
                    if (r1 == r8) goto Lad
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r6, r0)
                La1:
                    java.lang.Object r1 = r0.getFirst()
                    java.lang.Object r0 = r0.getSecond()
                    r14.put(r1, r0)
                Lac:
                    return
                Lad:
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r5, r0)
                    goto La1
                Lb6:
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
                    goto La1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C18MD.LIZ(java.util.List, java.util.Map):void");
            }
        }, new C21287418Cf()}));
        Map<String, C18NG> map3 = LIZ;
        if (map3 != null) {
            map3.put(key, c18ng2);
        }
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start: ");
        sb.append(key);
        splashAdLogger.i("top_view_tracer", StringBuilderCache.release(sb));
    }
}
