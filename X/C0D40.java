package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.IMonitorService;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.vmsdk.VmSdkSetting;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D40, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D40 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String roomId, final String methodName, final JSONObject params) {
        Unit unit;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!ECLiveABUtils.INSTANCE.getENABLE_EC_LIVE_CONTROLLER_MONITOR()) {
            return;
        }
        try {
            final Activity activityByLevel = ECAppInfoService.INSTANCE.getActivityByLevel(0);
            if (activityByLevel != null) {
                AsyncTaskKt.asyncEventWithoutLibra("liveController", new Runnable() { // from class: X.0D3p
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Unit unit2;
                        Activity activity = activityByLevel;
                        JSONObject jSONObject = params;
                        String str = roomId;
                        String str2 = methodName;
                        try {
                            IMonitorService iMonitorService = (IMonitorService) ECSdk.INSTANCE.getService(IMonitorService.class);
                            if (iMonitorService != null) {
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("roomId", str);
                                jSONObject2.put("methodName", str2);
                                iMonitorService.monitorParams(activity, "live_room_controller", "live_room_controller", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().getEcomVmsdkVerifyLiveRoomController());
                                unit2 = Unit.INSTANCE;
                            } else {
                                unit2 = null;
                            }
                            Result.m1866constructorimpl(unit2);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.ut.ECLiveControllerMonitor$monitor$1$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                });
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.ut.ecl36", "mo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
