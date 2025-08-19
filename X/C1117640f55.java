package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0f55, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117640f55<T> {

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

    public C1117640f55() {
        this(-1, null, null);
    }

    public final boolean LIZJ() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public C1117640f55(int i, String str, T t2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = t2;
    }
}
