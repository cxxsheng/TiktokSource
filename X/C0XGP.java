package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0XGP, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XGP {

    @SerializedName("recommend_report_list")
    public List<C0XGT> LIZ;

    @SerializedName("high_value_report_list")
    public List<C0XGR> LIZIZ;

    @SerializedName("link_title_report")
    public C0XGU LIZJ;

    @SerializedName("biz_extra")
    public String LIZLLL;

    public final void LIZLLL() {
        this.LIZLLL = null;
    }

    public final List<C0XGR> LIZ() {
        return this.LIZIZ;
    }

    public final C0XGU LIZIZ() {
        return this.LIZJ;
    }

    public final List<C0XGT> LIZJ() {
        return this.LIZ;
    }

    public final void LJ(List<C0XGR> list) {
        this.LIZIZ = list;
    }

    public final void LJFF(C0XGU c0xgu) {
        this.LIZJ = c0xgu;
    }

    public final void LJI(List<C0XGT> list) {
        this.LIZ = list;
    }
}
