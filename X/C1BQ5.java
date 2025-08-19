package X;

import com.bytedance.nita.api.NitaSchdulerType;
import com.ss.android.ugc.aweme.api.smooth.AbsHomePageStrategy;

/* renamed from: X.1BQ5, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BQ5 extends AbsHomePageStrategy<NitaSchdulerType> {
    public static final C1BQ5 LIZIZ = new C1BQ5();

    @Override // com.ss.android.ugc.aweme.api.smooth.AbsHomePageStrategy
    public final AbsHomePageStrategy<NitaSchdulerType> LIZ() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.api.smooth.AbsHomePageStrategy
    public final /* bridge */ /* synthetic */ NitaSchdulerType LIZIZ() {
        return LIZJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001b A[PHI: r0
      0x001b: PHI (r0v1 X.0Ued) = (r0v0 X.0Ued), (r0v8 X.0Ued) binds: [B:3:0x0002, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.nita.api.NitaSchdulerType LIZJ() {
        /*
            X.0Ued r0 = X.C1BQ6.LIZ
            if (r0 != 0) goto L1b
            com.bytedance.ies.abmock.ABManager r0 = com.bytedance.ies.abmock.ABManager.getInstance()
            r1 = 1
            java.lang.String r2 = "home_tab_preload_exp"
            r3 = 31744(0x7c00, float:4.4483E-41)
            java.lang.Class<X.0Ued> r4 = X.C781640Ued.class
            X.0Ued r5 = X.C1BQ6.LIZ
            java.lang.Object r0 = r0.getValueSafely(r1, r2, r3, r4, r5)
            X.0Ued r0 = (X.C781640Ued) r0
            X.C1BQ6.LIZ = r0
            if (r0 == 0) goto L2a
        L1b:
            java.lang.Boolean r1 = r0.LIZ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L2a
            com.bytedance.nita.api.NitaSchdulerType r0 = com.bytedance.nita.api.NitaSchdulerType.AT_ONCE
            return r0
        L2a:
            com.bytedance.nita.api.NitaSchdulerType r0 = com.bytedance.nita.api.NitaSchdulerType.IDEL
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BQ5.LIZJ():com.bytedance.nita.api.NitaSchdulerType");
    }
}
