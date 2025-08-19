package X;

import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushapi.PushGuideResponse;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15HX, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15HX extends IMPushBannerManager {
    public static C20536515Hk LIZIZ;
    public static int LIZJ;
    public static Runnable LIZLLL;
    public static boolean LJ;

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    public final String LIZLLL() {
        return "message_detail_banner";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    public final C20536515Hk LIZ() {
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    public final int LIZIZ() {
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    public final void LJII() {
        Runnable runnable = LIZLLL;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    public final Observable<PushGuideResponse> LJFF() {
        PushGuideManager.LIZ.getClass();
        return PushGuideManager.LJIIJJI("message_detail_banner");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    public final void LJIIIZ(Runnable runnable) {
        LIZLLL = runnable;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    public final void LJIIJJI(int i) {
        LIZJ = i;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    public final void LJIIIIZZ(Map<String, String> map) {
        if (!LJ) {
            PushGuideManager pushGuideManager = PushGuideManager.LIZ;
            C20536515Hk c20536515Hk = LIZIZ;
            pushGuideManager.getClass();
            PushGuideManager.LJIJ("message_detail_banner", c20536515Hk, map);
            LJ = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    public final boolean LJIIJ(PushGuideMessage data) {
        String selectionTitle;
        List<PushGuideSelection> selections;
        PushGuideSelection pushGuideSelection;
        Intrinsics.checkNotNullParameter(data, "data");
        if (LIZIZ != null || !LIZJ() || (selectionTitle = data.getSelectionTitle()) == null || (selections = data.getSelections()) == null || (pushGuideSelection = selections.get(0)) == null) {
            return false;
        }
        LIZIZ = new C20536515Hk(selectionTitle, pushGuideSelection, data.getGroupId(), data.getExtraStr());
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    public final void LJI(C15HU banner, boolean z, C15HW c15hw, C15HV c15hv) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        if (LJ) {
            return;
        }
        super.LJI(banner, z, c15hw, c15hv);
    }
}
