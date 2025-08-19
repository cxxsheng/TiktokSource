package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P6W, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P6W {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0P6W)) {
            return false;
        }
        C0P6W c0p6w = (C0P6W) obj;
        return Intrinsics.areEqual(this.LIZ, c0p6w.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0p6w.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IForwardRoomInfoParam(roomId=");
        sb.append(this.LIZ);
        sb.append(", rtcExtInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0P6W(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
