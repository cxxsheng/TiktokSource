package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.ab.SmartGeneralQuestionnaireServiceConfig;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.135k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199957135k {
    public SmartService LIZ;
    public SmartGeneralQuestionnaireServiceConfig LIZIZ;
    public boolean LIZJ;
    public final boolean LIZLLL;
    public C131T LJ;
    public boolean LJFF;
    public int LJI;
    public C199970135x LJII;
    public C199966135t LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public ArrayList<String> LJIILL;
    public String LJIILLIIL;
    public ConcurrentHashMap<String, Object> LJIIZILJ;
    public String LJIJ;
    public Aweme LJIJI;
    public ConcurrentHashMap<String, Object> LJIJJ;

    public C199957135k() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C199957135k)) {
            return false;
        }
        C199957135k c199957135k = (C199957135k) obj;
        return Intrinsics.areEqual(this.LIZ, c199957135k.LIZ) && Intrinsics.areEqual(this.LIZIZ, c199957135k.LIZIZ) && this.LIZJ == c199957135k.LIZJ && this.LIZLLL == c199957135k.LIZLLL && Intrinsics.areEqual(this.LJ, c199957135k.LJ) && this.LJFF == c199957135k.LJFF && this.LJI == c199957135k.LJI && Intrinsics.areEqual(this.LJII, c199957135k.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c199957135k.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c199957135k.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c199957135k.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c199957135k.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c199957135k.LJIIL) && this.LJIILIIL == c199957135k.LJIILIIL && this.LJIILJJIL == c199957135k.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c199957135k.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c199957135k.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c199957135k.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c199957135k.LJIJ) && Intrinsics.areEqual(this.LJIJI, c199957135k.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c199957135k.LJIJJ);
    }

    public final int hashCode() {
        SmartService smartService = this.LIZ;
        int iHashCode = (smartService == null ? 0 : smartService.hashCode()) * 31;
        SmartGeneralQuestionnaireServiceConfig smartGeneralQuestionnaireServiceConfig = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (smartGeneralQuestionnaireServiceConfig == null ? 0 : smartGeneralQuestionnaireServiceConfig.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        C131T c131t = this.LJ;
        int iHashCode3 = (((((iHashCode2 + (c131t == null ? 0 : c131t.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI) * 31;
        C199970135x c199970135x = this.LJII;
        int iHashCode4 = (iHashCode3 + (c199970135x == null ? 0 : c199970135x.hashCode())) * 31;
        C199966135t c199966135t = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (c199966135t == null ? 0 : c199966135t.hashCode())) * 31;
        String str = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIJ;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIJJI;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIL;
        int iHashCode9 = (((((iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJIILIIL) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31;
        ArrayList<String> arrayList = this.LJIILL;
        int iHashCode10 = (iHashCode9 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str5 = this.LJIILLIIL;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ConcurrentHashMap<String, Object> concurrentHashMap = this.LJIIZILJ;
        int iHashCode12 = (iHashCode11 + (concurrentHashMap == null ? 0 : concurrentHashMap.hashCode())) * 31;
        String str6 = this.LJIJ;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Aweme aweme = this.LJIJI;
        int iHashCode14 = (iHashCode13 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        ConcurrentHashMap<String, Object> concurrentHashMap2 = this.LJIJJ;
        return iHashCode14 + (concurrentHashMap2 != null ? concurrentHashMap2.hashCode() : 0);
    }

    public final String toString() {
        return "SceneController(smartService=" + this.LIZ + ", modelConfig=" + this.LIZIZ + ", useQuestionnaireInfo=" + this.LIZJ + ", portraitFilterFailed=" + this.LIZLLL + ", monitor=" + this.LJ + ", hasHappen=" + this.LJFF + ", checkQuestionnaireFailedTimes=" + this.LJI + ", cacheConfig=" + this.LJII + ", sceneKey=" + this.LJIIIIZZ + ", checkSessionId=" + this.LJIIIZ + ", lastInInnerAwemeId=" + this.LJIIJ + ", lastInInnerDataType=" + this.LJIIJJI + ", lastInInnerCardType=" + this.LJIIL + ", errorTimes=" + this.LJIILIIL + ", notNeedRun=" + this.LJIILJJIL + ", hashownTasks=" + this.LJIILL + ", lastTaskId=" + this.LJIILLIIL + ", cacheQuestionnaireInput=" + this.LJIIZILJ + ", lastAwemeId=" + this.LJIJ + ", lastAweme=" + this.LJIJI + ", cacheAwemeInput=" + this.LJIJJ + ')';
    }

    public C199957135k(Object obj) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = null;
        this.LJFF = false;
        this.LJI = 0;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = 0;
        this.LJIILJJIL = false;
        this.LJIILL = null;
        this.LJIILLIIL = null;
        this.LJIIZILJ = null;
        this.LJIJ = null;
        this.LJIJI = null;
        this.LJIJJ = null;
    }
}
