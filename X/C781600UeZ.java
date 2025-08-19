package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UeZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781600UeZ {
    public final List<InterfaceC1844670xzi> LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C781600UeZ) {
            return CheckNpe.checkEqual(((C781600UeZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMShareProfileLoaderResponse:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C781600UeZ(List<? extends InterfaceC1844670xzi> users, boolean z) {
        Intrinsics.checkNotNullParameter(users, "users");
        this.LIZ = users;
        this.LIZIZ = z;
    }
}
