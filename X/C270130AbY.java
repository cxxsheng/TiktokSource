package X;

import com.bytedance.android.livesdk.message.model.PermissionType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AbY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270130AbY {
    public int LIZ;
    public int LIZIZ;
    public C2562509uG LIZJ;
    public C2562509uG LIZLLL;

    public C270130AbY() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C270130AbY)) {
            return false;
        }
        C270130AbY c270130AbY = (C270130AbY) obj;
        return this.LIZ == c270130AbY.LIZ && this.LIZIZ == c270130AbY.LIZIZ && Intrinsics.areEqual(this.LIZJ, c270130AbY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c270130AbY.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        C2562509uG c2562509uG = this.LIZJ;
        int iHashCode = (i + (c2562509uG == null ? 0 : c2562509uG.hashCode())) * 31;
        C2562509uG c2562509uG2 = this.LIZLLL;
        return iHashCode + (c2562509uG2 != null ? c2562509uG2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvChorusPermissionData(orderPermissionType=");
        sb.append(this.LIZ);
        sb.append(", joinPermissionType=");
        sb.append(this.LIZIZ);
        sb.append(", orderSongGift=");
        sb.append(this.LIZJ);
        sb.append(", joinChorusGift=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C270130AbY(int i) {
        PermissionType permissionType = PermissionType.All;
        int value = permissionType.getValue();
        int value2 = permissionType.getValue();
        this.LIZ = value;
        this.LIZIZ = value2;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
