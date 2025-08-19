package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0FRL, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FRL {

    @SerializedName("list_search_empty_text")
    public String LIZ = "暂时没有找到相关朋友";

    @SerializedName("list_default")
    public C0FRM LIZIZ;

    @SerializedName("list_homepage")
    public C0FRM LIZJ;

    @SerializedName("apply")
    public C0FRM LIZLLL;

    @SerializedName("list_mutual")
    public C0FRM LJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final void LIZJ(C0FRM c0frm) {
        this.LIZLLL = c0frm;
    }

    public final void LIZLLL(C0FRM c0frm) {
        this.LIZIZ = c0frm;
    }

    public final void LJ(C0FRM c0frm) {
        this.LIZJ = c0frm;
    }

    public final void LJFF(C0FRM c0frm) {
        this.LJ = c0frm;
    }

    public final C0FRM LIZIZ(String str) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case 93029230:
                if (!str.equals("apply")) {
                    return null;
                }
                return this.LIZLLL;
            case 293107413:
                if (!str.equals("list_mutual")) {
                    return null;
                }
                return this.LJ;
            case 627224480:
                if (!str.equals("list_default")) {
                    return null;
                }
                return this.LIZIZ;
            case 1134436975:
                if (!str.equals("list_homepage")) {
                    return null;
                }
                return this.LIZJ;
            default:
                return null;
        }
    }
}
