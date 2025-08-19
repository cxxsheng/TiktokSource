package X;

import android.util.Log;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.opengl.RenderVideoSink;
import org.json.JSONObject;

/* renamed from: X.0CFF, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CFF {
    public static boolean LIZ() {
        if (C0CFH.LIZLLL) {
            boolean enableSwitchStreamOpt = C312850C8a.LIZ.getValue().getEnableSwitchStreamOpt();
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (enableSwitchStreamOpt && iInteractService != null) {
                if (!iInteractService.isVideoChorus() && iInteractService.getCurrentUiLayout() != 62) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static void LIZJ(LiveCore liveCore) {
        ILayerControl layerControl;
        if (!LIZ()) {
            return;
        }
        TransmitHandler transmitHandler = C0CFH.LIZ;
        C0CFG c0cfg = C0CFH.LIZJ;
        if (transmitHandler != null && c0cfg != null) {
            C0CFH.LJFF = false;
            QmiHandler.removeCallbacks2(transmitHandler, c0cfg);
            RenderVideoSink renderVideoSink = C0CFH.LIZIZ;
            if (renderVideoSink != null) {
                renderVideoSink.release();
            }
            C0CFH.LIZIZ = null;
            if (liveCore != null && (layerControl = liveCore.getLayerControl()) != null) {
                layerControl.setOriginTriggering(layerControl.getLocalOriginLayer().name());
            }
        }
    }

    public static void LIZIZ(LiveCore liveCore) {
        ILayerControl layerControl;
        if (!LIZ()) {
            return;
        }
        if (C0CFH.LJFF) {
            if (liveCore != null && (layerControl = liveCore.getLayerControl()) != null) {
                layerControl.setOriginTriggering("TriggerLayer");
                return;
            }
            return;
        }
        if (liveCore != null) {
            C0CFH.LIZIZ = liveCore.createRenderVideoSink("TriggerLayer", 0, 0);
            liveCore.getLayerControl().setOriginTriggering("TriggerLayer");
        } else {
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            Throwable th = new Throwable("LiveCore is null!");
            talkRoomBusinessFullLinkMonitor.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_msg", Log.getStackTraceString(th));
            C0CKT.LJIJJ(LinkMonitorData.SingleViewTriggerTaskException, jSONObject, 0, null, false, 28);
        }
        TransmitHandler transmitHandler = C0CFH.LIZ;
        C0CFG c0cfg = C0CFH.LIZJ;
        if (transmitHandler != null && c0cfg != null) {
            C0CFH.LJFF = true;
            transmitHandler.post(c0cfg);
        }
    }
}
