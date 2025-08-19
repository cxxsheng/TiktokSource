package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.screenshot_panel.config.ScreenshotPanelConfig;
import com.ss.android.ugc.aweme.feed.screenshot_panel.item.ScreenshotPanelItemFactory;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0haN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213920haN {

    @SerializedName("display_time")
    public long LIZ;

    @SerializedName("preview")
    public boolean LIZIZ;

    @SerializedName("items")
    public List<ScreenshotPanelConfig.ItemConfig> LIZJ;

    @SerializedName("similar_condition")
    public int LIZLLL;

    @SerializedName("c_service_url")
    public String LJ;

    @SerializedName("position")
    public C1213930haO LJFF;

    public C1213920haN() {
        this(0L, false, null, 0, null, null, 63, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1213920haN)) {
            return false;
        }
        C1213920haN c1213920haN = (C1213920haN) obj;
        return this.LIZ == c1213920haN.LIZ && this.LIZIZ == c1213920haN.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1213920haN.LIZJ) && this.LIZLLL == c1213920haN.LIZLLL && Intrinsics.areEqual(this.LJ, c1213920haN.LJ) && Intrinsics.areEqual(this.LJFF, c1213920haN.LJFF);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        List<ScreenshotPanelConfig.ItemConfig> list = this.LIZJ;
        int iHashCode = (((i + (list == null ? 0 : list.hashCode())) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(displayTime=");
        sb.append(this.LIZ);
        sb.append(", preview=");
        sb.append(this.LIZIZ);
        sb.append(", items=");
        sb.append(this.LIZJ);
        sb.append(", similarCondition=");
        sb.append(this.LIZLLL);
        sb.append(", customServiceUrl=");
        sb.append(this.LJ);
        sb.append(", position=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final List<ScreenshotPanelConfig.ItemConfig> LIZIZ() {
        return this.LIZJ;
    }

    public final C1213930haO LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public C1213920haN(long j, boolean z, List<ScreenshotPanelConfig.ItemConfig> list, int i, String str, C1213930haO position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.LIZ = j;
        this.LIZIZ = z;
        this.LIZJ = list;
        this.LIZLLL = i;
        this.LJ = str;
        this.LJFF = position;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1213920haN(long j, boolean z, List list, int i, String str, C1213930haO c1213930haO, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        j = (i2 & 1) != 0 ? 4000L : j;
        z = (i2 & 2) != 0 ? false : z;
        if ((i2 & 4) != 0) {
            Lazy lazy = ScreenshotPanelItemFactory.LIZ;
            list = (List) ScreenshotPanelItemFactory.LIZ.getValue();
        }
        this(j, z, list, (i2 & 8) != 0 ? 2 : i, (i2 & 16) != 0 ? "aweme://webview?hide_bar=1&hide_nav_bar=1&hide_back=1&hide_back_close=1&hide_back_button=1&bounce_disable=1&disable_bounce=1&disable_bounces=1&should_full_screen=1&url=https%3A%2F%2Flf3-csp.bytetos.com%2Fobj%2Fies-csp-resource%2Fies%2Fsummon_wap%2Fsummon_falcon%2Faweme%2Funite%2Fprod%2Findex.html%3Fapp_id%3D10001%26channel%3D1%26entrance%3DIM1128-487%26trans_status_bar%3D0" : str, (i2 & 32) != 0 ? new C1213930haO(0.3f, 0.17f) : c1213930haO);
    }
}
