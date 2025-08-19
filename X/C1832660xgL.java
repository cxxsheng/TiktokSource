package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xgL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832660xgL {

    @SerializedName("source")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("info")
    public final C1832670xgM LIZJ;

    @SerializedName("items")
    public final C1832640xgJ LIZLLL;

    @SerializedName("item_alignment")
    public final List<String> LJ;

    @SerializedName("agreement")
    public final C1832700xgP LJFF;

    @SerializedName("confirm")
    public final C0UTT LJI;

    @SerializedName("preload")
    public final C087S LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1832660xgL)) {
            return false;
        }
        C1832660xgL c1832660xgL = (C1832660xgL) obj;
        return Intrinsics.areEqual(this.LIZ, c1832660xgL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1832660xgL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1832660xgL.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1832660xgL.LIZLLL) && Intrinsics.areEqual(this.LJ, c1832660xgL.LJ) && Intrinsics.areEqual(this.LJFF, c1832660xgL.LJFF) && Intrinsics.areEqual(this.LJI, c1832660xgL.LJI) && Intrinsics.areEqual(this.LJII, c1832660xgL.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1832670xgM c1832670xgM = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1832670xgM == null ? 0 : c1832670xgM.hashCode())) * 31;
        C1832640xgJ c1832640xgJ = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1832640xgJ == null ? 0 : c1832640xgJ.hashCode())) * 31;
        List<String> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        C1832700xgP c1832700xgP = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1832700xgP == null ? 0 : c1832700xgP.hashCode())) * 31;
        C0UTT c0utt = this.LJI;
        int iHashCode7 = (iHashCode6 + (c0utt == null ? 0 : c0utt.hashCode())) * 31;
        C087S c087s = this.LJII;
        return iHashCode7 + (c087s != null ? c087s.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreatePublicGroupConfig(source=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", info=");
        sb.append(this.LIZJ);
        sb.append(", items=");
        sb.append(this.LIZLLL);
        sb.append(", alignment=");
        sb.append(this.LJ);
        sb.append(", agreement=");
        sb.append(this.LJFF);
        sb.append(", confirm=");
        sb.append(this.LJI);
        sb.append(", preload=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1832700xgP LIZ() {
        return this.LJFF;
    }

    public final List<String> LIZIZ() {
        return this.LJ;
    }

    public final C0UTT LIZJ() {
        return this.LJI;
    }

    public final C1832670xgM LIZLLL() {
        return this.LIZJ;
    }

    public final C1832640xgJ LJ() {
        return this.LIZLLL;
    }

    public final C087S LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public C1832660xgL() {
        this(null, null, null, null, null, null, null, null);
    }

    public C1832660xgL(String str, String str2, C1832670xgM c1832670xgM, C1832640xgJ c1832640xgJ, List<String> list, C1832700xgP c1832700xgP, C0UTT c0utt, C087S c087s) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c1832670xgM;
        this.LIZLLL = c1832640xgJ;
        this.LJ = list;
        this.LJFF = c1832700xgP;
        this.LJI = c0utt;
        this.LJII = c087s;
    }
}
