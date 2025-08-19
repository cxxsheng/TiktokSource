package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07yf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2080207yf {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("head_plug")
    public final float LIZIZ;

    @SerializedName("un_head_plug")
    public final float LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2080207yf) {
            return CheckNpe.checkEqual(((C2080207yf) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameLiveAudioVolumeConfig:%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final float LIZIZ() {
        return this.LIZIZ;
    }

    public final float LIZLLL() {
        return this.LIZJ;
    }

    public C2080207yf() {
        this(false, 0.5f, 0.01f);
    }

    public C2080207yf(boolean z, float f, float f2) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
