package X;

import com.bytedance.android.live.room.share.ui.ScreenShotAutoObserveLandscapeDialog;
import com.bytedance.android.livesdk.vs.model.MatchShareParam;
import com.bytedance.android.livesdk.vs.model.PublishParam;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06lq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1745906lq {
    @JvmStatic
    public static ScreenShotAutoObserveLandscapeDialog LIZ(MatchShareParam params, InterfaceC1745806lp dismissCallback) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(dismissCallback, "dismissCallback");
        ScreenShotAutoObserveLandscapeDialog screenShotAutoObserveLandscapeDialog = new ScreenShotAutoObserveLandscapeDialog();
        PublishParam publishParam = params.l;
        if (publishParam == null || (str = publishParam.a) == null) {
            str = "";
        }
        screenShotAutoObserveLandscapeDialog.imageUrl = str;
        screenShotAutoObserveLandscapeDialog.params = params;
        screenShotAutoObserveLandscapeDialog.dismissCallback = dismissCallback;
        screenShotAutoObserveLandscapeDialog.setAnimationType("right");
        screenShotAutoObserveLandscapeDialog.setShouldUseNewPanel(true);
        return screenShotAutoObserveLandscapeDialog;
    }
}
