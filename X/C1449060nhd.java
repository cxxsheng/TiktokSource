package X;

import android.os.Build;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.depend.IPropertyCache;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.live.model.Camera2AB;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nhd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449060nhd implements InterfaceC636970Ors {
    public final IPropertyCache LIZ = ((InterfaceC1449080nhf) ServiceManager.getService(InterfaceC940870aTy.class)).LLJLLIL();
    public final ILivePlayerService LIZIZ = LivePlayer.playerService();

    @Override // X.InterfaceC636970Ors
    public final void LIZ(String str, JSONObject jSONObject) throws JSONException {
        InterfaceC908060Zd3 interfaceC908060Zd3VqosLogger;
        String name;
        int i;
        if (jSONObject == null) {
            return;
        }
        String str2 = "";
        String strOptString = jSONObject.optString("mode", "");
        if ("push".equals(strOptString)) {
            return;
        }
        if (!"live_client_monitor_log".equals(str)) {
            jSONObject.optString("event_key");
            ((InterfaceC936960aNf) ServiceManager.getService(InterfaceC936960aNf.class)).monitorCommonLog(str, jSONObject);
            return;
        }
        int i2 = 2;
        try {
            if ("live_client_monitor_log".equals(str) && ("rtc".equals(strOptString) || "effect".equals(strOptString))) {
                if (!C1461740o25.LJII()) {
                    i = 2;
                } else {
                    i = 3;
                }
                jSONObject.put("live_message_fetch_type", i);
                ((InterfaceC936960aNf) ServiceManager.getService(InterfaceC936960aNf.class)).monitorCommonLog(str, jSONObject);
                jSONObject.optString("event_key");
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null) {
                    iInteractService.onRtcAVLinkLogMonitor(str, jSONObject);
                    return;
                }
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.mon.str19", "upl", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("uploadLog", e.getMessage());
        }
        try {
            int cameraType = new SSettingKey<Camera2AB>() { // from class: X.0nhe
                {
                    new Camera2AB(1, 0);
                }
            }.getValue().getCameraType();
            if (Build.VERSION.SDK_INT < 28) {
                i2 = cameraType;
            }
            jSONObject.put("camera", i2);
            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
            List<String> list = LiveEffectContext.LJII;
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ();
            String str3 = C1431860nFt.LIZ;
            jSONObject.put("filter_opened", !iLiveEffectComposerManagerLIZ.getCurrentSticker(str3).isEmpty());
            Sticker sticker = (Sticker) CollectionsKt___CollectionsKt.firstOrNull((List) C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().getCurrentSticker(str3));
            if (sticker != null && (name = sticker.getName()) != null) {
                str2 = name;
            }
            jSONObject.put("filter_name", str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.mon.str19", "upl", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("StreamLog", th);
        }
        try {
            jSONObject.put("live_platform_version", C468020IGv.LIZ);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.bro.mon.str19", "upl", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("StreamLog", th2);
        }
        ILivePlayerService iLivePlayerService = this.LIZIZ;
        if (iLivePlayerService != null && (interfaceC908060Zd3VqosLogger = iLivePlayerService.vqosLogger()) != null) {
            interfaceC908060Zd3VqosLogger.LIZ(jSONObject);
        }
    }
}
