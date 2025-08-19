package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.030B, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C030B {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public final InterfaceC803402yD LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C030B) {
            return CheckNpe.checkEqual(((C030B) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeatureProviderPair:%s,%s", LIZ());
    }

    public C030B(String name, InterfaceC803402yD provider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = name;
        this.LIZIZ = provider;
    }
}
