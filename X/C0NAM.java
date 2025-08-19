package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAM, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NAM extends C0NAP {
    public final int LJIILIIL;
    public final Long LJIILJJIL;
    public final boolean LJIILL;
    public final List<String> LJIILLIIL;
    public final C0NAP LJIIZILJ;
    public final Map<String, Integer> LJIJ;
    public final boolean LJIJI;
    public final long LJIJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NAM)) {
            return false;
        }
        C0NAM c0nam = (C0NAM) obj;
        return this.LJIILIIL == c0nam.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c0nam.LJIILJJIL) && this.LJIILL == c0nam.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, c0nam.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c0nam.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c0nam.LJIJ) && this.LJIJI == c0nam.LJIJI && this.LJIJJ == c0nam.LJIJJ;
    }

    public final int hashCode() {
        int i = this.LJIILIIL * 31;
        Long l = this.LJIILJJIL;
        int iHashCode = (((i + (l == null ? 0 : l.hashCode())) * 31) + (this.LJIILL ? 1231 : 1237)) * 31;
        List<String> list = this.LJIILLIIL;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LJIIZILJ.hashCode()) * 31;
        Map<String, Integer> map = this.LJIJ;
        int iHashCode3 = (((iHashCode2 + (map != null ? map.hashCode() : 0)) * 31) + (this.LJIJI ? 1231 : 1237)) * 31;
        long j = this.LJIJJ;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreRenderTemplateTaskContext(useIdle=");
        sb.append(this.LJIILIIL);
        sb.append(", loadImmediateDelayTime=");
        sb.append(this.LJIILJJIL);
        sb.append(", invalidBySchema=");
        sb.append(this.LJIILL);
        sb.append(", invalidByStr=");
        sb.append(this.LJIILLIIL);
        sb.append(", baseCtx=");
        sb.append(this.LJIIZILJ);
        sb.append(", threadStrategy=");
        sb.append(this.LJIJ);
        sb.append(", preloadInWorkThread=");
        sb.append(this.LJIJI);
        sb.append(", checkLynxEnvInterval=");
        sb.append(this.LJIJJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NAM(int i, Long l, boolean z, List<String> list, C0NAP baseCtx, Map<String, Integer> map, boolean z2, long j) {
        super(baseCtx.LIZ, baseCtx.LIZIZ, baseCtx.LIZJ, baseCtx.LIZLLL, baseCtx.LJ, baseCtx.LJFF, baseCtx.LJI, baseCtx.LJII, baseCtx.LJIIIIZZ, baseCtx.LJIIIZ, baseCtx.LJIIJ, baseCtx.LJIIJJI, baseCtx.LJIIL);
        Intrinsics.checkNotNullParameter(baseCtx, "baseCtx");
        this.LJIILIIL = i;
        this.LJIILJJIL = l;
        this.LJIILL = z;
        this.LJIILLIIL = list;
        this.LJIIZILJ = baseCtx;
        this.LJIJ = map;
        this.LJIJI = z2;
        this.LJIJJ = j;
    }
}
