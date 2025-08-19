package X;

import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13YM, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13YM extends C20065113Wc {
    public final String LIZIZ;
    public final Surface LIZJ;
    public final Surface LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13YM)) {
            return false;
        }
        C13YM c13ym = (C13YM) obj;
        return Intrinsics.areEqual(this.LIZIZ, c13ym.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c13ym.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c13ym.LIZLLL) && this.LJ == c13ym.LJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZIZ.hashCode() * 31;
        Surface surface = this.LIZJ;
        int iHashCode2 = (iHashCode + (surface == null ? 0 : surface.hashCode())) * 31;
        Surface surface2 = this.LIZLLL;
        return ((iHashCode2 + (surface2 != null ? surface2.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    @Override // X.C20065113Wc
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReceiveSurfaceEvent(sourceID=");
        sb.append(this.LIZIZ);
        sb.append(", from=");
        sb.append(this.LIZJ);
        sb.append(", to=");
        sb.append(this.LIZLLL);
        sb.append(", directly=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C20065113Wc
    public final String LIZ() {
        return this.LIZIZ;
    }

    public C13YM(String str, Surface surface, Surface surface2, boolean z) {
        super(str);
        this.LIZIZ = str;
        this.LIZJ = surface;
        this.LIZLLL = surface2;
        this.LJ = z;
    }
}
