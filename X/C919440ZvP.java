package X;

import com.bytedance.android.live.livepullstream.api.apm.EnterRoomErrorResult;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919440ZvP {
    public final int LIZ;
    public final EnterRoomErrorResult LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C919440ZvP)) {
            return false;
        }
        C919440ZvP c919440ZvP = (C919440ZvP) obj;
        return this.LIZ == c919440ZvP.LIZ && Intrinsics.areEqual(this.LIZIZ, c919440ZvP.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        EnterRoomErrorResult enterRoomErrorResult = this.LIZIZ;
        return i + (enterRoomErrorResult == null ? 0 : enterRoomErrorResult.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterRoomApiState(roomEnterApiStatus=");
        sb.append(this.LIZ);
        sb.append(", error=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C919440ZvP(int i, EnterRoomErrorResult enterRoomErrorResult) {
        this.LIZ = i;
        this.LIZIZ = enterRoomErrorResult;
    }
}
