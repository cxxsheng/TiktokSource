package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DAk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338950DAk {

    @SerializedName("entry_type")
    public final Integer LIZ;

    @SerializedName("icon")
    public final ECUrlModel LIZIZ;

    @SerializedName("text")
    public final String LIZJ;

    @SerializedName("ui_config")
    public C338980DAn LIZLLL;

    @SerializedName("entry_schema")
    public final String LJ;

    @SerializedName("bookmarked")
    public Boolean LJFF;

    @SerializedName("active_icon")
    public final ECUrlModel LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C338950DAk)) {
            return false;
        }
        C338950DAk c338950DAk = (C338950DAk) obj;
        return Intrinsics.areEqual(this.LIZ, c338950DAk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c338950DAk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c338950DAk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c338950DAk.LIZLLL) && Intrinsics.areEqual(this.LJ, c338950DAk.LJ) && Intrinsics.areEqual(this.LJFF, c338950DAk.LJFF) && Intrinsics.areEqual(this.LJI, c338950DAk.LJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        C338980DAn c338980DAn = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c338980DAn == null ? 0 : c338980DAn.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.LJI;
        return iHashCode6 + (eCUrlModel2 != null ? eCUrlModel2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Entry(entryType=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(", uiConfig=");
        sb.append(this.LIZLLL);
        sb.append(", entrySchema=");
        sb.append(this.LJ);
        sb.append(", bookmarked=");
        sb.append(this.LJFF);
        sb.append(", activeIcon=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel LIZ() {
        return this.LJI;
    }

    public final Boolean LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public final ECUrlModel LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final C338980DAn LJI() {
        return this.LIZLLL;
    }

    public C338950DAk() {
        this(null, null, null, null, null, null, null);
    }

    public final void LJII(Boolean bool) {
        this.LJFF = bool;
    }

    public C338950DAk(Integer num, ECUrlModel eCUrlModel, String str, C338980DAn c338980DAn, String str2, Boolean bool, ECUrlModel eCUrlModel2) {
        this.LIZ = num;
        this.LIZIZ = eCUrlModel;
        this.LIZJ = str;
        this.LIZLLL = c338980DAn;
        this.LJ = str2;
        this.LJFF = bool;
        this.LJI = eCUrlModel2;
    }
}
