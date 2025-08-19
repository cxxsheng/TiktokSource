package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AuK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281770AuK {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("filters")
    public final List<C1458740nxF> LIZIZ;

    @SerializedName("sys_rom")
    public final List<C961100b0b> LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C281770AuK) {
            return CheckNpe.checkEqual(((C281770AuK) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameFilterFloatWindowConfig:%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<C1458740nxF> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C961100b0b> LIZLLL() {
        return this.LIZJ;
    }

    public C281770AuK() {
        this(false, new ArrayList(), new ArrayList());
    }

    public C281770AuK(boolean z, List<C1458740nxF> filters, List<C961100b0b> sysRoms) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(sysRoms, "sysRoms");
        this.LIZ = z;
        this.LIZIZ = filters;
        this.LIZJ = sysRoms;
    }
}
