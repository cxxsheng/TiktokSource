package X;

import com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hiv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453060Hiv {

    @SerializedName("support_widget_add_ability_type_list")
    public final List<Integer> LIZ;

    @SerializedName("default_widget_add_ability_type")
    public final int LIZIZ;

    @SerializedName("cancel_dialog_on_touch_out_side")
    public final boolean LIZJ;

    @SerializedName("disable_dialog_back_btn")
    public final boolean LIZLLL;

    @SerializedName("dialog_show_time_out")
    public final long LJ;

    @SerializedName("widget_add_callback_timeout")
    public final long LJFF;

    @SerializedName("loop_detect_widget_install_result_interval")
    public final long LJI;

    public final Object[] LJFF() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C453060Hiv) {
            return CheckNpe.checkEqual(((C453060Hiv) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WidgetAddConfig:%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LJI;
    }

    public final List<Integer> LJI() {
        return this.LIZ;
    }

    public final long LJII() {
        return this.LJFF;
    }

    public C453060Hiv() {
        this(CollectionsKt__CollectionsKt.emptyList(), WidgetAddAbilityType.UNKNOWN.getValue(), false, false, 5000L, 5000L, 500L);
    }

    public C453060Hiv(List<Integer> supportWidgetAddAbilityTypeList, int i, boolean z, boolean z2, long j, long j2, long j3) {
        Intrinsics.checkNotNullParameter(supportWidgetAddAbilityTypeList, "supportWidgetAddAbilityTypeList");
        this.LIZ = supportWidgetAddAbilityTypeList;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = j;
        this.LJFF = j2;
        this.LJI = j3;
    }
}
