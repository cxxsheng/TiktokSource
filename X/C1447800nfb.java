package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.dialog.MultiProcessLoadingDialog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;

/* renamed from: X.0nfb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447800nfb {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:28:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.android.live.broadcast.dialog.MultiProcessLoadingDialog r16, android.content.Context r17, X.C1447890nfk r18, int r19) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1447800nfb.LIZ(com.bytedance.android.live.broadcast.dialog.MultiProcessLoadingDialog, android.content.Context, X.0nfk, int):void");
    }

    public static void LIZIZ(Activity activity, final MultiProcessLoadingDialog multiProcessLoadingDialog, C1447890nfk c1447890nfk, int i, boolean z) {
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), c1447890nfk);
        C1407180mc5.LIZ = json;
        Intent intent = new Intent(activity, (Class<?>) ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getHostActivity(38));
        intent.putExtra("multi_process_extra_scene", i);
        intent.putExtra("key_live_is_multi_process", true);
        intent.putExtra("multi_process_extra_is_local_test", false);
        if (z) {
            intent.putExtra("multi_process_extra_is_has_bg_bitmap", true);
        }
        intent.putExtra("multi_process_extra_process_id", Process.myPid());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config data length:");
        sb.append(json.length());
        ALogger.i("LiveBroadcastMultiProcessRestartHelper", StringBuilderCache.release(sb));
        if (json.length() < 174762) {
            intent.putExtra("multi_process_extra_is_has_data", true);
            intent.putExtra("multi_process_extra_data", json);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Room roomLIZIZ = c1447890nfk.LIZIZ();
        if (roomLIZIZ != null) {
            linkedHashMap.put("room_id", String.valueOf(roomLIZIZ.getId()));
            linkedHashMap.put("anchor_id", roomLIZIZ.getAnchorId());
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_multiprocess_restart_start", linkedHashMap, new Object[0]);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveBroadcastMultiProcessHelper_startMultiProcessActivity");
        transmitHandler.postDelayed(new Runnable() { // from class: X.05H9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MultiProcessLoadingDialog multiProcessLoadingDialog2 = multiProcessLoadingDialog;
                if (multiProcessLoadingDialog2 != null && multiProcessLoadingDialog2.isShowing()) {
                    multiProcessLoadingDialog.dismiss();
                }
            }
        }, 5000L);
    }
}
