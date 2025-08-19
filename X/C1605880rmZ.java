package X;

import Y.AObjectS125S0000000_32;
import com.bytedance.android.live.profit.player.PlayPriority;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rmZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605880rmZ {
    public final PlayPriority LIZ;
    public final List<C1GEZ> LIZIZ;
    public final Function1<List<String>, Unit> LIZJ;
    public final InterfaceC1605910rmc LIZLLL;

    public C1605880rmZ() {
        this(null, null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1605880rmZ)) {
            return false;
        }
        C1605880rmZ c1605880rmZ = (C1605880rmZ) obj;
        return this.LIZ == c1605880rmZ.LIZ && Intrinsics.areEqual(this.LIZIZ, c1605880rmZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1605880rmZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1605880rmZ.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<C1GEZ> list = this.LIZIZ;
        return ((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Mp4PlayConfig(priority=");
        sb.append(this.LIZ);
        sb.append(", maskSrc=");
        sb.append(this.LIZIZ);
        sb.append(", onElementClick=");
        sb.append(this.LIZJ);
        sb.append(", callback=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1605880rmZ(List list, Function1 onElementClick, InterfaceC1605910rmc callback, int i) {
        PlayPriority priority;
        if ((i & 1) != 0) {
            priority = PlayPriority.Normal;
        } else {
            priority = null;
        }
        list = (i & 2) != 0 ? null : list;
        onElementClick = (i & 4) != 0 ? new AObjectS125S0000000_32(0) : onElementClick;
        callback = (i & 8) != 0 ? new InterfaceC1605910rmc() { // from class: X.0rme
            @Override // X.InterfaceC1605910rmc
            public final void LIZ(Throwable th) {
            }

            @Override // X.InterfaceC1605910rmc
            public final void onLoad() {
            }

            @Override // X.InterfaceC1605910rmc
            public final void onStart() {
            }

            @Override // X.InterfaceC1605910rmc
            public final void onStop() {
            }

            @Override // X.InterfaceC1605910rmc
            public final AbstractC1605940rmf LIZIZ(int i2, int i3) {
                return C1605950rmg.LIZ;
            }
        } : callback;
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(onElementClick, "onElementClick");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = priority;
        this.LIZIZ = list;
        this.LIZJ = onElementClick;
        this.LIZLLL = callback;
    }
}
