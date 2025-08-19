package X;

import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfigBuilder;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZLp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C902420ZLp {
    public long LIZ;
    public Map<String, Long> LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public String LJ;
    public VideoEffectInitConfigBuilder LJFF;
    public String LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public List<Integer> LJIIIZ;
    public Boolean LJIIJ;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C902420ZLp() {
        long j = 0;
        this(j, null, j, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C902420ZLp)) {
            return false;
        }
        C902420ZLp c902420ZLp = (C902420ZLp) obj;
        return this.LIZ == c902420ZLp.LIZ && Intrinsics.areEqual(this.LIZIZ, c902420ZLp.LIZIZ) && this.LIZJ == c902420ZLp.LIZJ && Intrinsics.areEqual(this.LIZLLL, c902420ZLp.LIZLLL) && Intrinsics.areEqual(this.LJ, c902420ZLp.LJ) && Intrinsics.areEqual(this.LJFF, c902420ZLp.LJFF) && Intrinsics.areEqual(this.LJI, c902420ZLp.LJI) && this.LJII == c902420ZLp.LJII && this.LJIIIIZZ == c902420ZLp.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c902420ZLp.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c902420ZLp.LJIIJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        Map<String, Long> map = this.LIZIZ;
        int iHashCode = map == null ? 0 : map.hashCode();
        long j2 = this.LIZJ;
        int iHashCode2 = (((((((i + iHashCode) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        VideoEffectInitConfigBuilder videoEffectInitConfigBuilder = this.LJFF;
        int iHashCode3 = (iHashCode2 + (videoEffectInitConfigBuilder == null ? 0 : videoEffectInitConfigBuilder.hashCode())) * 31;
        String str = this.LJI;
        int iHashCode4 = (((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        List<Integer> list = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.LJIIJ;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "LiveVrEffectInfo(vrTransferType=" + this.LIZ + ", streamMapping=" + this.LIZIZ + ", materialId=" + this.LIZJ + ", materialUrl=" + this.LIZLLL + ", roomId=" + this.LJ + ", configBuilder=" + this.LJFF + ", effectContextId=" + this.LJI + ", curRealVrEffectEnable=" + this.LJII + ", lastVrEnableNotPkOrMultiLink=" + this.LJIIIIZZ + ", layerStatusList=" + this.LJIIIZ + ", roomIsInInteraction=" + this.LJIIJ + ')';
    }

    public final long LIZIZ() {
        Long l;
        Map<String, Long> map = this.LIZIZ;
        if (map != null && (l = map.get("default_2d_stream_id")) != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final long LIZJ() {
        Long l;
        Map<String, Long> map = this.LIZIZ;
        if (map != null && (l = map.get("transfer_sixdof_stream_id")) != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static C902420ZLp LIZ(C902420ZLp c902420ZLp) {
        long j = c902420ZLp.LIZ;
        Map<String, Long> map = c902420ZLp.LIZIZ;
        long j2 = c902420ZLp.LIZJ;
        String materialUrl = c902420ZLp.LIZLLL;
        String roomId = c902420ZLp.LJ;
        VideoEffectInitConfigBuilder videoEffectInitConfigBuilder = c902420ZLp.LJFF;
        String str = c902420ZLp.LJI;
        boolean z = c902420ZLp.LJII;
        boolean z2 = c902420ZLp.LJIIIIZZ;
        List<Integer> list = c902420ZLp.LJIIIZ;
        Boolean bool = c902420ZLp.LJIIJ;
        c902420ZLp.getClass();
        Intrinsics.checkNotNullParameter(materialUrl, "materialUrl");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        return new C902420ZLp(j, map, j2, materialUrl, roomId, videoEffectInitConfigBuilder, str, z, z2, list, bool);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C902420ZLp(long j, Map map, long j2, String str, String str2, int i) {
        boolean z;
        boolean z2;
        long j3 = j2;
        Map map2 = map;
        String str3 = str;
        long j4 = (i & 1) != 0 ? 0L : j;
        map2 = (i & 2) != 0 ? null : map2;
        j3 = (i & 4) != 0 ? 0L : j3;
        str3 = (i & 8) != 0 ? "" : str3;
        String str4 = (i & 16) == 0 ? str2 : "";
        if ((i & 128) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 256) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this(j4, map2, j3, str3, str4, null, null, z, z2, null, (i & 1024) != 0 ? Boolean.FALSE : null);
    }

    public C902420ZLp(long j, Map<String, Long> map, long j2, String materialUrl, String roomId, VideoEffectInitConfigBuilder videoEffectInitConfigBuilder, String str, boolean z, boolean z2, List<Integer> list, Boolean bool) {
        Intrinsics.checkNotNullParameter(materialUrl, "materialUrl");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = j;
        this.LIZIZ = map;
        this.LIZJ = j2;
        this.LIZLLL = materialUrl;
        this.LJ = roomId;
        this.LJFF = videoEffectInitConfigBuilder;
        this.LJI = str;
        this.LJII = z;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = list;
        this.LJIIJ = bool;
    }
}
