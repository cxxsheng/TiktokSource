package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0my8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420850my8 {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;

    public C1420850my8() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1420850my8)) {
            return false;
        }
        C1420850my8 c1420850my8 = (C1420850my8) obj;
        return Intrinsics.areEqual(this.LIZ, c1420850my8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1420850my8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1420850my8.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomMemberCountConfig(roomMemberMaxCountText=");
        sb.append(this.LIZ);
        sb.append(", roomMemberCountLimitEndTimeText=");
        sb.append(this.LIZIZ);
        sb.append(", roomMemberMaxCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1420850my8(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }
}
