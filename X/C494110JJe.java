package X;

import android.app.Application;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.event.ICallHostEvent;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C494110JJe extends AbstractC494130JJg {
    public boolean h;
    public boolean i;
    public ICallHostEvent j;

    @Override // X.AbstractC494130JJg
    public final boolean LIZJ() {
        return this.h;
    }

    @Override // X.AbstractC494130JJg
    public final boolean LIZLLL() {
        return this.h;
    }

    @Override // X.AbstractC494130JJg
    public final boolean LJ() {
        return this.i;
    }

    @Override // X.AbstractC494130JJg
    public final boolean LJFF() {
        return !this.e.isEmpty();
    }

    @Override // X.AbstractC494130JJg
    public final void LJIIIIZZ(JSONArray ja) {
        Intrinsics.checkNotNullParameter(ja, "ja");
        String string = ja.toString();
        Intrinsics.checkNotNullExpressionValue(string, "ja.toString()");
        LJII(string);
    }

    @Override // X.AbstractC494130JJg
    public final void LJI(IAppInfo appInfo) {
        SchemaInfo schemeInfo;
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        boolean z = false;
        if (C0JTV.LIZIZ() && (schemeInfo = appInfo.getSchemeInfo()) != null && schemeInfo.getBooleanCustomField("verify")) {
            z = true;
        }
        this.h = z;
        if (!z) {
            this.d.post(new RunnableC494170JJk(this));
        } else {
            LIZIZ();
        }
    }

    @Override // X.AbstractC494130JJg
    public final void LJII(String content) throws JSONException {
        Intrinsics.checkNotNullParameter(content, "content");
        final JSONObject jSONObject = new JSONObject();
        IAppInfo appInfo = this.a.getAppInfo();
        Application applicationContext = this.a.getApplicationContext();
        try {
            jSONObject.put("points", content);
            jSONObject.put("mp_id", appInfo.getAppId());
            jSONObject.put("mp_name", appInfo.getAppName());
            jSONObject.put("index", this.c.getAndIncrement());
            jSONObject.put("_param_for_special", "micro_game");
            jSONObject.put("cpu_time", SystemClock.elapsedRealtime());
            jSONObject.put("unique_id", this.b);
            jSONObject.put("lib_version", ((JsRuntimeService) this.a.getService(JsRuntimeService.class)).getBaseBundleVerString());
            MiniAppVersionHelper miniAppVersionHelper = MiniAppVersionHelper.INSTANCE;
            jSONObject.put("miniapp_sdk_version", miniAppVersionHelper.getFullAppSdkVersion());
            jSONObject.put("dora_version", miniAppVersionHelper.getDoraVersion());
            jSONObject.put("launch_from", appInfo.getLaunchFrom());
            jSONObject.put(Scene.SCENE_SERVICE, appInfo.getScene());
            jSONObject.put("location", appInfo.getLocation());
            jSONObject.put(Constants.APP_ID, HostAppInfoUtil.getInstance().getAppId());
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, HostAppInfoUtil.getInstance().getVersionCode());
            jSONObject.put("version_code", HostAppInfoUtil.getInstance().getUpdateVersionCode());
            jSONObject.put("channel", HostAppInfoUtil.getInstance().getChannel());
            jSONObject.put("user_id", ((HostInfoService) this.a.getService(HostInfoService.class)).getHostAppUserInfo().getSecUserId());
            jSONObject.put("device_id", HostAppInfoUtil.getInstance().getDeviceId());
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("os_type", "Android");
            jSONObject.put("os_version", DevicesUtil.getSystem());
            jSONObject.put("access", NetUtil.getNewNetType(applicationContext));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.rep1.ti.eve22", "pac1d", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable(C494110JJe.class.getName(), "", e);
        }
        final ICallHostEvent iCallHostEvent = this.j;
        if (iCallHostEvent == null) {
            iCallHostEvent = (ICallHostEvent) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(ICallHostEvent.class);
            this.j = iCallHostEvent;
        }
        BdpPoolUtils.postEventTask(new Runnable() { // from class: X.0JJn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                iCallHostEvent.sendEventV3Async("mp_load_timeline", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C494110JJe(BdpAppContext appContext, Looper looper) {
        super(appContext, looper);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.h = C0JTV.LIZIZ();
    }
}
