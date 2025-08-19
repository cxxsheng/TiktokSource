package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0NfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603740NfN {

    @SerializedName("right_items")
    public List<C603810NfU> LIZ;

    @SerializedName("item_config")
    public C603830NfW LIZIZ;

    @SerializedName("hidden")
    public Boolean LIZJ;

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final C603830NfW LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C603810NfU> LIZJ() {
        return this.LIZ;
    }

    public final void LIZLLL(Boolean bool) {
        this.LIZJ = bool;
    }

    public final void LJ(C603830NfW c603830NfW) {
        this.LIZIZ = c603830NfW;
    }

    public final void LJFF(List<C603810NfU> list) {
        this.LIZ = list;
    }
}
