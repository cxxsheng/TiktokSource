package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980970bWe {

    @SerializedName("enable_guidance_server")
    public final boolean LIZ;

    @SerializedName("active_days_condition")
    public final boolean LIZIZ;

    @SerializedName("guide_type")
    public final int LIZJ;

    @SerializedName("trigger_timing")
    public final int LIZLLL;

    @SerializedName("snackbar_guide_text")
    public final String LJ;

    @SerializedName("extra_info")
    public final String LJFF;

    @SerializedName("trigger_list")
    public final List<C279750Ar4> LJI;

    @SerializedName("frequency_data")
    public final C984140bbl LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C980970bWe)) {
            return false;
        }
        C980970bWe c980970bWe = (C980970bWe) obj;
        return this.LIZ == c980970bWe.LIZ && this.LIZIZ == c980970bWe.LIZIZ && this.LIZJ == c980970bWe.LIZJ && this.LIZLLL == c980970bWe.LIZLLL && Intrinsics.areEqual(this.LJ, c980970bWe.LJ) && Intrinsics.areEqual(this.LJFF, c980970bWe.LJFF) && Intrinsics.areEqual(this.LJI, c980970bWe.LJI) && Intrinsics.areEqual(this.LJII, c980970bWe.LJII);
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C279750Ar4> list = this.LJI;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        C984140bbl c984140bbl = this.LJII;
        return iHashCode3 + (c984140bbl != null ? c984140bbl.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopGuideTabGuideData(enableGuidanceServer=");
        sb.append(this.LIZ);
        sb.append(", activeDaysCondition=");
        sb.append(this.LIZIZ);
        sb.append(", guideType=");
        sb.append(this.LIZJ);
        sb.append(", triggerTiming=");
        sb.append(this.LIZLLL);
        sb.append(", guideText=");
        sb.append(this.LJ);
        sb.append(", extraInfo=");
        sb.append(this.LJFF);
        sb.append(", triggerList=");
        sb.append(this.LJI);
        sb.append(", frequencyData=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final C984140bbl LIZJ() {
        return this.LJII;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final List<C279750Ar4> LJ() {
        return this.LJI;
    }

    public C980970bWe() {
        this(false, false, 0, 0, null, null, null, null);
    }

    public C980970bWe(boolean z, boolean z2, int i, int i2, String str, String str2, List<C279750Ar4> list, C984140bbl c984140bbl) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = list;
        this.LJII = c984140bbl;
    }
}
