package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Txi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767990Txi {
    public final InterfaceC741680SwN LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C767990Txi) {
            return CheckNpe.checkEqual(((C767990Txi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnifyEditorApi$OnTrimChangedEvent:%s,%s,%s", LIZ());
    }

    public C767990Txi(InterfaceC741680SwN pack, int i, int i2) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        this.LIZ = pack;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
