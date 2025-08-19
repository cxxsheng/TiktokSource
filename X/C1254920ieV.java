package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ieV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254920ieV {
    public static final C1254920ieV LJFF = new C1254920ieV(false, 0, 0, 0, null, 31, null);

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("bizEventCacheListCapacity")
    public final int LIZIZ;

    @SerializedName("beforeRouteTimeWindow")
    public final long LIZJ;

    @SerializedName("afterRouteTimeWindow")
    public final long LIZLLL;

    @SerializedName("eventMap")
    public final Map<String, C1254930ieW> LJ;

    public C1254920ieV() {
        this(false, 0, 0L, 0L, null, 31, null);
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final Map<String, C1254930ieW> LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public C1254920ieV(boolean z, int i, long j, long j2, Map<String, C1254930ieW> canRecordBizEventMap) {
        Intrinsics.checkNotNullParameter(canRecordBizEventMap, "canRecordBizEventMap");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = canRecordBizEventMap;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1254920ieV(boolean z, int i, long j, long j2, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        long j3 = j;
        Map mapHashMapOf = map;
        int i3 = i;
        boolean z2 = (i2 & 1) != 0 ? true : z;
        i3 = (i2 & 2) != 0 ? CameraPositionSearchWaitTime.DEFAULT : i3;
        j3 = (i2 & 4) != 0 ? 5000L : j3;
        long j4 = (i2 & 8) == 0 ? j2 : 5000L;
        if ((i2 & 16) != 0) {
            C1254930ieW c1254930ieW = C1254930ieW.LIZ;
            mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("applink_click", c1254930ieW), TuplesKt.to("open_url_app", c1254930ieW), TuplesKt.to("toutiao_mp_daoliu_click", c1254930ieW), TuplesKt.to("mp_cp_event_log", c1254930ieW), TuplesKt.to("xigua_related_video_click", c1254930ieW), TuplesKt.to("kuaduan_open_click", c1254930ieW), TuplesKt.to("click_h5_go_xigua", c1254930ieW), TuplesKt.to("click_h5_xigua_video", c1254930ieW), TuplesKt.to("click_h5_other", c1254930ieW), TuplesKt.to("click_novel_button", c1254930ieW), TuplesKt.to("bottom_bar_click", c1254930ieW), TuplesKt.to("anchor_entrance_click", c1254930ieW));
        }
        this(z2, i3, j3, j4, mapHashMapOf);
    }
}
