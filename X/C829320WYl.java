package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829320WYl extends AbstractC829250WYe {

    @SerializedName("sub_title")
    public final C831720WdD LJ;

    @SerializedName("background")
    public final C829340WYn LJFF;

    @SerializedName("game_show_config")
    public final C829350WYo LJI;

    @SerializedName("game_list")
    public final ArrayList<C829330WYm> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C829320WYl)) {
            return false;
        }
        C829320WYl c829320WYl = (C829320WYl) obj;
        return Intrinsics.areEqual(this.LJ, c829320WYl.LJ) && Intrinsics.areEqual(this.LJFF, c829320WYl.LJFF) && Intrinsics.areEqual(this.LJI, c829320WYl.LJI) && Intrinsics.areEqual(this.LJII, c829320WYl.LJII);
    }

    public final int hashCode() {
        C831720WdD c831720WdD = this.LJ;
        int iHashCode = (c831720WdD == null ? 0 : c831720WdD.hashCode()) * 31;
        C829340WYn c829340WYn = this.LJFF;
        int iHashCode2 = (iHashCode + (c829340WYn == null ? 0 : c829340WYn.hashCode())) * 31;
        C829350WYo c829350WYo = this.LJI;
        int iHashCode3 = (iHashCode2 + (c829350WYo == null ? 0 : c829350WYo.hashCode())) * 31;
        ArrayList<C829330WYm> arrayList = this.LJII;
        return iHashCode3 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadGameCellData(subTitle=");
        sb.append(this.LJ);
        sb.append(", background=");
        sb.append(this.LJFF);
        sb.append(", gameShowConfig=");
        sb.append(this.LJI);
        sb.append(", gameList=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C829340WYn LJ() {
        return this.LJFF;
    }

    public final ArrayList<C829330WYm> LJFF() {
        return this.LJII;
    }

    public final C829350WYo LJI() {
        return this.LJI;
    }

    public final C831720WdD LJII() {
        return this.LJ;
    }

    public C829320WYl() {
        this(null, null, null, null);
    }

    public C829320WYl(C831720WdD c831720WdD, C829340WYn c829340WYn, C829350WYo c829350WYo, ArrayList<C829330WYm> arrayList) {
        super(null, true, null, null);
        this.LJ = c831720WdD;
        this.LJFF = c829340WYn;
        this.LJI = c829350WYo;
        this.LJII = arrayList;
    }
}
