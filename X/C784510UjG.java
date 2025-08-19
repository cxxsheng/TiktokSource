package X;

import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UjG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784510UjG {
    public final String LIZ;
    public final MsgWindowPosition LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgWindowIdentity(roomId=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C784510UjG() {
        this("", MsgWindowPosition.BOTTOM_RIGHT);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = 0;
        if (str != null && str.length() != 0) {
            int iOrdinal = this.LIZIZ.ordinal() * 31;
            String str2 = this.LIZ;
            if (str2 != null) {
                iHashCode = str2.hashCode();
            }
            return iOrdinal + iHashCode;
        }
        return this.LIZIZ.ordinal();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C784510UjG.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.room.api.messagewindow.container.MsgWindowIdentity");
        C784510UjG c784510UjG = (C784510UjG) obj;
        if (Intrinsics.areEqual(this.LIZ, c784510UjG.LIZ) && this.LIZIZ == c784510UjG.LIZIZ) {
            return true;
        }
        return false;
    }

    public C784510UjG(String str, MsgWindowPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.LIZ = str;
        this.LIZIZ = position;
    }
}
