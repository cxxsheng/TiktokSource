package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aTu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940830aTu {
    public final C947320aeN LIZ;
    public final Room LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C940830aTu)) {
            return false;
        }
        C940830aTu c940830aTu = (C940830aTu) obj;
        return Intrinsics.areEqual(this.LIZ, c940830aTu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c940830aTu.LIZIZ) && this.LIZJ == c940830aTu.LIZJ;
    }

    public final int hashCode() {
        C947320aeN c947320aeN = this.LIZ;
        return ((((c947320aeN == null ? 0 : c947320aeN.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UGDialogData(app=");
        sb.append(this.LIZ);
        sb.append(", room=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C940830aTu(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZ = null;
        this.LIZIZ = room;
        this.LIZJ = 2;
    }
}
