package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eqM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108510eqM {

    @SerializedName("fold_after_videos_count")
    public int LIZ;

    @SerializedName("fold_after_days_count")
    public int LIZIZ;

    @SerializedName("exit_after_days_count")
    public int LIZJ;

    @SerializedName("close_fold_enable")
    public boolean LIZLLL;

    @SerializedName("mini_pendant_switchable")
    public boolean LJ;

    @SerializedName("popup_after_close_count")
    public int LJFF;

    @SerializedName("popup_after_videos_count")
    public int LJI;

    @SerializedName("fold_resource_split_frame")
    public List<Integer> LJII;

    @SerializedName("stay_popup_rate_auto")
    public int LJIIIIZZ;

    @SerializedName("stay_popup_rate_manual")
    public int LJIIIZ;

    @SerializedName("stay_popup_info")
    public C1108520eqN LJIIJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), this.LJII, Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), this.LJIIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1108510eqM) {
            return CheckNpe.checkEqual(((C1108510eqM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FoldAndExitConf:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1108510eqM() {
        this(3, 3, 7, true, true, 3, 3, CollectionsKt__CollectionsKt.arrayListOf(1, 33, 66), 30, 30, new C1108520eqN("您很久没有来做任务赚金币了哦！您希望关闭活动入口吗？", "每日做任务赚金币可以提现哦！您希望关闭活动入口吗？", "关闭后将不再展示红包挂件，后续可通过站内信继续参与", "关闭后将不再展示红包挂件，后续可通过站内信继续参与", new C0M1W("我再想想"), new C0M1W("确认关闭")));
    }

    public C1108510eqM(int i, int i2, int i3, boolean z, boolean z2, int i4, int i5, List<Integer> foldResourceSplitFrame, int i6, int i7, C1108520eqN stayPopupInfo) {
        Intrinsics.checkNotNullParameter(foldResourceSplitFrame, "foldResourceSplitFrame");
        Intrinsics.checkNotNullParameter(stayPopupInfo, "stayPopupInfo");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = i4;
        this.LJI = i5;
        this.LJII = foldResourceSplitFrame;
        this.LJIIIIZZ = i6;
        this.LJIIIZ = i7;
        this.LJIIJ = stayPopupInfo;
    }
}
