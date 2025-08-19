package X;

import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bW2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980590bW2 {
    public final C994360bsF LIZ;
    public final NearbyBottomDialogStruct LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C980590bW2)) {
            return false;
        }
        C980590bW2 c980590bW2 = (C980590bW2) obj;
        return Intrinsics.areEqual(this.LIZ, c980590bW2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c980590bW2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c980590bW2.LIZJ) && this.LIZLLL == c980590bW2.LIZLLL;
    }

    public final int hashCode() {
        C994360bsF c994360bsF = this.LIZ;
        int iHashCode = (c994360bsF == null ? 0 : c994360bsF.hashCode()) * 31;
        NearbyBottomDialogStruct nearbyBottomDialogStruct = this.LIZIZ;
        int iHashCode2 = (iHashCode + (nearbyBottomDialogStruct == null ? 0 : nearbyBottomDialogStruct.hashCode())) * 31;
        String str = this.LIZJ;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderDialogData(renderCompletedParams=");
        sb.append(this.LIZ);
        sb.append(", guideContext=");
        sb.append(this.LIZIZ);
        sb.append(", diamondUpdateInfo=");
        sb.append(this.LIZJ);
        sb.append(", scene=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C980590bW2(C994360bsF c994360bsF, NearbyBottomDialogStruct nearbyBottomDialogStruct, String str, int i) {
        this.LIZ = c994360bsF;
        this.LIZIZ = nearbyBottomDialogStruct;
        this.LIZJ = str;
        this.LIZLLL = i;
    }
}
