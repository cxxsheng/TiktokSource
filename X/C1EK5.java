package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.editor.track.maintrack.data.FrameType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EK5, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EK5 {
    public final int LIZ;
    public final FrameType LIZIZ;
    public final C1EKE LIZJ;
    public final Integer LIZLLL;
    public Integer LJ;
    public C1758390vkY LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1EK5)) {
            return false;
        }
        C1EK5 c1ek5 = (C1EK5) obj;
        return this.LIZ == c1ek5.LIZ && this.LIZIZ == c1ek5.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1ek5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1ek5.LIZLLL) && Intrinsics.areEqual(this.LJ, c1ek5.LJ) && Intrinsics.areEqual(this.LJFF, c1ek5.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Integer num = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrameItemData(position=");
        sb.append(this.LIZ);
        sb.append(", frameType=");
        sb.append(this.LIZIZ);
        sb.append(", parentSlot=");
        sb.append(this.LIZJ);
        sb.append(", width=");
        sb.append(this.LIZLLL);
        sb.append(", targetTimestamp=");
        sb.append(this.LJ);
        sb.append(", customData=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1EK5(int i, FrameType frameType, C1EKA parentSlot) {
        C1758390vkY c1758390vkY = new C1758390vkY(0);
        Intrinsics.checkNotNullParameter(frameType, "frameType");
        Intrinsics.checkNotNullParameter(parentSlot, "parentSlot");
        this.LIZ = i;
        this.LIZIZ = frameType;
        this.LIZJ = parentSlot;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = c1758390vkY;
    }
}
