package X;

import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;

/* renamed from: X.0PdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653420PdJ {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String LIZ;

    @SerializedName("type")
    public int LIZIZ = 2;

    @SerializedName("offset")
    public Double LIZJ;

    @SerializedName("url")
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final void LIZLLL(String str) {
        this.LIZ = str;
    }

    public final void LJ(int i) {
        this.LIZIZ = i;
    }

    public final void LJFF(String str) {
        this.LIZLLL = str;
    }
}
