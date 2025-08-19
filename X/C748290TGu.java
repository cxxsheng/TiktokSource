package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.ugc.aweme.live.LiveModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0TGu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748290TGu {
    public static final boolean LIZJ(LiveModel liveModel) {
        Intrinsics.checkNotNullParameter(liveModel, "<this>");
        return Intrinsics.areEqual(liveModel.getLiveType(), EnterInfiniBlockUtil.LIVE_HIGHLIGHT);
    }

    public static final boolean LIZLLL(LiveModel liveModel) {
        if (liveModel == null) {
            return false;
        }
        return Intrinsics.areEqual(liveModel.getLiveType(), "live_duet");
    }

    public static final String LIZ(LiveModel liveModel) {
        Intrinsics.checkNotNullParameter(liveModel, "<this>");
        try {
            return new JSONObject(liveModel.getPublicMissionParam()).optString("task_id");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.aw.ext49.liv726", "gtaid", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static final int LIZIZ(LiveModel liveModel) {
        Intrinsics.checkNotNullParameter(liveModel, "<this>");
        String liveType = liveModel.getLiveType();
        int iHashCode = liveType.hashCode();
        if (iHashCode != -1078782204) {
            if (iHashCode != -804491306) {
                if (iHashCode == -435027679 && liveType.equals(EnterInfiniBlockUtil.LIVE_HIGHLIGHT)) {
                    return 2;
                }
                return 0;
            }
            if (liveType.equals(EnterInfiniBlockUtil.LIVE_BACK_RECORD)) {
                return 3;
            }
            return 0;
        }
        if (liveType.equals("live_record")) {
            return 1;
        }
        return 0;
    }

    public static final boolean LJ(LiveModel liveModel) {
        Intrinsics.checkNotNullParameter(liveModel, "<this>");
        if (!Intrinsics.areEqual(liveModel.getLiveType(), "live_record") && !Intrinsics.areEqual(liveModel.getLiveType(), EnterInfiniBlockUtil.LIVE_BACK_RECORD)) {
            return false;
        }
        return true;
    }
}
