package X;

import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseFeedMonitor;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ApR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278740ApR implements InterfaceC278920Apj {
    public final C278720ApP LIZ = new C278720ApP();

    @Override // X.InterfaceC278920Apj
    public final boolean intercept(final Map<String, String> map) {
        final C278720ApP c278720ApP = this.LIZ;
        c278720ApP.getClass();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zLIZIZ = false;
        c278720ApP.LIZLLL = false;
        boolean zLIZLLL = true;
        if (!c278720ApP.LIZJ) {
            c278720ApP.LIZJ = true;
            c278720ApP.LJ.LJIIZILJ();
            zLIZLLL = c278720ApP.LIZ.LIZLLL(map, new InterfaceC278760ApT() { // from class: X.0ApU
                @Override // X.InterfaceC278760ApT
                public final void LIZ(Throwable th) throws JSONException {
                    int i;
                    C278720ApP c278720ApP2 = c278720ApP;
                    c278720ApP2.LIZJ = false;
                    c278720ApP2.LIZLLL = false;
                    c278720ApP2.LJ.LJIJJ(th, BaseFeedMonitor.RequestType.SERVICE_REQUEST_TYPE_REFRESH);
                    JSONObject jSONObject = new JSONObject();
                    c278720ApP.getClass();
                    C278720ApP.LIZIZ(0L, -4L);
                    c278720ApP.getClass();
                    if (NetworkUtils.isNetworkAvailable(C1621630sBy.LJI())) {
                        i = R.string.__res_0x7f119642;
                    } else {
                        i = R.string.__res_0x7f11a110;
                    }
                    ToastUtil.centerToast(i);
                    BaseMonitor.LJIILJJIL(jSONObject, "error_msg", th.toString());
                    C936910aNa.LJIIIIZZ("ttlive_feed_enter_all", 1, jSONObject);
                    C936910aNa.LJIIIIZZ("ttlive_feed_enter_error", 1, jSONObject);
                    ALogger.e("NewFeedStyleEntranceUtils", th);
                    if (ServiceManager.getService(IRoomModuleService.class) != null) {
                        LiveTracingMonitor.LIZIZ("ttlive_room_apm_enter_recovery", LiveTracingMonitor.EventModule.ROOM_APM, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, "missing apm for entering room from entrance", null, null, ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).newRoomExitExtensionMonitor("11").createExtraForLiveSquare(th.getMessage()));
                    }
                    c278720ApP.LIZIZ = null;
                }

                /* JADX WARN: Removed duplicated region for block: B:103:0x02e3 A[Catch: NumberFormatException -> 0x0301, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x0301, blocks: (B:101:0x02db, B:103:0x02e3), top: B:119:0x02db }] */
                /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
                /* JADX WARN: Removed duplicated region for block: B:26:0x00fe  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x0119  */
                /* JADX WARN: Removed duplicated region for block: B:32:0x0143  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x01c0  */
                /* JADX WARN: Removed duplicated region for block: B:50:0x01cb  */
                /* JADX WARN: Removed duplicated region for block: B:53:0x01d8  */
                /* JADX WARN: Removed duplicated region for block: B:60:0x01f9  */
                /* JADX WARN: Removed duplicated region for block: B:74:0x025c  */
                /* JADX WARN: Removed duplicated region for block: B:78:0x026e  */
                /* JADX WARN: Removed duplicated region for block: B:82:0x027a  */
                /* JADX WARN: Removed duplicated region for block: B:87:0x028a  */
                /* JADX WARN: Removed duplicated region for block: B:89:0x02a1  */
                @Override // X.InterfaceC278760ApT
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(X.C278780ApV r23) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 959
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C278770ApU.LIZIZ(X.0ApV):void");
                }
            });
            if (zLIZLLL) {
                if (c278720ApP.LIZIZ != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "type_with_feed");
                    bundle.putLong("anchor_id", 0L);
                    zLIZIZ = ((C04T5) ((IPullStreamService) ServiceManager.getService(IPullStreamService.class)).getLivePlayerOptimizer()).LIZIZ(c278720ApP.LIZIZ, 0L, bundle);
                }
                c278720ApP.LIZLLL = zLIZIZ;
                C278720ApP.LIZIZ(jElapsedRealtime, -3L);
            } else {
                c278720ApP.LIZJ = false;
                return zLIZLLL;
            }
        }
        return zLIZLLL;
    }
}
