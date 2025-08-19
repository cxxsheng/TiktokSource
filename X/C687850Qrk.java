package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qrk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C687850Qrk {
    public final C690180QvV LIZ;
    public final Long LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C687850Qrk)) {
            return false;
        }
        C687850Qrk c687850Qrk = (C687850Qrk) obj;
        return Intrinsics.areEqual(this.LIZ, c687850Qrk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c687850Qrk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c687850Qrk.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Long l = this.LIZIZ;
        return ((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterRecordPageParams(firstFrameData=");
        sb.append(this.LIZ);
        sb.append(", allUiDrawDone=");
        sb.append(this.LIZIZ);
        sb.append(", enterExtra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C687850Qrk(C690180QvV firstFrameData, Long l) {
        Intrinsics.checkNotNullParameter(firstFrameData, "firstFrameData");
        this.LIZ = firstFrameData;
        this.LIZIZ = l;
        this.LIZJ = "enter_extra_from_default";
    }
}
