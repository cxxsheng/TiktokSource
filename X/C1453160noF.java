package X;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0noF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453160noF implements C0QJJ {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public StreamUrlExtra LJII;
    public String LJIIIIZZ;
    public LiveMode LJIIIZ;
    public Bundle LJIIJ;
    public Long LJIIJJI;
    public InterfaceC15942065x LJIIL;
    public long LJIILIIL;

    public C1453160noF() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1453160noF)) {
            return false;
        }
        C1453160noF c1453160noF = (C1453160noF) obj;
        return this.LIZ == c1453160noF.LIZ && this.LIZIZ == c1453160noF.LIZIZ && this.LIZJ == c1453160noF.LIZJ && this.LIZLLL == c1453160noF.LIZLLL && this.LJ == c1453160noF.LJ && this.LJFF == c1453160noF.LJFF && this.LJI == c1453160noF.LJI && Intrinsics.areEqual(this.LJII, c1453160noF.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1453160noF.LJIIIIZZ) && this.LJIIIZ == c1453160noF.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1453160noF.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1453160noF.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1453160noF.LJIIL) && this.LJIILIIL == c1453160noF.LJIILIIL;
    }

    public final int hashCode() {
        int iHashCode = (((((((((((((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31;
        Bundle bundle = this.LJIIJ;
        int iHashCode2 = (iHashCode + (bundle == null ? 0 : bundle.hashCode())) * 31;
        Long l = this.LJIIJJI;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        InterfaceC15942065x interfaceC15942065x = this.LJIIL;
        int iHashCode4 = (iHashCode3 + (interfaceC15942065x != null ? interfaceC15942065x.hashCode() : 0)) * 31;
        long j = this.LJIILIIL;
        return iHashCode4 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "BroadcastShellInitData(isAllInOne=" + this.LIZ + ", directEnterActivity=" + this.LIZIZ + ", isEnableStartLiveOptimization=" + this.LIZJ + ", isRestart=" + this.LIZLLL + ", isRebuild=" + this.LJ + ", isRoomReady=" + this.LJFF + ", isMultiProcess=" + this.LJI + ", streamUrlExtra=" + this.LJII + ", liveCoreSdkParamsForSinglePage=" + this.LJIIIIZZ + ", liveMode=" + this.LJIIIZ + ", rawBundle=" + this.LJIIJ + ", sessionCode=" + this.LJIIJJI + ", liveBroadcastCallback=" + this.LJIIL + ", createTimestamp=" + this.LJIILIIL + ')';
    }

    public final int LIZ() {
        if (this.LJ) {
            return 2;
        }
        if (this.LIZ && !this.LJFF) {
            return 1;
        }
        return 0;
    }

    public C1453160noF(int i) {
        StreamUrlExtra streamUrlExtra = new StreamUrlExtra();
        LiveMode liveMode = LiveMode.VIDEO;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        this.LIZ = false;
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = false;
        this.LJFF = false;
        this.LJI = false;
        this.LJII = streamUrlExtra;
        this.LJIIIIZZ = "";
        this.LJIIIZ = liveMode;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = jCurrentTimeMillis;
    }
}
