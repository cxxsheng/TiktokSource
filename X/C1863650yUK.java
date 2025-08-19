package X;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.IMEnterChatTrackPreviousSetting;
import com.ss.android.ugc.aweme.im.abtest.IMFeedChangeApi;
import com.ss.android.ugc.aweme.im.abtest.IMRemoveChatFromOutSideSetting;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelAddSearchExp;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelAddSearchSetting;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelRemoveChatExp;
import com.ss.android.ugc.aweme.im.abtest.IMShowChatInProfilePageExp;
import com.ss.android.ugc.aweme.im.abtest.ImOpenHalfDialogInXrtcActExp;
import com.ss.android.ugc.aweme.im.abtest.ImSearchColorRing;
import com.ss.android.ugc.aweme.im.abtest.ImSearchEnterChatMob;
import com.ss.android.ugc.aweme.im.abtest.ImToPigeonRollbackSetting;
import com.ss.android.ugc.aweme.im.group.api.exp.IMPrivateChatFromGroupMobOpt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMSendMessageResponseMobRefactor;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGreetCardInsertExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMoveExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImProfileEnterChatMobRequestIdFixSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.IMEffectAIGCToAsyncExp;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.IMMangoDowngradeSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.IMMangoNewYearGreetingExp;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMSharePanelEnableBigEmoji;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.im.service.service.IExternalUtilService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yUK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863650yUK extends C1865820yXp implements IExternalExperimentService {
    public static final C1863650yUK LIZJ = new C1863650yUK();

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LIZ() {
        return IMGreetCardInsertExp.LIZJ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJ() {
        return IMGreetCardInsertExp.LIZJ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJFF() {
        return ImSearchEnterChatMob.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJIILLIIL() {
        return C786402vT.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJIL() {
        return C0ISB.LIZIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJJ() {
        C1863660yUL c1863660yUL = ImSearchColorRing.LIZ;
        return ImSearchColorRing.LJ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJJII() {
        return IMMangoNewYearGreetingExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final String LJJIII() {
        C1ITA c1ita = C1ITA.LIZ;
        return C1ITA.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJJIJL() {
        return C01G3.LIZ(4);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJJJJI() {
        C1863660yUL c1863660yUL = ImSearchColorRing.LIZ;
        return ImSearchColorRing.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJJLIIIJJI() {
        return IMSharePanelAddSearchExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJJLIIIJL() {
        boolean z = C194500iC.LIZ;
        return C194500iC.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJJLIIIJLJLI() {
        return C013X.LIZIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJLILLLLZI() {
        return IMPrivateChatFromGroupMobOpt.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJLJL() {
        return ABTestSelectPanelUIRefactor.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJLL() {
        return C235400on.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJLLJ() {
        return ABIMSharePanelEnableBigEmoji.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJLZ() {
        return C1708780uSX.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJZL() {
        return ABIMSharePanelEnableBigEmoji.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LLF() {
        return ABIMSendMessageResponseMobRefactor.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final String LLFF() {
        C1ITA c1ita = C1ITA.LIZ;
        return C1ITA.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LLIIJI() {
        return C01G3.LIZ(4);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJJIJIL() {
        return ((Boolean) IMEnterChatTrackPreviousSetting.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJJJJL() {
        return ((Boolean) IMFeedChangeApi.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJJJJLI() {
        return ((Boolean) IMRemoveChatFromOutSideSetting.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final String LJJJJLL() {
        if (C235400on.LIZ()) {
            return "small";
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJJJZ() {
        return ((Boolean) ImOpenHalfDialogInXrtcActExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJLJJL() {
        return ((Boolean) ImProfileEnterChatMobRequestIdFixSettings.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJZ() {
        return Intrinsics.areEqual(IMSharePanelRemoveChatExp.LIZ.getValue(), ProfileManager.VERSION);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LL() {
        Lazy lazy = IMEffectAIGCToAsyncExp.LIZ;
        return ((Boolean) IMEffectAIGCToAsyncExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LLFFF() {
        return IMMangoDowngradeSettings.LIZ().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJIILJJIL() {
        if (((Number) ImToPigeonRollbackSetting.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJJJLZIJ() {
        if (((Number) IMSharePanelAddSearchExp.LIZ.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJJZZIII() {
        if (((Number) IMShowChatInProfilePageExp.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJLJLLL() {
        if (((Number) IMShowChatInProfilePageExp.LIZ.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LLIIZ() {
        if (((Number) IMSharePanelAddSearchExp.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LLI() {
        Lazy lazy = ImMoveExperiment.LIZ;
        int iIntValue = ((Number) ImMoveExperiment.LIZ.getValue()).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                IExternalUtilService utilService = IMProxy.get().getUtilService();
                Activity topActivity = ActivityStack.getTopActivity();
                Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                if (utilService.isInChatRoot(topActivity)) {
                    return false;
                }
            } else {
                if (iIntValue == 3) {
                    IExternalUtilService utilService2 = IMProxy.get().getUtilService();
                    Activity topActivity2 = ActivityStack.getTopActivity();
                    Intrinsics.checkNotNullExpressionValue(topActivity2, "getTopActivity(...)");
                    return utilService2.isInChatRoot(topActivity2);
                }
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService
    public final boolean LJLLI(int i) {
        C087M c087m = IMSharePanelAddSearchSetting.LIZ;
        Integer[] numArrLIZ = ((C087M) IMSharePanelAddSearchSetting.LIZIZ.getValue()).LIZ();
        if (numArrLIZ != null) {
            return ArraysKt___ArraysKt.contains(numArrLIZ, Integer.valueOf(i));
        }
        return false;
    }
}
