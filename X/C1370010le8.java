package X;

import com.bef.effectsdk.BuildConfig;
import com.google.common.base.Supplier;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0le8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1370010le8 {
    public final Supplier<String> LIZ;
    public final Supplier<String> LIZIZ;
    public final Supplier<String> LIZJ;
    public final Supplier<String> LIZLLL;
    public final Supplier<String> LJ;
    public final Supplier<String> LJFF;
    public final Supplier<String> LJI;
    public final Supplier<String> LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1370010le8) {
            return CheckNpe.checkEqual(((C1370010le8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EffectParams:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1370010le8(Supplier panelProvider) {
        Supplier deviceIdProvider = new Supplier() { // from class: X.0L9x
            @Override // com.google.common.base.Supplier
            public final Object get() {
                C2268221DjV.LIZ().getApplicationService().getClass();
                return TeaAgent.getServerDeviceId();
            }
        };
        Supplier appIdProvider = new Supplier() { // from class: X.0leA
            @Override // com.google.common.base.Supplier
            public final Object get() {
                return C2316521FfD.LJJLIIIJJIZ();
            }
        };
        Supplier regionProvider = new Supplier() { // from class: X.0le9
            @Override // com.google.common.base.Supplier
            public final Object get() {
                return C1GAI.LJ(10);
            }
        };
        Supplier appVersionProvider = new Supplier() { // from class: X.0L9y
            @Override // com.google.common.base.Supplier
            public final Object get() {
                return ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
            }
        };
        Supplier effectSdkVersionProvider = new Supplier() { // from class: X.0leF
            @Override // com.google.common.base.Supplier
            public final Object get() {
                C2268221DjV.LIZ().LJJZZIII().getEffectSDKVersion();
                return BuildConfig.VERSION_NAME;
            }
        };
        Supplier effectChannelProvider = new Supplier() { // from class: X.0leB
            @Override // com.google.common.base.Supplier
            public final Object get() {
                return C2316521FfD.LJJLIIIJJI();
            }
        };
        Supplier effectAccessKeyProvider = new Supplier() { // from class: X.0leE
            @Override // com.google.common.base.Supplier
            public final Object get() {
                return C2268221DjV.LIZ().LJJZZIII().LIZIZ();
            }
        };
        Intrinsics.checkNotNullParameter(deviceIdProvider, "deviceIdProvider");
        Intrinsics.checkNotNullParameter(appIdProvider, "appIdProvider");
        Intrinsics.checkNotNullParameter(regionProvider, "regionProvider");
        Intrinsics.checkNotNullParameter(appVersionProvider, "appVersionProvider");
        Intrinsics.checkNotNullParameter(panelProvider, "panelProvider");
        Intrinsics.checkNotNullParameter(effectSdkVersionProvider, "effectSdkVersionProvider");
        Intrinsics.checkNotNullParameter(effectChannelProvider, "effectChannelProvider");
        Intrinsics.checkNotNullParameter(effectAccessKeyProvider, "effectAccessKeyProvider");
        this.LIZ = deviceIdProvider;
        this.LIZIZ = appIdProvider;
        this.LIZJ = regionProvider;
        this.LIZLLL = appVersionProvider;
        this.LJ = panelProvider;
        this.LJFF = effectSdkVersionProvider;
        this.LJI = effectChannelProvider;
        this.LJII = effectAccessKeyProvider;
    }
}
