package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0qqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570010qqi {

    @SerializedName("total_count")
    public int LIZ;

    @SerializedName("success_count")
    public int LIZIZ;

    @SerializedName("fail_count")
    public int LIZJ;

    @SerializedName("has_html")
    public boolean LIZLLL;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C1570010qqi() {
        this(0, 0, 0, false);
    }

    public final void LIZJ(int i) {
        this.LIZJ = i;
    }

    public final void LIZLLL(boolean z) {
        this.LIZLLL = z;
    }

    public final void LJ(int i) {
        this.LIZIZ = i;
    }

    public final void LJFF(int i) {
        this.LIZ = i;
    }

    public C1570010qqi(int i, int i2, int i3, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = z;
    }
}
