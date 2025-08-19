package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eqN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108520eqN {

    @SerializedName("title_auto")
    public String LIZ;

    @SerializedName("title_manual")
    public String LIZIZ;

    @SerializedName("desc_auto")
    public String LIZJ;

    @SerializedName("desc_manual")
    public String LIZLLL;

    @SerializedName("primary")
    public C0M1W LJ;

    @SerializedName("sub")
    public C0M1W LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1108520eqN) {
            return CheckNpe.checkEqual(((C1108520eqN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StayPopupInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1108520eqN() {
        this("您很久没有来做任务赚金币了哦！您希望关闭活动入口吗？", "每日做任务赚金币可以提现哦！您希望关闭活动入口吗？", "关闭后将不再展示红包挂件，后续可通过站内信继续参与", "关闭后将不再展示红包挂件，后续可通过站内信继续参与", new C0M1W("我再想想"), new C0M1W("确认关闭"));
    }

    public C1108520eqN(String titleAuto, String titleManual, String descAuto, String descManual, C0M1W primaryButtonConf, C0M1W subButtonConf) {
        Intrinsics.checkNotNullParameter(titleAuto, "titleAuto");
        Intrinsics.checkNotNullParameter(titleManual, "titleManual");
        Intrinsics.checkNotNullParameter(descAuto, "descAuto");
        Intrinsics.checkNotNullParameter(descManual, "descManual");
        Intrinsics.checkNotNullParameter(primaryButtonConf, "primaryButtonConf");
        Intrinsics.checkNotNullParameter(subButtonConf, "subButtonConf");
        this.LIZ = titleAuto;
        this.LIZIZ = titleManual;
        this.LIZJ = descAuto;
        this.LIZLLL = descManual;
        this.LJ = primaryButtonConf;
        this.LJFF = subButtonConf;
    }
}
