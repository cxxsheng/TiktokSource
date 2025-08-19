package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HMQ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HMQ {
    public boolean LIZ;
    public final C0HMO LIZIZ;
    public final C0HMO LIZJ;
    public final C0HMO LIZLLL;

    public /* synthetic */ C0HMQ() {
        this(false, new C0HMO(false, 3300000L), new C0HMO(false, 3300000L), new C0HMO(false, 40000L));
    }

    public C0HMQ(boolean z, C0HMO chinaMobileConfig, C0HMO chinaTelecomConfig, C0HMO chinaUnicomConfig) {
        Intrinsics.checkNotNullParameter(chinaMobileConfig, "chinaMobileConfig");
        Intrinsics.checkNotNullParameter(chinaTelecomConfig, "chinaTelecomConfig");
        Intrinsics.checkNotNullParameter(chinaUnicomConfig, "chinaUnicomConfig");
        this.LIZ = z;
        this.LIZIZ = chinaMobileConfig;
        this.LIZJ = chinaTelecomConfig;
        this.LIZLLL = chinaUnicomConfig;
    }
}
