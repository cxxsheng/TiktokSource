package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0hou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1222930hou {

    @SerializedName("doc_id")
    public long LIZ;

    @SerializedName("rank")
    public int LIZIZ;

    @SerializedName("ts")
    public long LIZJ;

    @SerializedName("type")
    public int LIZLLL = 1;

    @SerializedName("detail")
    public String LJ = "";

    public final int hashCode() {
        return (int) this.LIZ;
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final void LIZIZ(String str) {
        this.LJ = str;
    }

    public final void LIZJ(long j) {
        this.LIZ = j;
    }

    public final void LIZLLL(int i) {
        this.LIZIZ = i;
    }

    public final void LJ(long j) {
        this.LIZJ = j;
    }

    public final void LJFF(int i) {
        this.LIZLLL = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1222930hou) {
            C1222930hou c1222930hou = (C1222930hou) obj;
            if (c1222930hou.LIZ == this.LIZ && c1222930hou.LIZJ == this.LIZJ && c1222930hou.LIZLLL == this.LIZLLL) {
                return true;
            }
            return false;
        }
        return false;
    }
}
