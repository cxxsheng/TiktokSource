package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mate.obd.vm.MateObdListVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.117o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194917117o {
    public final MateObdListVM.NetworkState LIZ;
    public final String LIZIZ;
    public final Throwable LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C194917117o)) {
            return false;
        }
        C194917117o c194917117o = (C194917117o) obj;
        return this.LIZ == c194917117o.LIZ && Intrinsics.areEqual(this.LIZIZ, c194917117o.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c194917117o.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Throwable th = this.LIZJ;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestResult(state=");
        sb.append(this.LIZ);
        sb.append(", extraMsg=");
        sb.append(this.LIZIZ);
        sb.append(", exception=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C194917117o(MateObdListVM.NetworkState state, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        this.LIZIZ = str;
        this.LIZJ = th;
    }

    public /* synthetic */ C194917117o(MateObdListVM.NetworkState networkState, String str, int i) {
        this(networkState, (i & 2) != 0 ? null : str, (Throwable) null);
    }
}
