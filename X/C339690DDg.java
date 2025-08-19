package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339690DDg {

    @SerializedName("btm")
    public final String LIZ;

    @SerializedName("icon")
    public final ECUrlModel LIZIZ;

    @SerializedName("desc")
    public final String LIZJ;

    @SerializedName("tag_name")
    public final String LIZLLL;

    @SerializedName("tag_code")
    public final String LJ;

    @SerializedName("log_extra")
    public final Map<String, String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C339690DDg)) {
            return false;
        }
        C339690DDg c339690DDg = (C339690DDg) obj;
        return Intrinsics.areEqual(this.LIZ, c339690DDg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c339690DDg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c339690DDg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c339690DDg.LIZLLL) && Intrinsics.areEqual(this.LJ, c339690DDg.LJ) && Intrinsics.areEqual(this.LJFF, c339690DDg.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, String> map = this.LJFF;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Feedback(btm=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", desc=");
        sb.append(this.LIZJ);
        sb.append(", tagName=");
        sb.append(this.LIZLLL);
        sb.append(", tagCode=");
        sb.append(this.LJ);
        sb.append(", logExtra=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final ECUrlModel LIZJ() {
        return this.LIZIZ;
    }

    public final Map<String, String> LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public C339690DDg() {
        this(null, null, null, null, null, null);
    }

    public C339690DDg(String str, ECUrlModel eCUrlModel, String str2, String str3, String str4, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = eCUrlModel;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = map;
    }
}
