package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0qJF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1549260qJF {

    @SerializedName("successCount")
    public int LIZ;

    @SerializedName("domainCount")
    public int LIZIZ;

    @SerializedName("failCount")
    public int LIZJ;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1549260qJF() {
        this(0, 0, 0);
    }

    public final int LIZLLL() {
        int i = this.LIZ;
        return this.LIZIZ + i + i;
    }

    public final float LIZIZ() {
        return this.LIZJ / LIZLLL();
    }

    public final void LJ(int i) {
        this.LIZJ = i;
    }

    public final void LJFF(int i) {
        this.LIZ = i;
    }

    public C1549260qJF(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
