package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0dcS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061450dcS {

    @SerializedName("data")
    public C1061460dcT LIZ;

    @SerializedName("status_code")
    public Integer LIZIZ;

    public final C1061460dcT LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        Integer numLIZ;
        C1061460dcT c1061460dcT = this.LIZ;
        if (c1061460dcT == null || (numLIZ = c1061460dcT.LIZ()) == null || numLIZ.intValue() != 1) {
            return false;
        }
        return true;
    }
}
