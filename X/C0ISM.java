package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ISM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ISM {

    @SerializedName("is_enable_force_show")
    public final boolean LIZ;

    @SerializedName("valid_mock_types")
    public final List<Integer> LIZIZ;

    @SerializedName("mock_guide_btn_type")
    public final int LIZJ;

    @SerializedName("group_force_show")
    public final boolean LIZLLL;

    @SerializedName("allow_observer")
    public final boolean LJ;

    @SerializedName("v2_mock_share_btn_recall_type")
    public final int LJFF;

    @SerializedName("v2_mock_server_publish_uid")
    public final long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ISM)) {
            return false;
        }
        C0ISM c0ism = (C0ISM) obj;
        return this.LIZ == c0ism.LIZ && Intrinsics.areEqual(this.LIZIZ, c0ism.LIZIZ) && this.LIZJ == c0ism.LIZJ && this.LIZLLL == c0ism.LIZLLL && this.LJ == c0ism.LJ && this.LJFF == c0ism.LJFF && this.LJI == c0ism.LJI;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<Integer> list = this.LIZIZ;
        int iHashCode = (((((((((i + (list == null ? 0 : list.hashCode())) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31;
        long j = this.LJI;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImDebugShareBtnSettingInfo(isEnable=");
        sb.append(this.LIZ);
        sb.append(", allowTypes=");
        sb.append(this.LIZIZ);
        sb.append(", guideBtnType=");
        sb.append(this.LIZJ);
        sb.append(", groupForceShow=");
        sb.append(this.LIZLLL);
        sb.append(", allowObserver=");
        sb.append(this.LJ);
        sb.append(", shareBtnRecallType=");
        sb.append(this.LJFF);
        sb.append(", serverPublishUid=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LJI;
    }

    public final int LJ() {
        return this.LJFF;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public C0ISM() {
        this(false, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{7, 8, 9, 12}), 0, false, true, -1, -1L);
    }

    public C0ISM(boolean z, List<Integer> list, int i, boolean z2, boolean z3, int i2, long j) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = i;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = i2;
        this.LJI = j;
    }
}
