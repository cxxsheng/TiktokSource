package X;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.impl.view.XrtcViewScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.exception.NitaViewNotFindException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.rocket.android.rtc.ui.util.XrPrecompileViewUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0xQ5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822580xQ5 {
    public static final /* synthetic */ int LIZ = 0;

    public static View LIZ(Context context, int i, XrtcViewScene scene) throws JSONException {
        View reuseViewWithActvity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        boolean z = true;
        if (context instanceof Activity) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Activity activity = (Activity) context;
            Intrinsics.checkNotNullParameter(activity, "activity");
            SystemClock.elapsedRealtime();
            try {
                reuseViewWithActvity = ((AbsGlobalNitaView) Nita.INSTANCE.getNitaView("xrtc_voip_page_layout")).getReuseViewWithActvity(i, activity, true);
            } catch (NitaViewNotFindException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.im.pre1.xrt19", "gprev", "com/bytedance/nita/exception/NitaViewNotFindException", ProfileManager.VERSION);
                reuseViewWithActvity = null;
            }
            if (reuseViewWithActvity != null) {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                XrRtcMonitorHelper.LJJ(ProfileManager.VERSION, ProfileManager.VERSION, (int) jElapsedRealtime2, scene.getValue());
                return reuseViewWithActvity;
            }
            XrRtcMonitorHelper xrRtcMonitorHelper2 = XrRtcMonitorHelper.LIZ;
            XrRtcMonitorHelper.LJJ("0", ProfileManager.VERSION, 0, scene.getValue());
        }
        XrPrecompileViewUtil xrPrecompileViewUtil = XrPrecompileViewUtil.LIZ;
        xrPrecompileViewUtil.getClass();
        if (scene != XrtcViewScene.VOIP_ACTIIVTY) {
            z = false;
        }
        if (z) {
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            XrPrecompileViewUtil.SceneType scene2 = XrPrecompileViewUtil.SceneType.PERSONAL_CALL_ROOT_LAYOUT;
            Intrinsics.checkNotNullParameter(scene2, "scene");
            XrPrecompileViewUtil.LIZIZ = scene2;
            C2234501CQz.LIZ = xrPrecompileViewUtil;
            View viewLIZIZ = C2234501CQz.LIZIZ(context, i, null, false, -1);
            Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
            long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime3;
            XrRtcMonitorHelper xrRtcMonitorHelper3 = XrRtcMonitorHelper.LIZ;
            XrRtcMonitorHelper.LJJ(ProfileManager.VERSION, "2", (int) jElapsedRealtime4, scene.getValue());
            return viewLIZIZ;
        }
        long jElapsedRealtime5 = SystemClock.elapsedRealtime();
        View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
        long jElapsedRealtime6 = SystemClock.elapsedRealtime() - jElapsedRealtime5;
        XrRtcMonitorHelper xrRtcMonitorHelper4 = XrRtcMonitorHelper.LIZ;
        XrRtcMonitorHelper.LJJ(ProfileManager.VERSION, "0", (int) jElapsedRealtime6, scene.getValue());
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }
}
