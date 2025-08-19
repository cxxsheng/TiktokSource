package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.0q68, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541130q68 {

    @SerializedName("enable_hardware_acceleration")
    public final boolean LIZ;

    @SerializedName("is_cutout_android")
    public final List<String> LIZIZ;

    @SerializedName("allow_file_access")
    public final boolean LIZJ;

    public C1541130q68() {
        this(false, null, false, 7, null);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1541130q68) {
            return CheckNpe.checkEqual(((C1541130q68) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WebViewSettings:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public C1541130q68(boolean z, List<String> list, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = z2;
    }

    public C1541130q68(boolean z, List list, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? C2397561Imd.LIZ : list, (i & 4) != 0 ? false : z2);
    }
}
