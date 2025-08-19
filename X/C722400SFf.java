package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.gamora.editor.toolbar.LoadState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722400SFf<V> {
    public static final /* synthetic */ int LIZLLL = 0;
    public final LoadState LIZ;
    public final V LIZIZ;
    public final Throwable LIZJ;

    public C722400SFf() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C722400SFf)) {
            return false;
        }
        C722400SFf c722400SFf = (C722400SFf) obj;
        return this.LIZ == c722400SFf.LIZ && Intrinsics.areEqual(this.LIZIZ, c722400SFf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c722400SFf.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        V v = this.LIZIZ;
        int iHashCode2 = (iHashCode + (v == null ? 0 : v.hashCode())) * 31;
        Throwable th = this.LIZJ;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadEvent(state=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", exception=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C722400SFf(LoadState state, C411830Fyc c411830Fyc, Throwable th, int i) {
        Object obj = (i & 2) != 0 ? (V) null : c411830Fyc;
        th = (i & 4) != 0 ? null : th;
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        this.LIZIZ = (V) obj;
        this.LIZJ = th;
    }
}
