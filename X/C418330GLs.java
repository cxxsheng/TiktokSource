package X;

import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GLs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418330GLs {
    public final UnifyAIGCLoadingSceneDisplay LIZ;
    public final AIGCLoadingEnum LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final UnifyAIGCEditLoadingRetryState LJFF;
    public final AigcClickType LJI;
    public final AICreationTaskInfo LJII;
    public final Function0<Unit> LJIIIIZZ;
    public final C416920GGh LJIIIZ;
    public final Effect LJIIJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C418330GLs() {
        this((UnifyAIGCLoadingSceneDisplay) null, (AIGCLoadingEnum) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (UnifyAIGCEditLoadingRetryState) (0 == true ? 1 : 0), (AigcClickType) (0 == true ? 1 : 0), (AICreationTaskInfo) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), (C416920GGh) (0 == true ? 1 : 0), 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C418330GLs)) {
            return false;
        }
        C418330GLs c418330GLs = (C418330GLs) obj;
        return this.LIZ == c418330GLs.LIZ && this.LIZIZ == c418330GLs.LIZIZ && Intrinsics.areEqual(this.LIZJ, c418330GLs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c418330GLs.LIZLLL) && Intrinsics.areEqual(this.LJ, c418330GLs.LJ) && this.LJFF == c418330GLs.LJFF && this.LJI == c418330GLs.LJI && Intrinsics.areEqual(this.LJII, c418330GLs.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c418330GLs.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c418330GLs.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c418330GLs.LJIIJ);
    }

    public final int hashCode() {
        UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay = this.LIZ;
        int iHashCode = (unifyAIGCLoadingSceneDisplay == null ? 0 : unifyAIGCLoadingSceneDisplay.hashCode()) * 31;
        AIGCLoadingEnum aIGCLoadingEnum = this.LIZIZ;
        int iHashCode2 = (iHashCode + (aIGCLoadingEnum == null ? 0 : aIGCLoadingEnum.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState = this.LJFF;
        int iHashCode6 = (iHashCode5 + (unifyAIGCEditLoadingRetryState == null ? 0 : unifyAIGCEditLoadingRetryState.hashCode())) * 31;
        AigcClickType aigcClickType = this.LJI;
        int iHashCode7 = (iHashCode6 + (aigcClickType == null ? 0 : aigcClickType.hashCode())) * 31;
        AICreationTaskInfo aICreationTaskInfo = this.LJII;
        int iHashCode8 = (iHashCode7 + (aICreationTaskInfo == null ? 0 : aICreationTaskInfo.hashCode())) * 31;
        Function0<Unit> function0 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (function0 == null ? 0 : function0.hashCode())) * 31;
        C416920GGh c416920GGh = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (c416920GGh == null ? 0 : c416920GGh.hashCode())) * 31;
        Effect effect = this.LJIIJ;
        return iHashCode10 + (effect != null ? effect.hashCode() : 0);
    }

    public final String toString() {
        return "AIGCLoadingModelConfig(scene=" + this.LIZ + ", state=" + this.LIZIZ + ", loadingSubtitle=" + this.LIZJ + ", bgRes=" + this.LIZLLL + ", bottomMsg=" + this.LJ + ", retryBtnState=" + this.LJFF + ", clickType=" + this.LJI + ", taskInfo=" + this.LJII + ", exitCallback=" + this.LJIIIIZZ + ", retryData=" + this.LJIIIZ + ", changeEffect=" + this.LJIIJ + ')';
    }

    public static C418330GLs LIZ(C418330GLs c418330GLs, UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay, AIGCLoadingEnum aIGCLoadingEnum, String str, UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState, AigcClickType aigcClickType, AICreationTaskInfo aICreationTaskInfo, Function0 function0, C416920GGh c416920GGh, int i) {
        String str2;
        String str3;
        AigcClickType aigcClickType2 = aigcClickType;
        UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState2 = unifyAIGCEditLoadingRetryState;
        C416920GGh c416920GGh2 = c416920GGh;
        String str4 = str;
        Function0 function02 = function0;
        AIGCLoadingEnum aIGCLoadingEnum2 = aIGCLoadingEnum;
        AICreationTaskInfo aICreationTaskInfo2 = aICreationTaskInfo;
        UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay2 = unifyAIGCLoadingSceneDisplay;
        if ((i & 1) != 0) {
            unifyAIGCLoadingSceneDisplay2 = c418330GLs.LIZ;
        }
        if ((i & 2) != 0) {
            aIGCLoadingEnum2 = c418330GLs.LIZIZ;
        }
        if ((i & 4) != 0) {
            str4 = c418330GLs.LIZJ;
        }
        Effect effect = null;
        if ((i & 8) != 0) {
            str2 = c418330GLs.LIZLLL;
        } else {
            str2 = null;
        }
        if ((i & 16) != 0) {
            str3 = c418330GLs.LJ;
        } else {
            str3 = null;
        }
        if ((i & 32) != 0) {
            unifyAIGCEditLoadingRetryState2 = c418330GLs.LJFF;
        }
        if ((i & 64) != 0) {
            aigcClickType2 = c418330GLs.LJI;
        }
        if ((i & 128) != 0) {
            aICreationTaskInfo2 = c418330GLs.LJII;
        }
        if ((i & 256) != 0) {
            function02 = c418330GLs.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            c416920GGh2 = c418330GLs.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            effect = c418330GLs.LJIIJ;
        }
        c418330GLs.getClass();
        return new C418330GLs(unifyAIGCLoadingSceneDisplay2, aIGCLoadingEnum2, str4, str2, str3, unifyAIGCEditLoadingRetryState2, aigcClickType2, aICreationTaskInfo2, (Function0<Unit>) function02, c416920GGh2, effect);
    }

    public C418330GLs(UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay, AIGCLoadingEnum aIGCLoadingEnum, String str, String str2, String str3, UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState, AigcClickType aigcClickType, AICreationTaskInfo aICreationTaskInfo, Function0<Unit> function0, C416920GGh c416920GGh, Effect effect) {
        this.LIZ = unifyAIGCLoadingSceneDisplay;
        this.LIZIZ = aIGCLoadingEnum;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = unifyAIGCEditLoadingRetryState;
        this.LJI = aigcClickType;
        this.LJII = aICreationTaskInfo;
        this.LJIIIIZZ = function0;
        this.LJIIIZ = c416920GGh;
        this.LJIIJ = effect;
    }

    public /* synthetic */ C418330GLs(UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay, AIGCLoadingEnum aIGCLoadingEnum, String str, String str2, String str3, UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState, AigcClickType aigcClickType, AICreationTaskInfo aICreationTaskInfo, Function0 function0, C416920GGh c416920GGh, int i) {
        this((i & 1) != 0 ? UnifyAIGCLoadingSceneDisplay.PROP : unifyAIGCLoadingSceneDisplay, (i & 2) != 0 ? AIGCLoadingEnum.AIGC_DOWNLOAD_EFFECT : aIGCLoadingEnum, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : unifyAIGCEditLoadingRetryState, (i & 64) != 0 ? null : aigcClickType, (i & 128) != 0 ? null : aICreationTaskInfo, (Function0<Unit>) ((i & 256) != 0 ? null : function0), (i & 512) == 0 ? c416920GGh : null, (Effect) null);
    }
}
