package X;

import android.os.Bundle;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.utils.LiveMultiTabHandler;
import com.bytedance.android.livesdkapi.depend.model.FloatWindowBusinessLine;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.model.LiveMoreEntranceFloatWindowModel;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.experiment.LiveInnerFeedMoreLeftEntranceExperiment;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.0ZnE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914370ZnE implements InterfaceC914390ZnG {
    public static final C914370ZnE LIZ = new C914370ZnE();

    public final void LIZIZ(FragmentActivity fragmentActivity) {
        LiveMultiTabHandler liveMultiTabHandler = LiveMultiTabHandler.LIZ;
        if (fragmentActivity != null && LiveMultiTabHandler.LJIILIIL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryStopMultiTabFloatWindow ");
            sb.append(fragmentActivity);
            ALogger.i("LiveMultiTabHandler", StringBuilderCache.release(sb));
            ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
            if (iLiveVideoFloatWindowService != null) {
                iLiveVideoFloatWindowService.stopShowFloatInNextLifecycle();
            }
        }
    }

    public final void LIZ(FragmentActivity fragmentActivity, HashMap map, HashMap map2) {
        LiveMoreEntranceFloatWindowModel liveMoreEntranceFloatWindowModel;
        boolean zLJIIL;
        boolean zLJIILIIL;
        Object objCreateFailure;
        int i;
        LiveMultiTabHandler liveMultiTabHandler = LiveMultiTabHandler.LIZ;
        if (fragmentActivity != null && (liveMoreEntranceFloatWindowModel = C914380ZnF.LIZ) != null && !liveMoreEntranceFloatWindowModel.LJFF) {
            InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
            innerFloatExtra.setRequestPage("more_live");
            innerFloatExtra.setMute(true);
            HashMap<String, String> map3 = new HashMap<>();
            map3.putAll(map);
            map3.put("enter_from", "tablive");
            map3.put("enter_from_merge", liveMoreEntranceFloatWindowModel.LIZ);
            map3.put("enter_method", liveMoreEntranceFloatWindowModel.LIZIZ);
            innerFloatExtra.setMobParams(map3);
            innerFloatExtra.setUseNormalMode(true);
            innerFloatExtra.setOuterRoom(liveMoreEntranceFloatWindowModel.getRoom());
            innerFloatExtra.setEnterFromMerge(liveMoreEntranceFloatWindowModel.LIZ);
            innerFloatExtra.setEnterMethod(liveMoreEntranceFloatWindowModel.LIZIZ);
            innerFloatExtra.setBusinessLine(FloatWindowBusinessLine.MoreAnchor);
            innerFloatExtra.setEnableExtParams(true);
            HashMap<String, String> map4 = new HashMap<>();
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            boolean zLJI = false;
            if (iHostBusiness != null && iHostBusiness.getLiveMultiTabDepend() != null && LiveInnerFeedMoreLeftEntranceExperiment.LIZ().LJ()) {
                map4.put("next_show_use_default_mute_config_scene", "more_live");
            }
            innerFloatExtra.setExtParams(map4);
            if (map2 != null && (!map2.isEmpty())) {
                String str = (String) map2.get("layout_right_margin_dp");
                int i2 = -1;
                if (str != null) {
                    i = Integer.parseInt(str);
                } else {
                    i = -1;
                }
                String str2 = (String) map2.get("layout_bottom_margin_dp");
                if (str2 != null) {
                    i2 = Integer.parseInt(str2);
                }
                if (i > 0) {
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(1, 1);
                    layoutParams.addRule(12);
                    layoutParams.addRule(11);
                    layoutParams.bottomMargin = (int) C1752906my.LIZ(fragmentActivity, i2);
                    layoutParams.rightMargin = (int) C1752906my.LIZ(fragmentActivity, i);
                    innerFloatExtra.setParams(layoutParams);
                }
            }
            IHostBusiness iHostBusiness2 = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness2 != null && iHostBusiness2.getLiveMultiTabDepend() != null) {
                zLJIIL = LiveInnerFeedMoreLeftEntranceExperiment.LIZ().LJIIL();
            } else {
                zLJIIL = false;
            }
            innerFloatExtra.setSkipCheckResumed(zLJIIL);
            IHostBusiness iHostBusiness3 = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness3 != null && iHostBusiness3.getLiveMultiTabDepend() != null) {
                zLJI = LiveInnerFeedMoreLeftEntranceExperiment.LIZ().LJI();
            }
            innerFloatExtra.setForceNotSharedLiveClient(zLJI);
            IHostBusiness iHostBusiness4 = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness4 != null && iHostBusiness4.getLiveMultiTabDepend() != null) {
                zLJIILIIL = LiveInnerFeedMoreLeftEntranceExperiment.LIZ().LJIILIIL();
            } else {
                zLJIILIIL = true;
            }
            innerFloatExtra.setWhetherUnMuteWhenStop(zLJIILIIL);
            try {
                objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("float_view_enter_room_business_tag", "more_live"));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.ut.LiveMultiTabHandler", "showMultiTabFloatWindow", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Bundle bundle = null;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str3 = (String) objCreateFailure;
            long[] jArr = liveMoreEntranceFloatWindowModel.LJ;
            if (jArr != null) {
                bundle = new Bundle();
                bundle.putLongArray("live.intent.extra.ENTER_ROOM_IDS", jArr);
            }
            innerFloatExtra.setRoomEnterConfig(new C914190Zmw(str3, bundle, 3));
            ALogger.i("LiveMultiTabHandler", "showMultiTabFloatWindow " + fragmentActivity);
            ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
            if (iLiveVideoFloatWindowService != null) {
                iLiveVideoFloatWindowService.startShowFloat(fragmentActivity, innerFloatExtra);
            }
            LiveMoreEntranceFloatWindowModel liveMoreEntranceFloatWindowModel2 = C914380ZnF.LIZ;
            if (liveMoreEntranceFloatWindowModel2 != null) {
                liveMoreEntranceFloatWindowModel2.LJFF = true;
            }
        }
    }
}
