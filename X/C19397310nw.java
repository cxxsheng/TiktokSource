package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.10nw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19397310nw<T> {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    @SerializedName("data")
    public final T LIZJ;

    public final T LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C19397310nw() {
        this(-1, null, null);
    }

    public final boolean LIZJ() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public C19397310nw(int i, String str, T t2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = t2;
    }
}
