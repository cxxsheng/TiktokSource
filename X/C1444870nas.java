package X;

import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.model.Challenge;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nas, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444870nas implements C0QJJ {
    public String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public Challenge LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public boolean LJIIJJI;
    public PreviewSourceParam LJIIL;
    public Map<String, String> LJIILIIL;
    public final HashMap<String, String> LJIILJJIL;

    public C1444870nas() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1444870nas)) {
            return false;
        }
        C1444870nas c1444870nas = (C1444870nas) obj;
        return Intrinsics.areEqual(this.LIZ, c1444870nas.LIZ) && this.LIZIZ == c1444870nas.LIZIZ && this.LIZJ == c1444870nas.LIZJ && this.LIZLLL == c1444870nas.LIZLLL && Intrinsics.areEqual(this.LJ, c1444870nas.LJ) && this.LJFF == c1444870nas.LJFF && this.LJI == c1444870nas.LJI && this.LJII == c1444870nas.LJII && this.LJIIIIZZ == c1444870nas.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1444870nas.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1444870nas.LJIIJ) && this.LJIIJJI == c1444870nas.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1444870nas.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1444870nas.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1444870nas.LJIILJJIL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZLLL;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        Challenge challenge = this.LJ;
        int iHashCode2 = (((((((((i3 + (challenge == null ? 0 : challenge.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        String str = this.LJIIIZ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIJ;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        PreviewSourceParam previewSourceParam = this.LJIIL;
        int iHashCode5 = (iHashCode4 + (previewSourceParam == null ? 0 : previewSourceParam.hashCode())) * 31;
        Map<String, String> map = this.LJIILIIL;
        return ((iHashCode5 + (map != null ? map.hashCode() : 0)) * 31) + this.LJIILJJIL.hashCode();
    }

    public final String toString() {
        return "StartLiveSceneInitData(mShootWay=" + this.LIZ + ", mDuration=" + this.LIZIZ + ", mBroadcastSessionCode=" + this.LIZJ + ", startRecordTime=" + this.LIZLLL + ", challenge=" + this.LJ + ", useBackIcon=" + this.LJFF + ", isStartLiveAllInOneMode=" + this.LJI + ", directEnterActivity=" + this.LJII + ", isQuickStartLive=" + this.LJIIIIZZ + ", sourceParams=" + this.LJIIIZ + ", fromSourceType=" + this.LJIIJ + ", onlyHasLiveType=" + this.LJIIJJI + ", sourceParamsV2=" + this.LJIIL + ", cameraShootModeInfo=" + this.LJIILIIL + ", broadcastParamsMap=" + this.LJIILJJIL + ')';
    }

    public final boolean LIZ() {
        return this.LJII;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public C1444870nas(Object obj) {
        HashMap<String, String> map = new HashMap<>();
        this.LIZ = "";
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = null;
        this.LJFF = false;
        this.LJI = false;
        this.LJII = false;
        this.LJIIIIZZ = false;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = false;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = map;
    }
}
