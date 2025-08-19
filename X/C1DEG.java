package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DEG, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DEG {

    @SerializedName("value")
    public final int LIZ;

    @SerializedName("brand_list")
    public final List<String> LIZIZ;

    @SerializedName("model_white_list")
    public final List<String> LIZJ;

    @SerializedName("model_black_list")
    public final List<String> LIZLLL;

    @SerializedName("delay_time")
    public final int LJ;

    @SerializedName("modify_icon_interval")
    public final int LJFF;

    @SerializedName("outer_activity_intent_filters")
    public final List<C2256581DDx> LJI;

    @SerializedName("start_activity_background_interval")
    public final long LJII;

    @SerializedName("clear_dialog_show_list_count")
    public final int LJIIIIZZ;

    @SerializedName("show_dialog_black_list")
    public final List<String> LJIIIZ;

    @SerializedName("support_scenes")
    public final List<String> LJIIJ;

    @SerializedName("support_channel")
    public final List<String> LJIIJJI;

    @SerializedName("app_back_ground_monitor_strategy")
    public final int LJIIL;

    public final Object[] LJIIIIZZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), this.LJI, Long.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), this.LJIIIZ, this.LJIIJ, this.LJIIJJI, Integer.valueOf(this.LJIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1DEG) {
            return CheckNpe.checkEqual(((C1DEG) obj).LJIIIIZZ(), LJIIIIZZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIIZZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PadIconModifyConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIIIZZ());
    }

    public final int LIZ() {
        return this.LJIIL;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LJIIIIZZ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final List<C2256581DDx> LJ() {
        return this.LJI;
    }

    public final List<String> LJFF() {
        return this.LIZLLL;
    }

    public final List<String> LJI() {
        return this.LIZJ;
    }

    public final int LJII() {
        return this.LJFF;
    }

    public final List<String> LJIIIZ() {
        return this.LJIIIZ;
    }

    public final long LJIIJ() {
        return this.LJII;
    }

    public final List<String> LJIIJJI() {
        return this.LJIIJJI;
    }

    public final List<String> LJIIL() {
        return this.LJIIJ;
    }

    public final int LJIILIIL() {
        return this.LIZ;
    }

    public C1DEG() {
        this(0, CollectionsKt__CollectionsKt.arrayListOf("huawei", "himatepad", "honor", "oppo", "xiaomi", "redmi"), new ArrayList(), new ArrayList(), 5, 86400, CollectionsKt__CollectionsKt.arrayListOf(new C2256581DDx("android.intent.action.VIEW", null, null, null, null), new C2256581DDx("android.intent.action.MAIN", null, null, null, null), new C2256581DDx(null, null, "com.minigame.merge.miniapphost.placeholder.MiniGameActivity", null, null)), ImSdkSlowDbOpCostLimitSettings.DEFAULT, 30, new ArrayList(), CollectionsKt__CollectionsKt.arrayListOf("homepage_home", "homepage_profile", "search_result"), new ArrayList(), 1);
    }

    public C1DEG(int i, List<String> brandList, List<String> modelWhiteList, List<String> modelBlackList, int i2, int i3, List<C2256581DDx> intentFilters, long j, int i4, List<String> showDialogBlackList, List<String> supportScenes, List<String> supportChannel, int i5) {
        Intrinsics.checkNotNullParameter(brandList, "brandList");
        Intrinsics.checkNotNullParameter(modelWhiteList, "modelWhiteList");
        Intrinsics.checkNotNullParameter(modelBlackList, "modelBlackList");
        Intrinsics.checkNotNullParameter(intentFilters, "intentFilters");
        Intrinsics.checkNotNullParameter(showDialogBlackList, "showDialogBlackList");
        Intrinsics.checkNotNullParameter(supportScenes, "supportScenes");
        Intrinsics.checkNotNullParameter(supportChannel, "supportChannel");
        this.LIZ = i;
        this.LIZIZ = brandList;
        this.LIZJ = modelWhiteList;
        this.LIZLLL = modelBlackList;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = intentFilters;
        this.LJII = j;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = showDialogBlackList;
        this.LJIIJ = supportScenes;
        this.LJIIJJI = supportChannel;
        this.LJIIL = i5;
    }
}
