package X;

import com.bytedance.ies.android.rifle.container.ContainerActivityStrategy;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0q6R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541320q6R {
    public final RifleLoaderBuilder LIZ;
    public final ContainerActivityStrategy LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1541320q6R) {
            return CheckNpe.checkEqual(((C1541320q6R) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RifleActivityLoaderBundle:%s,%s", LIZ());
    }

    public C1541320q6R() {
        this(null, null);
    }

    public C1541320q6R(RifleLoaderBuilder rifleLoaderBuilder, ContainerActivityStrategy containerActivityStrategy) {
        this.LIZ = rifleLoaderBuilder;
        this.LIZIZ = containerActivityStrategy;
    }
}
