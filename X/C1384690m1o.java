package X;

import android.app.Activity;
import android.os.SystemClock;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.face2face.experiment.SharePanelF2fEntranceExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m1o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384690m1o extends AbstractC1089880eMJ {
    public final Integer LJII = Integer.valueOf(R.drawable.im_share_function_blue_bg);
    public final Integer LJIIIIZZ = Integer.valueOf(R.color.__res_0x7f0610d7);
    public long LJIIIZ;

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return null;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LIZLLL() {
        return this.LJII;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.im_share_function_f2f);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.F2F.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String strLJIJJ = C0W6H.LIZIZ().LJIJJ();
        if (strLJIJJ != null && strLJIJJ.length() > 0) {
            return strLJIJJ;
        }
        return "面对面";
    }

    @Override // X.AbstractC1089880eMJ
    public final void LJIILIIL() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "share_panel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("f2f_video_share_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.F2FShareFunction", "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.F2FShareFunction", "onFunctionShow", "()V", "0");
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        if (!((Boolean) SharePanelF2fEntranceExp.LIZ.getValue()).booleanValue()) {
            return false;
        }
        Aweme aweme = this.LIZ.LIZ();
        if (C19452010wl.LIZIZ.LJFF().LJI(aweme)) {
            return true;
        }
        RelationService relationService = RelationService.INSTANCE;
        relationService.f2fService().f2fService();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!C1389490m9Y.LIZ(aweme)) {
            return false;
        }
        relationService.f2fService().f2fService();
        if (C14A2.LIZ()) {
            return false;
        }
        relationService.f2fService().f2fService();
        if (C14A2.LIZIZ(AppMonitor.INSTANCE.getCurrentActivity())) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        if (this.LJIIIZ != 0 && SystemClock.elapsedRealtime() - this.LJIIIZ < 300) {
            return false;
        }
        this.LJIIIZ = SystemClock.elapsedRealtime();
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        C0VSS c0vss = new C0VSS();
        RelationService relationService = RelationService.INSTANCE;
        relationService.f2fService().f2fService();
        c0vss.LIZ.putString("enter_from", C997903oU.LIZ(currentActivity));
        relationService.f2fService().f2fService();
        c0vss.LIZ.putInt("FACE_TO_FACE_ENTRANCE_INTENT_KEY", 65282);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(currentActivity, "//radar");
        smartRouteBuildRoute.withParam(c0vss.LIZ);
        smartRouteBuildRoute.open();
        return true;
    }
}
