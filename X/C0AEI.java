package X;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0AEI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AEI extends AbstractC650230PVq {

    @SerializedName("anchor_id")
    public final long LIZ;

    @SerializedName("cmd")
    public final int LIZIZ;

    @SerializedName("row")
    public final int LIZJ;

    @SerializedName("score")
    public final float LIZLLL;
    public String LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0AEI) {
            return CheckNpe.checkEqual(((C0AEI) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KtvMidiSeiModel:%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final float LJ() {
        return this.LIZLLL;
    }

    public C0AEI() {
        this(0L, 0, 0, 0.0f);
    }

    public final String LIZIZ() {
        if (TextUtils.isEmpty(this.LJ)) {
            this.LJ = String.valueOf(this.LIZ);
        }
        return this.LJ;
    }

    public C0AEI(long j, int i, int i2, float f) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = f;
        this.LJ = "";
    }
}
