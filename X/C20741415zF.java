package X;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.listener.ShareInfoCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.ShareInfoResp;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* renamed from: X.15zF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20741415zF extends AbstractC1350870l9G {
    public final Map<String, String> LIZ;

    public C20741415zF() {
        HashMap map = new HashMap();
        this.LIZ = map;
        map.put("share_qq", MicroConstants.Scene.QRCODE_SHARE_SHARE_QQ);
        map.put("share_qzone", MicroConstants.Scene.QRCODE_SHARE_SHARE_QZONE);
        map.put("share_wechat", MicroConstants.Scene.QRCODE_SHARE_SHARE_WECHAT);
        map.put("share_moments", MicroConstants.Scene.QRCODE_SHARE_SHARE_MOMENTS);
    }

    @Override // X.AbstractC1350870l9G
    public final boolean LIZ(final String str, String str2, int i, String str3, Boolean bool, String str4, Bundle bundle) {
        if (!BdpApiUtils.isAppBrandSchema(str)) {
            return false;
        }
        C20648415kF.LIZIZ(11, new JSONObject());
        SchemaInfo schemaInfo = SchemaInfo.parse(str);
        final String appId = schemaInfo.getAppId();
        String token = schemaInfo.getToken();
        final String location = schemaInfo.getLocation();
        final String launchFrom = schemaInfo.getLaunchFrom();
        if (TextUtils.isEmpty(location)) {
            location = schemaInfo.getCustomField("launch_from");
        }
        if (location == null) {
            location = "";
        }
        if (bundle.getBoolean("key_clear_clip_board", false)) {
            C20716515vE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        }
        if (TextUtils.isEmpty(launchFrom)) {
            launchFrom = "qrcode_share";
        }
        MiniAppServiceProxy.inst().getService().getShareInfo(token, new ShareInfoCallback() { // from class: X.15zD
            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.ShareInfoCallback
            public final void onError() {
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.ShareInfoCallback
            public final void onSuccess(final ShareInfoResp.Data data) {
                String str5;
                final C20741415zF c20741415zF = this.LJ;
                final String str6 = str;
                final String str7 = location;
                c20741415zF.getClass();
                Task.call(new Callable() { // from class: X.15yz
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C20741415zF c20741415zF2 = c20741415zF;
                        ShareInfoResp.Data data2 = data;
                        String str8 = str6;
                        String str9 = str7;
                        c20741415zF2.getClass();
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            ShareDependServiceImpl.LJJLIIIJ().LJJJJIZL(currentActivity, MiniAppServiceProxy.inst().getService(), data2, str8, str9, c20741415zF2.LIZ);
                            return null;
                        }
                        return null;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("mp_id", appId);
                eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, (String) ((HashMap) this.LJ.LIZ).get(location));
                eventMapBuilderNewBuilder.appendParam("position", location);
                eventMapBuilderNewBuilder.appendParam("enter_from", launchFrom);
                if (BdpApiUtils.isMicroAppSchema(str)) {
                    str5 = "micro_app";
                } else {
                    str5 = "micro_game";
                }
                eventMapBuilderNewBuilder.appendParam("_param_for_special", str5);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.command.MicroAppJumpHandler", "com.ss.android.ugc.aweme.backflow.command.MicroAppJumpHandler$1", "onSuccess", "(Lcom/ss/android/ugc/aweme/miniapp_api/model/ShareInfoResp$Data;)V", "0");
            }
        });
        return true;
    }
}
