package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.GrouponRedDotStruct;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bb0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983670bb0 {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final GrouponRedDotStruct LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C983670bb0)) {
            return false;
        }
        C983670bb0 c983670bb0 = (C983670bb0) obj;
        return Intrinsics.areEqual(this.LIZ, c983670bb0.LIZ) && this.LIZIZ == c983670bb0.LIZIZ && this.LIZJ == c983670bb0.LIZJ && Intrinsics.areEqual(this.LIZLLL, c983670bb0.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        GrouponRedDotStruct grouponRedDotStruct = this.LIZLLL;
        return iHashCode + (grouponRedDotStruct == null ? 0 : grouponRedDotStruct.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponMultiTabMobModel(tabName=");
        sb.append(this.LIZ);
        sb.append(", tabId=");
        sb.append(this.LIZIZ);
        sb.append(", tabRank=");
        sb.append(this.LIZJ);
        sb.append(", redDot=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C983670bb0(String tabName, int i, int i2, GrouponRedDotStruct grouponRedDotStruct) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ = tabName;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = grouponRedDotStruct;
    }
}
