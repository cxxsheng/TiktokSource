package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.ILiveHostOuterService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.XRtcUtils;

/* renamed from: X.0aOV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937480aOV {
    public static boolean LIZ(Context context, long j, Bundle bundle) {
        if (Live.getService() == null) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f115292).show();
            C1EWD.LIZJ(6, "LiveCheckHelper", Log.getStackTraceString(new Throwable("live invalid")));
            return false;
        }
        if (bundle.getInt("live.intent.extra.ITEM_TYPE", 1) == 16) {
            C858630XfW.LIZIZ("该节目暂时无法播放");
            return false;
        }
        if (C912940Zkv.LIZJ() != null) {
            InterfaceC937520aOZ vBootHelper = C912940Zkv.LIZJ().getVBootHelper();
            vBootHelper.startVBoost(vBootHelper.LIZ());
        }
        if (XRtcUtils.LIZIZ()) {
            return false;
        }
        if (context instanceof Activity) {
            ((Activity) context).getTaskId();
        }
        ILiveHostOuterService iLiveHostOuterServiceLJ = LiveHostOuterService.LJ();
        if (iLiveHostOuterServiceLJ != null && !iLiveHostOuterServiceLJ.LJIIL(j) && iLiveHostOuterServiceLJ.LJIIJ()) {
            C1EWD.LIZJ(4, "LiveEnterRoom", "playactivity_start_isLinkmicFloatWindowShowing");
            return false;
        }
        if (!LiveHostOuterService.LJ().isEnableShowTeenageTip()) {
            return true;
        }
        if (TextUtils.equals(bundle.getString("enter_method", ""), "push")) {
            C930890aDs.LJIILJJIL(j, bundle.getString("anchor_id", ""), "user_is_teen_mode");
        }
        return false;
    }
}
