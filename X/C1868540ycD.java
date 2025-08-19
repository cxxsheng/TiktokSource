package X;

import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ycD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868540ycD {
    public C1868190ybe LIZ;
    public Card.RefreshFrom LIZIZ;
    public final ThreadLocal<Boolean> LIZJ;
    public boolean LIZLLL;
    public C1868280ybn LJ;
    public final EvilEngine LJFF;
    public final String LJI;
    public final boolean LJII;
    public final float LJIIIIZZ;
    public final C1868880ycl LJIIIZ;
    public final C1868610ycK LJIIJ;
    public final C1868820ycf LJIIJJI;
    public final LogMonitor LJIIL;
    public C1868580ycH LJIILIIL;
    public final int LJIILJJIL;
    public final boolean LJIILL;
    public final boolean LJIILLIIL;
    public final boolean LJIIZILJ;
    public final String LJIJ;
    public final boolean LJIJI;
    public final boolean LJIJJ;
    public static final C1868560ycF LJIL = new C1868560ycF();
    public static final AtomicInteger LJIJJLI = new AtomicInteger(0);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1868540ycD)) {
            return false;
        }
        C1868540ycD c1868540ycD = (C1868540ycD) obj;
        return Intrinsics.areEqual(this.LJFF, c1868540ycD.LJFF) && Intrinsics.areEqual(this.LJI, c1868540ycD.LJI) && this.LJII == c1868540ycD.LJII && Float.compare(this.LJIIIIZZ, c1868540ycD.LJIIIIZZ) == 0 && Intrinsics.areEqual(this.LJIIIZ, c1868540ycD.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1868540ycD.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1868540ycD.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1868540ycD.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1868540ycD.LJIILIIL) && this.LJIILJJIL == c1868540ycD.LJIILJJIL && this.LJIILL == c1868540ycD.LJIILL && this.LJIILLIIL == c1868540ycD.LJIILLIIL && this.LJIIZILJ == c1868540ycD.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c1868540ycD.LJIJ) && this.LJIJI == c1868540ycD.LJIJI && this.LJIJJ == c1868540ycD.LJIJJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        EvilEngine evilEngine = this.LJFF;
        int iHashCode = (evilEngine != null ? evilEngine.hashCode() : 0) * 31;
        String str = this.LJI;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        boolean z = this.LJII;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iFloatToIntBits = (((iHashCode2 + i) * 31) + Float.floatToIntBits(this.LJIIIIZZ)) * 31;
        C1868880ycl c1868880ycl = this.LJIIIZ;
        int iHashCode3 = (iFloatToIntBits + (c1868880ycl != null ? c1868880ycl.hashCode() : 0)) * 31;
        C1868610ycK c1868610ycK = this.LJIIJ;
        int iHashCode4 = (iHashCode3 + (c1868610ycK != null ? c1868610ycK.hashCode() : 0)) * 31;
        C1868820ycf c1868820ycf = this.LJIIJJI;
        int iHashCode5 = (iHashCode4 + (c1868820ycf != null ? c1868820ycf.hashCode() : 0)) * 31;
        LogMonitor logMonitor = this.LJIIL;
        int iHashCode6 = (iHashCode5 + (logMonitor != null ? logMonitor.hashCode() : 0)) * 31;
        C1868580ycH c1868580ycH = this.LJIILIIL;
        int iHashCode7 = (((iHashCode6 + (c1868580ycH != null ? c1868580ycH.hashCode() : 0)) * 31) + this.LJIILJJIL) * 31;
        boolean z2 = this.LJIILL;
        int i2 = z2;
        if (z2 != 0) {
            i2 = 1;
        }
        int i3 = (iHashCode7 + i2) * 31;
        boolean z3 = this.LJIILLIIL;
        int i4 = z3;
        if (z3 != 0) {
            i4 = 1;
        }
        int i5 = (i3 + i4) * 31;
        boolean z4 = this.LJIIZILJ;
        int i6 = z4;
        if (z4 != 0) {
            i6 = 1;
        }
        int i7 = (i5 + i6) * 31;
        String str2 = this.LJIJ;
        int iHashCode8 = (i7 + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z5 = this.LJIJI;
        int i8 = z5;
        if (z5 != 0) {
            i8 = 1;
        }
        return ((iHashCode8 + i8) * 31) + (this.LJIJJ ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadConfig(engine=");
        sb.append(this.LJFF);
        sb.append(", cacheKey=");
        sb.append(this.LJI);
        sb.append(", isAsync=");
        sb.append(this.LJII);
        sb.append(", fontScale=");
        sb.append(this.LJIIIIZZ);
        sb.append(", metricsEvent=");
        sb.append(this.LJIIIZ);
        sb.append(", devToolHelper=");
        sb.append(this.LJIIJ);
        sb.append(", loadLog=");
        sb.append(this.LJIIJJI);
        sb.append(", logMonitor=");
        sb.append(this.LJIIL);
        sb.append(", tempoTagData=");
        sb.append(this.LJIILIIL);
        sb.append(", cardIndex=");
        sb.append(this.LJIILJJIL);
        sb.append(", isFullyPreload=");
        sb.append(this.LJIILL);
        sb.append(", lepusInOneThread=");
        sb.append(this.LJIILLIIL);
        sb.append(", enableHighPriorityToMain=");
        sb.append(this.LJIIZILJ);
        sb.append(", loadTag=");
        sb.append(this.LJIJ);
        sb.append(", enableMainThreadStrategy=");
        sb.append(this.LJIJI);
        sb.append(", enableNewThreadStrategy=");
        sb.append(this.LJIJJ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final C1868190ybe LIZ() {
        C1868190ybe c1868190ybe = this.LIZ;
        if (c1868190ybe == null) {
            Intrinsics.throwUninitializedPropertyAccessException("methodConfig");
        }
        return c1868190ybe;
    }

    public C1868540ycD(EvilEngine engine, String str, boolean z, float f, C1868880ycl metricsEvent, C1868610ycK c1868610ycK, C1868820ycf loadLog, LogMonitor logMonitor, C1868580ycH c1868580ycH, int i, boolean z2, boolean z3, boolean z4, String str2, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(metricsEvent, "metricsEvent");
        Intrinsics.checkNotNullParameter(loadLog, "loadLog");
        Intrinsics.checkNotNullParameter(logMonitor, "logMonitor");
        this.LJFF = engine;
        this.LJI = str;
        this.LJII = z;
        this.LJIIIIZZ = f;
        this.LJIIIZ = metricsEvent;
        this.LJIIJ = c1868610ycK;
        this.LJIIJJI = loadLog;
        this.LJIIL = logMonitor;
        this.LJIILIIL = c1868580ycH;
        this.LJIILJJIL = i;
        this.LJIILL = z2;
        this.LJIILLIIL = z3;
        this.LJIIZILJ = z4;
        this.LJIJ = str2;
        this.LJIJI = z5;
        this.LJIJJ = z6;
        this.LIZIZ = Card.RefreshFrom.LOAD;
        this.LIZJ = new ThreadLocal<>();
        this.LIZLLL = true;
    }
}
