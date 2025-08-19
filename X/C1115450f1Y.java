package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f1Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115450f1Y {

    @SerializedName("material_tag")
    public final String LIZ;

    @SerializedName("continue_strategy")
    public final C1115500f1d LIZIZ;

    @SerializedName("popups_info")
    public final C810860Vkf LIZJ;

    @SerializedName("lynx_popup")
    public final C967710bBG LIZLLL;

    @SerializedName("log_extra")
    public final Map<String, String> LJ;

    @SerializedName("status_code")
    public final Integer LJFF;

    @SerializedName("timeout_limit")
    public final Long LJI;
    public final long LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1115450f1Y)) {
            return false;
        }
        C1115450f1Y c1115450f1Y = (C1115450f1Y) obj;
        return Intrinsics.areEqual(this.LIZ, c1115450f1Y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1115450f1Y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1115450f1Y.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1115450f1Y.LIZLLL) && Intrinsics.areEqual(this.LJ, c1115450f1Y.LJ) && Intrinsics.areEqual(this.LJFF, c1115450f1Y.LJFF) && Intrinsics.areEqual(this.LJI, c1115450f1Y.LJI) && this.LJII == c1115450f1Y.LJII;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1115500f1d c1115500f1d = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1115500f1d == null ? 0 : c1115500f1d.hashCode())) * 31;
        C810860Vkf c810860Vkf = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c810860Vkf == null ? 0 : c810860Vkf.hashCode())) * 31;
        C967710bBG c967710bBG = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c967710bBG == null ? 0 : c967710bBG.hashCode())) * 31;
        Map<String, String> map = this.LJ;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LJI;
        int iHashCode7 = (iHashCode6 + (l != null ? l.hashCode() : 0)) * 31;
        long j = this.LJII;
        return iHashCode7 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialSchemaContinueResponse(material_tag=");
        sb.append(this.LIZ);
        sb.append(", continue_strategy=");
        sb.append(this.LIZIZ);
        sb.append(", popups_info=");
        sb.append(this.LIZJ);
        sb.append(", lynx_popup=");
        sb.append(this.LIZLLL);
        sb.append(", log_extra=");
        sb.append(this.LJ);
        sb.append(", status_code=");
        sb.append(this.LJFF);
        sb.append(", timeout_limit=");
        sb.append(this.LJI);
        sb.append(", initTime=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1115500f1d LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LJ;
    }

    public final C967710bBG LIZJ() {
        return this.LIZLLL;
    }

    public final C810860Vkf LIZLLL() {
        return this.LIZJ;
    }

    public final Integer LJ() {
        return this.LJFF;
    }

    public final Long LJFF() {
        return this.LJI;
    }

    public C1115450f1Y() {
        this(null, null, null, null, null, null, Long.valueOf(PageSessionHandleDelay.DEFAULT), SystemClock.uptimeMillis());
    }

    public C1115450f1Y(String str, C1115500f1d c1115500f1d, C810860Vkf c810860Vkf, C967710bBG c967710bBG, Map<String, String> map, Integer num, Long l, long j) {
        this.LIZ = str;
        this.LIZIZ = c1115500f1d;
        this.LIZJ = c810860Vkf;
        this.LIZLLL = c967710bBG;
        this.LJ = map;
        this.LJFF = num;
        this.LJI = l;
        this.LJII = j;
    }
}
