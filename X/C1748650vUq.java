package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import java.util.Arrays;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748650vUq {

    @SerializedName("group_select_rule")
    public final int LIZ;

    @SerializedName("group_type")
    public final int[] LIZIZ;

    @SerializedName("owner_group_size_limit")
    public final C1748660vUr LIZJ;

    @SerializedName("member_group_size_limit")
    public final C1748660vUr LIZLLL;

    @SerializedName("group_incentive_size_min")
    public final int LJ;

    public C1748650vUq() {
        this(0, null, null, null, 0, 31, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1748650vUq)) {
            return false;
        }
        C1748650vUq c1748650vUq = (C1748650vUq) obj;
        return this.LIZ == c1748650vUq.LIZ && Intrinsics.areEqual(this.LIZIZ, c1748650vUq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1748650vUq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1748650vUq.LIZLLL) && this.LJ == c1748650vUq.LJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        int[] iArr = this.LIZIZ;
        int iHashCode = (i + (iArr == null ? 0 : Arrays.hashCode(iArr))) * 31;
        C1748660vUr c1748660vUr = this.LIZJ;
        int iHashCode2 = (iHashCode + (c1748660vUr == null ? 0 : c1748660vUr.hashCode())) * 31;
        C1748660vUr c1748660vUr2 = this.LIZLLL;
        return ((iHashCode2 + (c1748660vUr2 != null ? c1748660vUr2.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMIncentiveGroupConfig(groupSelectRule=");
        sb.append(this.LIZ);
        sb.append(", allowTypeList=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", ownerGroupSizeLimit=");
        sb.append(this.LIZJ);
        sb.append(", memberGroupSizeLimit=");
        sb.append(this.LIZLLL);
        sb.append(", groupIncentiveSizeLimit=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int[] LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final C1748660vUr LIZLLL() {
        return this.LIZLLL;
    }

    public final C1748660vUr LJ() {
        return this.LIZJ;
    }

    public C1748650vUq(int i, int[] iArr, C1748660vUr c1748660vUr, C1748660vUr c1748660vUr2, int i2) {
        this.LIZ = i;
        this.LIZIZ = iArr;
        this.LIZJ = c1748660vUr;
        this.LIZLLL = c1748660vUr2;
        this.LJ = i2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1748650vUq(int i, int[] iArr, C1748660vUr c1748660vUr, C1748660vUr c1748660vUr2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        C1748660vUr c1748660vUr3 = c1748660vUr2;
        C1748660vUr c1748660vUr4 = c1748660vUr;
        int[] intArray = iArr;
        int i4 = (i3 & 1) != 0 ? 0 : i;
        if ((i3 & 2) != 0) {
            CreateGroupParams.Companion.getClass();
            intArray = CollectionsKt___CollectionsKt.toIntArray(CreateGroupParams.socialGroupTypes);
        }
        this(i4, intArray, (i3 & 4) != 0 ? new C1748660vUr(3, 20) : c1748660vUr4, (i3 & 8) != 0 ? new C1748660vUr(3, 20) : c1748660vUr3, (i3 & 16) == 0 ? i2 : 3);
    }
}
