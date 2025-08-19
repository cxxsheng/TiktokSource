package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DiamondPropsCacheData;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bW9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980660bW9 {
    public final NearbyBottomDialogStruct LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public String LIZLLL;
    public DiamondPropsCacheData LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C980660bW9)) {
            return false;
        }
        C980660bW9 c980660bW9 = (C980660bW9) obj;
        return Intrinsics.areEqual(this.LIZ, c980660bW9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c980660bW9.LIZIZ) && this.LIZJ == c980660bW9.LIZJ;
    }

    public final int hashCode() {
        NearbyBottomDialogStruct nearbyBottomDialogStruct = this.LIZ;
        int iHashCode = (nearbyBottomDialogStruct == null ? 0 : nearbyBottomDialogStruct.hashCode()) * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HalfScreenDialogParams(guideContext=");
        sb.append(this.LIZ);
        sb.append(", diamondData=");
        sb.append(this.LIZIZ);
        sb.append(", triggerSource=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C980660bW9(NearbyBottomDialogStruct nearbyBottomDialogStruct, String str, int i) {
        this.LIZ = nearbyBottomDialogStruct;
        this.LIZIZ = str;
        this.LIZJ = i;
    }
}
