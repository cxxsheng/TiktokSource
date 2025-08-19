package X;

import X.InterfaceC20346414cd;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14ce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20346514ce<C extends InterfaceC20346414cd> {
    public final int LIZ;
    public final InterfaceC20346214cb<C> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20346514ce) {
            return CheckNpe.checkEqual(((C20346514ce) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoadTask:%s,%s", LIZ());
    }

    public C20346514ce(int i, InterfaceC20346214cb<C> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.LIZ = i;
        this.LIZIZ = factory;
    }
}
