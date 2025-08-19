package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PSK, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PSK {

    @SerializedName("uid")
    public String LIZ;

    @SerializedName("r")
    public int LIZIZ;

    @SerializedName("x")
    public float LIZJ;

    @SerializedName("y")
    public float LIZLLL;

    @SerializedName("w")
    public float LJ;

    @SerializedName("h")
    public float LJFF;

    public final float LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LJ;
    }

    public final float LIZLLL() {
        return this.LIZJ;
    }

    public final float LJ() {
        return this.LIZLLL;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C0PSK)) {
            return false;
        }
        C0PSK c0psk = (C0PSK) obj;
        if (!Intrinsics.areEqual(this.LIZ, c0psk.LIZ) || this.LIZIZ != c0psk.LIZIZ || Math.abs(this.LIZJ - c0psk.LIZJ) >= 0.02f || Math.abs(this.LIZLLL - c0psk.LIZLLL) >= 0.02f || Math.abs(this.LJ - c0psk.LJ) >= 0.02f || Math.abs(this.LJFF - c0psk.LJFF) >= 0.02f) {
            return false;
        }
        return true;
    }
}
