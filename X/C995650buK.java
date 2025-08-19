package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0buK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995650buK {
    public final String LIZ;
    public final C992020boT LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C995650buK) {
            return CheckNpe.checkEqual(((C995650buK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyC2BulletCard$PendingEvent:%s,%s", LIZ());
    }

    public C995650buK(String name, C992020boT params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = name;
        this.LIZIZ = params;
    }
}
