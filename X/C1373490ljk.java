package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ljk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373490ljk {
    public final InterfaceC383470Ety LIZ;
    public final InterfaceC762870TpS LIZIZ;
    public boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1373490ljk) {
            return CheckNpe.checkEqual(((C1373490ljk) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UIAreaElement:%s,%s,%s", LIZIZ());
    }

    public static C1373490ljk LIZ(C1373490ljk c1373490ljk) {
        InterfaceC383470Ety apiComponent = c1373490ljk.LIZ;
        InterfaceC762870TpS lifecycle = c1373490ljk.LIZIZ;
        boolean z = c1373490ljk.LIZJ;
        c1373490ljk.getClass();
        Intrinsics.checkNotNullParameter(apiComponent, "apiComponent");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        return new C1373490ljk(apiComponent, lifecycle, z);
    }

    public C1373490ljk(InterfaceC383470Ety apiComponent, InterfaceC762870TpS lifecycle, boolean z) {
        Intrinsics.checkNotNullParameter(apiComponent, "apiComponent");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.LIZ = apiComponent;
        this.LIZIZ = lifecycle;
        this.LIZJ = z;
    }
}
