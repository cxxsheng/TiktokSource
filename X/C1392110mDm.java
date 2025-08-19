package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mDm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392110mDm {

    @SerializedName("doubleDirection")
    public final boolean LIZ;

    @SerializedName("min")
    public final int LIZIZ;

    @SerializedName("max")
    public final int LIZJ;

    @SerializedName("value")
    public final int LIZLLL;

    @SerializedName("tag")
    public final String LJ;

    @SerializedName("name")
    public final String LJFF;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1392110mDm) {
            return CheckNpe.checkEqual(((C1392110mDm) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ItemsBean:%s,%s,%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public C1392110mDm() {
        this(false, 0, 0, 0, "", "");
    }

    public C1392110mDm(boolean z, int i, int i2, int i3, String tag, String name) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = tag;
        this.LJFF = name;
    }
}
