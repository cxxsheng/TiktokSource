package X;

import com.bytedance.android.live.liveinteract.playmode.IncompatibleTag;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307490Bui {
    public final IncompatibleTag LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C307490Bui)) {
            return false;
        }
        C307490Bui c307490Bui = (C307490Bui) obj;
        return this.LIZ == c307490Bui.LIZ && this.LIZIZ == c307490Bui.LIZIZ && Intrinsics.areEqual(this.LIZJ, c307490Bui.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncompatibleSource(tag=");
        sb.append(this.LIZ);
        sb.append(", key=");
        sb.append(this.LIZIZ);
        sb.append(", toastString=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C307490Bui(IncompatibleTag incompatibleTag, int i) {
        this(incompatibleTag, i, "");
    }

    public C307490Bui(IncompatibleTag tag, int i, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
