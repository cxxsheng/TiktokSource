package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VKD, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VKD {
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final boolean LJ;
    public final List<String> LJFF;

    public C0VKD() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VKD)) {
            return false;
        }
        C0VKD c0vkd = (C0VKD) obj;
        return Intrinsics.areEqual(this.LIZ, c0vkd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vkd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vkd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0vkd.LIZLLL) && this.LJ == c0vkd.LJ && Intrinsics.areEqual(this.LJFF, c0vkd.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return ((((iHashCode3 + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubAccountDialogParam(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", dialogType=");
        sb.append(this.LIZLLL);
        sb.append(", showMultiTrustUsersPage=");
        sb.append(this.LJ);
        sb.append(", filterTrustedUidList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0VKD(int i) {
        this(null, null, null, null, false, CollectionsKt__CollectionsKt.emptyList());
    }

    public C0VKD(Integer num, String str, String str2, Integer num2, boolean z, List<String> filterTrustedUidList) {
        Intrinsics.checkNotNullParameter(filterTrustedUidList, "filterTrustedUidList");
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = num2;
        this.LJ = z;
        this.LJFF = filterTrustedUidList;
    }
}
