package X;

import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xoY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837750xoY {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1837750xoY() {
        this(null, 0 == true ? 1 : 0, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1837750xoY)) {
            return false;
        }
        C1837750xoY c1837750xoY = (C1837750xoY) obj;
        return Intrinsics.areEqual(this.LIZ, c1837750xoY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1837750xoY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1837750xoY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1837750xoY.LIZLLL) && Intrinsics.areEqual(this.LJ, c1837750xoY.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskParams(taskUniqueId=");
        sb.append(this.LIZ);
        sb.append(", taskType=");
        sb.append(this.LIZIZ);
        sb.append(", taskToken=");
        sb.append(this.LIZJ);
        sb.append(", taskToast=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1837750xoY(Integer num, String str, int i) {
        String str2;
        String str3 = str;
        Integer numValueOf = (i & 2) != 0 ? Integer.valueOf(IXrtcProxyService.TaskType.SUMMER.getValue()) : num;
        if ((i & 4) != 0) {
            str2 = "";
        } else {
            str2 = null;
        }
        this(null, numValueOf, str2, (i & 8) != 0 ? "" : str3, (i & 16) == 0 ? null : "");
    }

    public C1837750xoY(String str, Integer num, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
