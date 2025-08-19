package X;

import com.bytedance.android.livesdk.chatroom.ui.RoomTimer;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06lO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1743106lO {
    public final String LIZ;
    public int LIZIZ;
    public RoomTimer.Listener LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1743106lO)) {
            return false;
        }
        C1743106lO c1743106lO = (C1743106lO) obj;
        return Intrinsics.areEqual(this.LIZ, c1743106lO.LIZ) && this.LIZIZ == c1743106lO.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1743106lO.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        RoomTimer.Listener listener = this.LIZJ;
        return iHashCode + (listener == null ? 0 : listener.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ListenerInfo(tag=");
        sb.append(this.LIZ);
        sb.append(", successInvokeTimes=");
        sb.append(this.LIZIZ);
        sb.append(", listener=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1743106lO(String tag, RoomTimer.Listener listener) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
        this.LIZIZ = 0;
        this.LIZJ = listener;
    }
}
