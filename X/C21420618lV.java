package X;

import Y.ACallableS4S1001000_44;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.ss.android.ugc.aweme.familiar.service.ISocialSceneService;
import com.ss.android.ugc.aweme.familiar.utils.MASocialSceneStatisticsComponent;
import com.ss.android.ugc.aweme.familiar.utils.SocialTimeStatisticsUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18lV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21420618lV implements ISocialSceneService, C0RID {
    public static final C21420618lV LIZ = new C21420618lV();

    @Override // X.C0RID
    public final void LIZIZ() {
        enterSocialScene("shoot", 0);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialSceneService
    public final BaseComponent<ViewModel> getSocialSceneComponent() {
        return new MASocialSceneStatisticsComponent();
    }

    @Override // X.C0RID
    public final void LIZ() {
        SocialTimeStatisticsUtil.LIZ.getClass();
        Task.callInBackground(new CallableC21420718lW("shoot", 0, true));
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialSceneService
    public final void enterSearchScene() {
        String str;
        SocialTimeStatisticsUtil socialTimeStatisticsUtil = SocialTimeStatisticsUtil.LIZ;
        socialTimeStatisticsUtil.getClass();
        if (Intrinsics.areEqual(SocialTimeStatisticsUtil.LIZLLL, "homepage_hot") && (str = SocialTimeStatisticsUtil.LIZLLL) != null) {
            SocialTimeStatisticsUtil.LIZLLL(socialTimeStatisticsUtil, str, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialSceneService
    public final void setDisableOnPanelVisibleChangeBySlide(boolean z) {
        SocialTimeStatisticsUtil.LIZ.getClass();
        SocialTimeStatisticsUtil.LJIIIIZZ = z;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialSceneService
    public final void exitCurrentSocialScene(int i) {
        SocialTimeStatisticsUtil socialTimeStatisticsUtil = SocialTimeStatisticsUtil.LIZ;
        socialTimeStatisticsUtil.getClass();
        String str = SocialTimeStatisticsUtil.LIZLLL;
        if (str != null) {
            SocialTimeStatisticsUtil.LIZLLL(socialTimeStatisticsUtil, str, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialSceneService
    public final void exitSocialScene(String enterFrom, int i) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SocialTimeStatisticsUtil.LIZLLL(SocialTimeStatisticsUtil.LIZ, enterFrom, i);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialSceneService
    public final void onAwemeSelected(String enterFrom, Aweme aweme) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SocialTimeStatisticsUtil.LIZ.getClass();
        SocialTimeStatisticsUtil.LJI(enterFrom, aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialSceneService
    public final void enterSocialScene(String enterFrom, int i) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SocialTimeStatisticsUtil.LIZ.getClass();
        Task.callInBackground(new ACallableS4S1001000_44(enterFrom, i, 0));
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialSceneService
    public final void onPanelStop(String enterFrom, Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SocialTimeStatisticsUtil socialTimeStatisticsUtil = SocialTimeStatisticsUtil.LIZ;
        socialTimeStatisticsUtil.getClass();
        if (Intrinsics.areEqual(SocialTimeStatisticsUtil.LIZLLL, enterFrom) && SocialTimeStatisticsUtil.LJ(aweme, enterFrom) && (str = SocialTimeStatisticsUtil.LIZLLL) != null) {
            SocialTimeStatisticsUtil.LIZLLL(socialTimeStatisticsUtil, str, 1);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialSceneService
    public final void onPanelVisibleChange(String enterFrom, Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SocialTimeStatisticsUtil socialTimeStatisticsUtil = SocialTimeStatisticsUtil.LIZ;
        socialTimeStatisticsUtil.getClass();
        if (!SocialTimeStatisticsUtil.LJIIIIZZ) {
            if (z) {
                SocialTimeStatisticsUtil.LJI(enterFrom, aweme);
            } else if (Intrinsics.areEqual(enterFrom, "homepage_hot")) {
                SocialTimeStatisticsUtil.LIZLLL(socialTimeStatisticsUtil, enterFrom, -1);
            } else {
                if (!Intrinsics.areEqual(enterFrom, "homepage_familiar")) {
                    return;
                }
                SocialTimeStatisticsUtil.LIZLLL(socialTimeStatisticsUtil, enterFrom, 1);
            }
        }
    }
}
