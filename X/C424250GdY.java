package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.inspire.IRecordInspireListRepo;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.ugc.aweme.creative.CreativeRecommendEffectMobModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GdY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424250GdY {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final long LJIIIIZZ;
    public final IRecordInspireListRepo LJIIIZ;
    public final C424110GdK LJIIJ;
    public final CreativeRecommendEffectMobModel LJIIJJI;
    public final Function0<InterfaceC424010GdA> LJIIL;
    public final Function0<C0GRI> LJIILIIL;
    public final Function0<InterfaceC424300Gdd> LJIILJJIL;
    public final Function0<InterfaceC420390GTq> LJIILL;
    public final Function0<Boolean> LJIILLIIL;

    public C424250GdY() {
        this(null, null, null, null, null, null, null, 0L, null, null, null, null, null, null, null, null, 131071);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C424250GdY)) {
            return false;
        }
        C424250GdY c424250GdY = (C424250GdY) obj;
        return Intrinsics.areEqual(this.LIZ, c424250GdY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c424250GdY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c424250GdY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c424250GdY.LIZLLL) && Intrinsics.areEqual(this.LJ, c424250GdY.LJ) && Intrinsics.areEqual(this.LJFF, c424250GdY.LJFF) && Intrinsics.areEqual(this.LJI, c424250GdY.LJI) && Intrinsics.areEqual(this.LJII, c424250GdY.LJII) && this.LJIIIIZZ == c424250GdY.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c424250GdY.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c424250GdY.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c424250GdY.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c424250GdY.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c424250GdY.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c424250GdY.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c424250GdY.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c424250GdY.LJIILLIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (((((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
        long j = this.LJIIIIZZ;
        int i = (iHashCode4 + ((int) (j ^ (j >>> 32)))) * 31;
        IRecordInspireListRepo iRecordInspireListRepo = this.LJIIIZ;
        int iHashCode5 = (((i + (iRecordInspireListRepo == null ? 0 : iRecordInspireListRepo.hashCode())) * 31) + this.LJIIJ.hashCode()) * 31;
        CreativeRecommendEffectMobModel creativeRecommendEffectMobModel = this.LJIIJJI;
        return ((((((((((iHashCode5 + (creativeRecommendEffectMobModel != null ? creativeRecommendEffectMobModel.hashCode() : 0)) * 31) + this.LJIIL.hashCode()) * 31) + this.LJIILIIL.hashCode()) * 31) + this.LJIILJJIL.hashCode()) * 31) + this.LJIILL.hashCode()) * 31) + this.LJIILLIIL.hashCode();
    }

    public final String toString() {
        return "InspireRVAdapterConfig(shootWay=" + this.LIZ + ", creationId=" + this.LIZIZ + ", enterFrom=" + this.LIZJ + ", shootEnterFrom=" + this.LIZLLL + ", fromGroupId=" + this.LJ + ", aiEnterFrom=" + this.LJFF + ", aiEntrance=" + this.LJI + ", aiCreatePage=" + this.LJII + ", loadStartTime=" + this.LJIIIIZZ + ", repo=" + this.LJIIIZ + ", viewConfig=" + this.LJIIJ + ", effectRecommendMobModel=" + this.LJIIJJI + ", aiCreationApiProvider=" + this.LJIIL + ", loraManageApiProvider=" + this.LJIILIIL + ", inspireApiComponentProvider=" + this.LJIILJJIL + ", inspireLogicComponentProvider=" + this.LJIILL + ", aigcUgcFusionAdaptColorScheme=" + this.LJIILLIIL + ')';
    }

    public C424250GdY(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, IRecordInspireListRepo iRecordInspireListRepo, C424110GdK c424110GdK, CreativeRecommendEffectMobModel creativeRecommendEffectMobModel, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, int i) {
        String aiEntrance;
        String aiEnterFrom = str6;
        String str8 = str5;
        String str9 = str4;
        String enterFrom = str3;
        String str10 = str2;
        C424110GdK viewConfig = c424110GdK;
        IRecordInspireListRepo iRecordInspireListRepo2 = iRecordInspireListRepo;
        long jUptimeMillis = j;
        String aiCreatePage = str7;
        AFLambdaS305S0000000_9 aigcUgcFusionAdaptColorScheme = function05;
        AFLambdaS305S0000000_9 inspireLogicComponentProvider = function04;
        AFLambdaS305S0000000_9 inspireApiComponentProvider = function03;
        AFLambdaS305S0000000_9 loraManageApiProvider = function02;
        AFLambdaS305S0000000_9 aiCreationApiProvider = function0;
        String str11 = (i & 1) != 0 ? null : str;
        str10 = (i & 2) != 0 ? null : str10;
        enterFrom = (i & 4) != 0 ? "" : enterFrom;
        str9 = (i & 8) != 0 ? null : str9;
        str8 = (i & 16) != 0 ? null : str8;
        aiEnterFrom = (i & 32) != 0 ? "aigc_create_page" : aiEnterFrom;
        if ((i & 64) != 0) {
            aiEntrance = "effect_card";
        } else {
            aiEntrance = null;
        }
        aiCreatePage = (i & 128) != 0 ? "inspiration" : aiCreatePage;
        jUptimeMillis = (i & 256) != 0 ? SystemClock.uptimeMillis() : jUptimeMillis;
        iRecordInspireListRepo2 = (i & 512) != 0 ? null : iRecordInspireListRepo2;
        viewConfig = (i & 1024) != 0 ? new C424110GdK(0) : viewConfig;
        CreativeRecommendEffectMobModel creativeRecommendEffectMobModel2 = (i & 2048) == 0 ? creativeRecommendEffectMobModel : null;
        aiCreationApiProvider = (i & 4096) != 0 ? AFLambdaS305S0000000_9.get$arr$(854) : aiCreationApiProvider;
        loraManageApiProvider = (i & 8192) != 0 ? AFLambdaS305S0000000_9.get$arr$(855) : loraManageApiProvider;
        inspireApiComponentProvider = (i & 16384) != 0 ? AFLambdaS305S0000000_9.get$arr$(856) : inspireApiComponentProvider;
        inspireLogicComponentProvider = (32768 & i) != 0 ? AFLambdaS305S0000000_9.get$arr$(857) : inspireLogicComponentProvider;
        aigcUgcFusionAdaptColorScheme = (i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0 ? AFLambdaS305S0000000_9.get$arr$(858) : aigcUgcFusionAdaptColorScheme;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aiEnterFrom, "aiEnterFrom");
        Intrinsics.checkNotNullParameter(aiEntrance, "aiEntrance");
        Intrinsics.checkNotNullParameter(aiCreatePage, "aiCreatePage");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        Intrinsics.checkNotNullParameter(aiCreationApiProvider, "aiCreationApiProvider");
        Intrinsics.checkNotNullParameter(loraManageApiProvider, "loraManageApiProvider");
        Intrinsics.checkNotNullParameter(inspireApiComponentProvider, "inspireApiComponentProvider");
        Intrinsics.checkNotNullParameter(inspireLogicComponentProvider, "inspireLogicComponentProvider");
        Intrinsics.checkNotNullParameter(aigcUgcFusionAdaptColorScheme, "aigcUgcFusionAdaptColorScheme");
        this.LIZ = str11;
        this.LIZIZ = str10;
        this.LIZJ = enterFrom;
        this.LIZLLL = str9;
        this.LJ = str8;
        this.LJFF = aiEnterFrom;
        this.LJI = aiEntrance;
        this.LJII = aiCreatePage;
        this.LJIIIIZZ = jUptimeMillis;
        this.LJIIIZ = iRecordInspireListRepo2;
        this.LJIIJ = viewConfig;
        this.LJIIJJI = creativeRecommendEffectMobModel2;
        this.LJIIL = aiCreationApiProvider;
        this.LJIILIIL = loraManageApiProvider;
        this.LJIILJJIL = inspireApiComponentProvider;
        this.LJIILL = inspireLogicComponentProvider;
        this.LJIILLIIL = aigcUgcFusionAdaptColorScheme;
    }
}
