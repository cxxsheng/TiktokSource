package X;

import android.util.Pair;
import com.bytedance.helios.api.consumer.ControlExtra;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.helios.sdk.detector.ApiConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iRq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247070iRq {
    public static final ArrayList<Integer> LIZ = CollectionsKt__CollectionsKt.arrayListOf(102701, 102700);

    public static boolean LIZLLL(PrivacyEventLegacy privacyEventLegacy) {
        if (Intrinsics.areEqual(privacyEventLegacy.I, "binder") && !HeliosEnvImpl.get().LJIIZILJ(privacyEventLegacy.K)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("this event only support bytex: id=");
            sb.append(privacyEventLegacy.K);
            C1247770iSy.LJ("Helios-Log-Monitor-Ability-Api-Call", StringBuilderCache.release(sb));
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(int r4) {
        /*
            com.bytedance.helios.sdk.HeliosEnvImpl r1 = com.bytedance.helios.sdk.HeliosEnvImpl.get()
            java.lang.String r0 = "HeliosEnvImpl.get()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            boolean r0 = r1.LJFF()
            r3 = 1
            if (r0 == 0) goto L4b
            X.0iSG r2 = X.C1247690iSq.LIZIZ
            if (r2 == 0) goto L4b
            java.util.Map<java.lang.Integer, X.0iSF> r1 = X.C1247690iSq.LIZLLL
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r1 = r1.get(r0)
            X.0iSF r1 = (X.C1247320iSF) r1
            if (r1 != 0) goto L3c
            java.util.HashMap<java.lang.Integer, X.0iQy> r0 = X.C1246540iQz.LIZ
            com.bytedance.helios.sdk.detector.ApiConfig r0 = X.C1246540iQz.LIZIZ(r4)
            if (r0 == 0) goto L49
            java.lang.String r1 = r0.LIZ
        L2e:
            java.util.Map<java.lang.String, X.0iSF> r0 = X.C1247690iSq.LIZJ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r1)
            X.0iSF r1 = (X.C1247320iSF) r1
            if (r1 != 0) goto L3c
            X.0iSF r1 = r2.LJI
        L3c:
            boolean r0 = r1.LIZ
            if (r0 != 0) goto L48
            boolean r0 = r1.LIZIZ
            if (r0 != 0) goto L48
            boolean r0 = r1.LIZLLL
            if (r0 == 0) goto L4b
        L48:
            return r3
        L49:
            r1 = 0
            goto L2e
        L4b:
            java.util.ArrayList<java.lang.Integer> r1 = X.C1247070iRq.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L48
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1247070iRq.LIZJ(int):boolean");
    }

    @JvmStatic
    public static final void LIZIZ(final PrivacyEventLegacy privacyEventLegacy) {
        if (LIZJ(privacyEventLegacy.K) && LIZLLL(privacyEventLegacy)) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap<Integer, AbstractC1246530iQy> map = C1246540iQz.LIZ;
            final AbstractC1246530iQy abstractC1246530iQyLIZ = C1246540iQz.LIZ(privacyEventLegacy.K);
            if (abstractC1246530iQyLIZ != null) {
                ApiConfig config = abstractC1246530iQyLIZ.LIZLLL(privacyEventLegacy.K);
                StringBuilder sb = StringBuilderCache.get();
                Intrinsics.checkExpressionValueIsNotNull(config, "config");
                sb.append(config.LIZLLL);
                sb.append(".");
                sb.append(privacyEventLegacy.L);
                sb.append(" ");
                sb.append("SensitiveApiException");
                final Throwable th = new Throwable(StringBuilderCache.release(sb));
                C1248390iTy.LIZIZ.LIZ(3, privacyEventLegacy);
                HandlerThreadC1247410iSO.LJ().post(new Runnable() { // from class: X.0iRv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("handleInvoke id=");
                        sb2.append(privacyEventLegacy.K);
                        sb2.append(" calledTime=");
                        sb2.append(jCurrentTimeMillis);
                        sb2.append(" eventSource=");
                        sb2.append(privacyEventLegacy.I);
                        C1247770iSy.LJ("Helios-Log-Monitor-Ability-Api-Call", StringBuilderCache.release(sb2));
                        abstractC1246530iQyLIZ.LJFF(privacyEventLegacy, th);
                        C1248390iTy.LIZIZ.LIZ(4, privacyEventLegacy);
                    }
                });
            }
            C1247660iSn.LIZ(jCurrentTimeMillis, "handleInvoke", false);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("triggerInvokeAction: not enabled, return id=");
        sb2.append(privacyEventLegacy.K);
        sb2.append(" calledTime=");
        sb2.append(privacyEventLegacy.U);
        C1247770iSy.LJ("Helios-Log-Monitor-Ability-Api-Call", StringBuilderCache.release(sb2));
    }

    @JvmStatic
    public static final Pair<Boolean, Object> LIZ(final PrivacyEventLegacy privacyEventLegacy) {
        Triple triple;
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        if (heliosEnvImpl.LJFF() && LIZLLL(privacyEventLegacy)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleIntercept: eventId=");
            sb.append(privacyEventLegacy.K);
            sb.append(" calledTime=");
            sb.append(privacyEventLegacy.U);
            sb.append(" eventSource=");
            sb.append(privacyEventLegacy.I);
            C1247770iSy.LJ("Helios-Log-Monitor-Ability-Api-Call", StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            String name = threadCurrentThread.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "Thread.currentThread().name");
            privacyEventLegacy.H0 = name;
            C1248390iTy c1248390iTy = C1248390iTy.LIZIZ;
            c1248390iTy.LIZ(0, privacyEventLegacy);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(privacyEventLegacy.g2);
            sb2.append(".");
            sb2.append(privacyEventLegacy.p2);
            String strRelease = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("handleIntercept id=");
            sb3.append(privacyEventLegacy.K);
            sb3.append(" name=");
            sb3.append(strRelease);
            sb3.append(" returnType=");
            sb3.append(privacyEventLegacy.u1.getReturnType());
            sb3.append(" calledTime=");
            sb3.append(privacyEventLegacy.U);
            sb3.append(" reflection=");
            sb3.append(privacyEventLegacy.Z);
            C1247770iSy.LJ("Helios-Intercept-Api", StringBuilderCache.release(sb3));
            if (C1247800iT1.LIZLLL.LIZIZ(privacyEventLegacy, true)) {
                privacyEventLegacy.f7556X = "SensitiveApiInterceptException";
                ControlExtra controlExtra = privacyEventLegacy.u1;
                Object obj = controlExtra.getInterceptResult().second;
                if (obj != null) {
                    privacyEventLegacy.V.put("returnResult", obj.toString());
                }
                String returnType = controlExtra.getReturnType();
                if (returnType != null) {
                    privacyEventLegacy.V.put("returnType", returnType);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("actionIntercept id=");
                sb4.append(privacyEventLegacy.K);
                sb4.append(" calledTime=");
                sb4.append(privacyEventLegacy.U);
                sb4.append(" returnType=");
                sb4.append(privacyEventLegacy.u1.getReturnType());
                sb4.append(" returnResult=");
                sb4.append(privacyEventLegacy.u1.getInterceptResult().second);
                C1247770iSy.LJ("Helios-Intercept-Api", StringBuilderCache.release(sb4));
                Pair<Boolean, Object> interceptResult = privacyEventLegacy.u1.getInterceptResult();
                triple = new Triple(Boolean.TRUE, interceptResult.first, interceptResult.second);
            } else {
                Boolean bool = Boolean.FALSE;
                triple = new Triple(bool, bool, null);
            }
            if (((Boolean) triple.getFirst()).booleanValue()) {
                final Throwable th = new Throwable("SensitiveApiInterceptException");
                HandlerThreadC1247410iSO.LJ().post(new Runnable() { // from class: X.0iRz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        privacyEventLegacy.LJJIIZI(th);
                        C1248390iTy.LIZIZ.LIZ(1, privacyEventLegacy);
                        C1247580iSf.LIZIZ(privacyEventLegacy);
                    }
                });
            }
            c1248390iTy.LIZ(2, privacyEventLegacy);
            Pair<Boolean, Object> pair = new Pair<>(triple.getSecond(), triple.getThird());
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            HeliosEnvImpl heliosEnvImpl2 = HeliosEnvImpl.get();
            Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl2, "HeliosEnvImpl.get()");
            if (!heliosEnvImpl2.LJIIL.LJIJJLI()) {
                C1247720iSt c1247720iStLIZJ = C1247720iSt.LIZJ(jCurrentTimeMillis2, "handleIntercept");
                c1247720iStLIZJ.LIZ(privacyEventLegacy.I, "eventSource");
                c1247720iStLIZJ.LIZ(Integer.valueOf(privacyEventLegacy.K), "eventId");
                HeliosEnvImpl heliosEnvImpl3 = HeliosEnvImpl.get();
                Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl3, "HeliosEnvImpl.get()");
                if (!heliosEnvImpl3.LJIIL.LJIJJLI()) {
                    C1247580iSf.LIZIZ(c1247720iStLIZJ);
                }
            }
            return pair;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("triggerInterceptAction: not enabled, return id=");
        sb5.append(privacyEventLegacy.K);
        sb5.append(" calledTime=");
        sb5.append(privacyEventLegacy.U);
        C1247770iSy.LJ("Helios-Log-Monitor-Ability-Api-Call", StringBuilderCache.release(sb5));
        return new Pair<>(Boolean.FALSE, null);
    }
}
