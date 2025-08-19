package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.1AVu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184791AVu {

    @SerializedName("has_next")
    public final boolean LIZ;

    @SerializedName("cursor")
    public final String LIZIZ;

    @SerializedName("friend_list")
    public List<C2184761AVr> LIZJ;

    @SerializedName("repay_type")
    public final int LIZLLL;

    @SerializedName("msg_style")
    public final int LJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<C2184761AVr> LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C2184791AVu() {
        this(false, null, null, 0, 0);
    }

    public final void LJ(List<C2184761AVr> list) {
        this.LIZJ = list;
    }

    public C2184791AVu(boolean z, String str, List<C2184761AVr> list, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
