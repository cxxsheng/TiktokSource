package X;

import com.bytedance.android.xr.xrsdk_api.base.setting.XRLiveCoreConfigSettings;
import com.bytedance.android.xr.xrsdk_api.base.setting.XRPerformanceMonitorConfig;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0xNl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821140xNl {
    public static final C783740Ui1 LJIIIZ = new C783740Ui1();

    @SerializedName("live_interaction")
    public C0USO LJI;

    @SerializedName("voip_config")
    public C1820620xMv LIZ = new C1820620xMv(true, false, 60000, 70000, 0, new C965090b72(0, "对方版本不支持"), 100, true, false, 30000, ImSdkSlowDbOpCostLimitSettings.DEFAULT, true, false, true, null, CollectionsKt__CollectionsKt.arrayListOf("55456703574", "1997182693814364"));

    @SerializedName("live_core_config")
    public XRLiveCoreConfigSettings LIZIZ = new XRLiveCoreConfigSettings();

    @SerializedName("capture_config")
    public C1820630xMw LIZJ = new C1820630xMw(false, 2, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, 15, false, "{\"camera_open_retry_cnt\": 30}", false, 500, 540, 960, 15, 0, 10, true);

    @SerializedName("performance_monitor")
    public XRPerformanceMonitorConfig LIZLLL = new XRPerformanceMonitorConfig();

    @SerializedName("model_score_config")
    public C1821150xNm LJ = new C1821150xNm(false, 5.0f, new C1821210xNs(0.0f, 0.0f, 0.0f, 5.0f, 0.0f));

    @SerializedName("common_params")
    public C1820550xMo LJFF = new C1820550xMo();

    @SerializedName("business_params")
    public C1821220xNt LJII = new C1821220xNt();

    @SerializedName("sync_params")
    public C1816990xH4 LJIIIIZZ = new C1816990xH4();

    public final C1821220xNt LIZ() {
        return this.LJII;
    }

    public final C1820630xMw LIZIZ() {
        return this.LIZJ;
    }

    public final C1820550xMo LIZJ() {
        return this.LJFF;
    }

    public final C0USO LIZLLL() {
        return this.LJI;
    }

    public final C1821150xNm LJ() {
        return this.LJ;
    }

    public final C1816990xH4 LJFF() {
        return this.LJIIIIZZ;
    }

    public final C1820620xMv LJI() {
        return this.LIZ;
    }

    public final XRLiveCoreConfigSettings LJII() {
        return this.LIZIZ;
    }

    public final XRPerformanceMonitorConfig LJIIIIZZ() {
        return this.LIZLLL;
    }
}
