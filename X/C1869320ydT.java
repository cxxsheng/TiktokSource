package X;

import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.basic.PreloadMode;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.locallife.tempo2.tree.ProtoTree;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ydT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869320ydT {
    public static final AtomicInteger LJIJ;
    public final TempoEngine LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final float LJ;
    public final C1868900ycn LJFF;
    public final C1869250ydM LJI;
    public final C1869240ydL LJII;
    public final LogMonitor LJIIIIZZ;
    public final int LJIIIZ;
    public final PreloadMode LJIIJ;
    public final String LJIIJJI;
    public final C961590b1O LJIIL;
    public TempoTemplateCard.RefreshFrom LJIILIIL;
    public final ThreadLocal<Boolean> LJIILJJIL;
    public ProtoTree LJIILL;
    public boolean LJIILLIIL;
    public C1868600ycJ LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1869320ydT)) {
            return false;
        }
        C1869320ydT c1869320ydT = (C1869320ydT) obj;
        return Intrinsics.areEqual(this.LIZ, c1869320ydT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1869320ydT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1869320ydT.LIZJ) && this.LIZLLL == c1869320ydT.LIZLLL && Float.compare(this.LJ, c1869320ydT.LJ) == 0 && Intrinsics.areEqual(this.LJFF, c1869320ydT.LJFF) && Intrinsics.areEqual(this.LJI, c1869320ydT.LJI) && Intrinsics.areEqual(this.LJII, c1869320ydT.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1869320ydT.LJIIIIZZ) && this.LJIIIZ == c1869320ydT.LJIIIZ && this.LJIIJ == c1869320ydT.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1869320ydT.LJIIJJI) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.LJIIL, c1869320ydT.LJIIL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJ)) * 31) + this.LJFF.hashCode()) * 31;
        C1869250ydM c1869250ydM = this.LJI;
        int iHashCode4 = (((((((((iHashCode3 + (c1869250ydM == null ? 0 : c1869250ydM.hashCode())) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ) * 31) + this.LJIIJ.hashCode()) * 31;
        String str3 = this.LJIIJJI;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31 * 31;
        C961590b1O c961590b1O = this.LJIIL;
        return iHashCode5 + (c961590b1O != null ? c961590b1O.hashCode() : 0);
    }

    public final String toString() {
        return "LoadConfig(engine=" + this.LIZ + ", cacheKey=" + this.LIZIZ + ", exposureUniqueId=" + this.LIZJ + ", isAsync=" + this.LIZLLL + ", fontScale=" + this.LJ + ", metricsEvent=" + this.LJFF + ", devToolHelper=" + this.LJI + ", loadLog=" + this.LJII + ", logMonitor=" + this.LJIIIIZZ + ", cardIndex=" + this.LJIIIZ + ", preloadMode=" + this.LJIIJ + ", loadTag=" + this.LJIIJJI + ", debugLoadConfig=null, preloadOptions=" + this.LJIIL + ')';
    }

    static {
        new C1869330ydU();
        LJIJ = new AtomicInteger(0);
    }

    public C1869320ydT(TempoEngine engine, String str, String str2, boolean z, float f, C1868900ycn metricsEvent, C1869250ydM c1869250ydM, C1869240ydL loadLog, LogMonitor logMonitor, int i, PreloadMode preloadMode, String str3, C961590b1O c961590b1O) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(metricsEvent, "metricsEvent");
        Intrinsics.checkNotNullParameter(loadLog, "loadLog");
        Intrinsics.checkNotNullParameter(logMonitor, "logMonitor");
        Intrinsics.checkNotNullParameter(preloadMode, "preloadMode");
        this.LIZ = engine;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z;
        this.LJ = f;
        this.LJFF = metricsEvent;
        this.LJI = c1869250ydM;
        this.LJII = loadLog;
        this.LJIIIIZZ = logMonitor;
        this.LJIIIZ = i;
        this.LJIIJ = preloadMode;
        this.LJIIJJI = str3;
        this.LJIIL = c961590b1O;
        this.LJIILIIL = TempoTemplateCard.RefreshFrom.LOAD;
        this.LJIILJJIL = new ThreadLocal<>();
    }
}
