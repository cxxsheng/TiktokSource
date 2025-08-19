package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2061707vg {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("panels")
    public final List<String> LIZIZ;

    @SerializedName("opt_digg")
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2061707vg) {
            return CheckNpe.checkEqual(((C2061707vg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GamePanelConfig:%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C2061707vg() {
        this(false, new ArrayList(), false);
    }

    public C2061707vg(boolean z, List<String> panels, boolean z2) {
        Intrinsics.checkNotNullParameter(panels, "panels");
        this.LIZ = z;
        this.LIZIZ = panels;
        this.LIZJ = z2;
    }
}
