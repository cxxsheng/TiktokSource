package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.playerkit.api.IEventListener;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.ttvideoengine.log.VideoEventListener;
import com.ss.ttvideoengine.log.VideoEventManager;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13X5, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13X5 extends C20049813Qf {
    public static WeakReference<IEventListener> d;
    public static final C13XP e = new VideoEventListener() { // from class: X.13XP
        @Override // com.ss.ttvideoengine.log.VideoEventListener
        public void onEvent() {
            IEventListener iEventListener;
            WeakReference<IEventListener> weakReference = C13X5.d;
            if (weakReference != null && (iEventListener = weakReference.get()) != null) {
                iEventListener.onEvent(VideoEventManager.instance.popAllEvents());
            } else {
                if (!PlayerLog.LIZ) {
                    return;
                }
                PlayerLog.LIZIZ("video_playq", "eventListener null");
            }
        }

        @Override // com.ss.ttvideoengine.log.VideoEventListener
        public void onEventV2(String str) throws JSONException {
            JSONArray jSONArrayPopAllEventsV2;
            IEventListener iEventListener;
            if (!TextUtils.isEmpty(str) && Config.getInstance().isEnablePlayerLogV2() && (jSONArrayPopAllEventsV2 = VideoEventManager.instance.popAllEventsV2()) != null && jSONArrayPopAllEventsV2.length() > 0) {
                for (int i = 0; i < jSONArrayPopAllEventsV2.length(); i++) {
                    try {
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayPopAllEventsV2, i);
                        if (jSONObject != null) {
                            jSONObject.put("params_for_special", "videoplayer_monitor");
                        }
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pl.sd.im.uti.EngineEventListenerHelper$1", "oev2", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        return;
                    }
                }
                WeakReference<IEventListener> weakReference = C13X5.d;
                if (weakReference != null && (iEventListener = weakReference.get()) != null) {
                    iEventListener.onEvent2(jSONArrayPopAllEventsV2, str);
                }
            }
        }
    };
    public IEventListener c;

    public C13X5(InterfaceC20049613Qd interfaceC20049613Qd) {
        super(interfaceC20049613Qd);
    }
}
