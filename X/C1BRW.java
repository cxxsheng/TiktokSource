package X;

import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.1BRW, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BRW implements InterfaceC21636619fF {
    public static final Map<String, IEnterTabPredict.SCENE[]> LIZIZ = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0040 A[PHI: r0
      0x0040: PHI (r0v4 X.037a) = (r0v3 X.037a), (r0v16 X.037a) binds: [B:10:0x0027, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(X.C1BN7 r10, com.ss.android.ugc.aweme.api.tab.IEnterTabPredict.SCENE r11, androidx.lifecycle.LifecycleOwner r12) {
        /*
            java.lang.String r0 = "predictScene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
            r3 = 0
            if (r0 != 0) goto L1f
            if (r10 == 0) goto L1e
        Lc:
            java.lang.String r1 = r10.tabId()
            if (r1 == 0) goto L1e
            com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IBusinessEnterEventConsumer$Companion r0 = com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IBusinessEnterEventConsumer.j1
            r0.getClass()
            com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IBusinessEnterEventConsumer r0 = com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IBusinessEnterEventConsumer.Companion.LIZ(r12)
            r0.onPredictEvent(r11, r1)
        L1e:
            return r3
        L1f:
            X.037a r0 = X.C8328037b.LIZ
            java.lang.String r1 = r10.tabId()
            X.037a r0 = X.C8328037b.LIZIZ
            if (r0 != 0) goto L40
            com.bytedance.ies.abmock.ABManager r4 = com.bytedance.ies.abmock.ABManager.getInstance()
            r5 = 1
            java.lang.String r6 = "home_tab_enter_predict_exp"
            r7 = 31744(0x7c00, float:4.4483E-41)
            java.lang.Class<X.037a> r8 = X.C8327037a.class
            X.037a r9 = X.C8328037b.LIZ
            java.lang.Object r0 = r4.getValueSafely(r5, r6, r7, r8, r9)
            X.037a r0 = (X.C8327037a) r0
            X.C8328037b.LIZIZ = r0
            if (r0 == 0) goto Lc
        L40:
            boolean r0 = r0.LIZJ(r1)
            if (r0 == 0) goto Lc
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.api.tab.IEnterTabPredict$SCENE[]> r2 = X.C1BRW.LIZIZ
            java.lang.String r1 = r10.tabId()
            r0 = r2
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r1)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            if (r1 != 0) goto L6b
            r0 = r10
            com.ss.android.ugc.aweme.api.tab.IEnterTabPredict r0 = (com.ss.android.ugc.aweme.api.tab.IEnterTabPredict) r0
            com.ss.android.ugc.aweme.api.tab.IEnterTabPredict$SCENE[] r1 = r0.LJJIIJ()
            boolean r0 = com.ss.android.ugc.aweme.homepage.tab.monitor.stat.HomeStateSeriesExp.LIZ()
            if (r0 == 0) goto L6b
            java.lang.String r0 = r10.tabId()
            r2.put(r0, r1)
        L6b:
            boolean r0 = kotlin.collections.ArraysKt.contains(r1, r11)
            if (r0 == 0) goto Lc
            r0 = r10
            com.ss.android.ugc.aweme.api.tab.IEnterTabPredict r0 = (com.ss.android.ugc.aweme.api.tab.IEnterTabPredict) r0
            r0.LJJII(r11)
            r3 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BRW.LIZ(X.1BN7, com.ss.android.ugc.aweme.api.tab.IEnterTabPredict$SCENE, androidx.lifecycle.LifecycleOwner):boolean");
    }
}
