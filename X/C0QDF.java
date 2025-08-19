package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QDF, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QDF implements C0QDC {
    public final HashMap<String, HashMap<String, String>> LIZ;
    public final HashMap<String, String> LIZIZ;
    public final C0QDG LIZJ;

    @Override // X.C0QDC
    public final C0QD1 LIZ(C0QD1 c0qd1) {
        return new C0QDJ(this, c0qd1);
    }

    public C0QDF(HashMap offsetLayoutConfigMap, HashMap offsetUIFeatureMap, C670820QCv provider) {
        Intrinsics.checkNotNullParameter(offsetLayoutConfigMap, "offsetLayoutConfigMap");
        Intrinsics.checkNotNullParameter(offsetUIFeatureMap, "offsetUIFeatureMap");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = offsetLayoutConfigMap;
        this.LIZIZ = offsetUIFeatureMap;
        this.LIZJ = provider;
    }
}
