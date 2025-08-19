package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U87, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U87 {
    public final InterfaceC741680SwN LIZ;
    public boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0U87) {
            return CheckNpe.checkEqual(((C0U87) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplatePackData:%s,%s,%s", LIZ());
    }

    public C0U87(InterfaceC741680SwN pack, boolean z) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        this.LIZ = pack;
        this.LIZIZ = z;
        this.LIZJ = true;
    }
}
