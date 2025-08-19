package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0hot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1222920hot {

    @SerializedName("doc_id")
    public long LIZ;

    @SerializedName("type")
    public int LIZIZ;

    @SerializedName("rank")
    public int LIZJ;

    @SerializedName("ts")
    public long LIZLLL;

    @SerializedName("detail")
    public String LJ = "";

    public final void LJI() {
        this.LIZIZ = 0;
    }

    public final int hashCode() {
        return (int) this.LIZ;
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final void LIZJ(String str) {
        this.LJ = str;
    }

    public final void LIZLLL(long j) {
        this.LIZ = j;
    }

    public final void LJ(int i) {
        this.LIZJ = i;
    }

    public final void LJFF(long j) {
        this.LIZLLL = j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1222920hot) {
            C1222920hot c1222920hot = (C1222920hot) obj;
            if (c1222920hot.LIZ == this.LIZ && c1222920hot.LIZIZ == this.LIZIZ) {
                return true;
            }
            return false;
        }
        return false;
    }
}
