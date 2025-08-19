package X;

import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.monitor.MonitorServiceName;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0R5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694280R5b {
    public final InterfaceC687550QrG LIZ;
    public final RecordControlCoreComponent LIZIZ;
    public final CameraComponentModel LIZJ;
    public final C0R5U LIZLLL;

    public static void LIZ(C0R50 c0r50) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_code", c0r50.LIZ);
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, c0r50.LJI);
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, Log.getStackTraceString(new Throwable("delete last segments")));
            CukaieManifest cukaieManifest = CukaieManifest.LIZ;
            cukaieManifest.getClass();
            ((InterfaceC694340R5h) CukaieManifest.LJII.getValue(cukaieManifest, CukaieManifest.LIZIZ[5])).monitorStatusRate(MonitorServiceName.SERVICE_RECORD_SEGMENTS_DELETE_ILLEGAL, 0, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.del7", "rildel", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void onEvent(C0R50 c0r50) {
        boolean zBooleanValue;
        TimeSpeedModelExtension timeSpeedModelExtensionRemove;
        C0R5U c0r5u;
        ShortVideoSegments shortVideoSegmentsLIZIZ = this.LIZJ.LIZIZ();
        C0R5U c0r5u2 = this.LIZLLL;
        if (c0r5u2 != null) {
            zBooleanValue = c0r5u2.LIZJ.invoke().booleanValue();
        } else {
            zBooleanValue = false;
        }
        CukaieManifest.LJFF().d("DeleteLastFragmentEventHandlerFactory:onEvent,is segment empty" + shortVideoSegmentsLIZIZ.isEmpty() + ",enableTitan:" + zBooleanValue);
        if (!shortVideoSegmentsLIZIZ.isEmpty()) {
            RecordControlCoreComponent recordControlCoreComponent = this.LIZIZ;
            C694360R5j event = C694360R5j.LIZ;
            recordControlCoreComponent.getClass();
            Intrinsics.checkNotNullParameter(event, "event");
            recordControlCoreComponent.H2.onNext(event);
            if (!shortVideoSegmentsLIZIZ.isEmpty()) {
                timeSpeedModelExtensionRemove = shortVideoSegmentsLIZIZ.remove(shortVideoSegmentsLIZIZ.size() - 1);
                ((C705360Ret) this.LIZIZ.g1()).LJIIZILJ.removeLastSegment();
                CameraComponentModel cameraComponentModel = this.LIZJ;
                long jCalculateRealTime = TimeSpeedModelExtension.calculateRealTime(shortVideoSegmentsLIZIZ);
                if (cameraComponentModel.k) {
                    cameraComponentModel.l = jCalculateRealTime;
                } else {
                    cameraComponentModel.i = jCalculateRealTime;
                }
                this.LIZJ.N.a.removeLastArray();
                this.LIZJ.N.d.removeLastArray();
                this.LIZJ.N.b.removeLastArray();
                this.LIZJ.N.c.removeLastArray();
                this.LIZJ.N.e.removeLast();
                this.LIZJ.N.f.removeLast();
                this.LIZJ.N.h.removeLast();
                this.LIZJ.N.g.removeLast();
                CameraComponentModel cameraComponentModel2 = this.LIZJ;
                if (cameraComponentModel2.s.l.size() > 0) {
                    cameraComponentModel2.s.l.remove(r1.size() - 1);
                }
                this.LIZIZ.z0(C0R58.LIZ(this.LIZJ.LIZJ(), shortVideoSegmentsLIZIZ, true));
                if (shortVideoSegmentsLIZIZ.isEmpty() && this.LIZJ.LIZIZ().isEmpty() && (c0r5u = this.LIZLLL) != null && c0r5u.LJII.invoke(this.LIZJ).booleanValue()) {
                    this.LIZ.zW0(new C0R5H(3));
                } else {
                    this.LIZ.zW0(new C0R5H(4));
                }
                this.LIZIZ.LLZLI(true);
                this.LIZIZ.t0(c0r50);
                if (zBooleanValue) {
                    this.LIZIZ.x.LJI(timeSpeedModelExtensionRemove);
                }
            } else {
                throw new NoSuchElementException("List is empty.");
            }
        } else {
            try {
                CukaieManifest.LJFF().w("DeleteLastFragmentEventHandlerFactory:onEvent,deleteLastFrag when segments in business is empty.reason:" + c0r50.LJI + ",recordState:" + c0r50.LIZ);
                this.LIZIZ.t0(c0r50);
                LIZ(c0r50);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.del7", "oe", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            timeSpeedModelExtensionRemove = null;
        }
        if (shortVideoSegmentsLIZIZ.isEmpty()) {
            if (!this.LIZJ.LJII()) {
                this.LIZIZ.b71(this.LIZJ.x, false);
            }
            RecordControlCoreComponent recordControlCoreComponent2 = this.LIZIZ;
            if (!recordControlCoreComponent2.e.k) {
                recordControlCoreComponent2.C1.LJFF(Boolean.FALSE);
            }
        }
        ((C694290R5c) this.LIZIZ.W.getValue()).onEvent();
        if (!zBooleanValue) {
            this.LIZIZ.x.LJI(timeSpeedModelExtensionRemove);
        }
    }

    public C694280R5b(InterfaceC687550QrG interfaceC687550QrG, RecordControlCoreComponent recordControlCoreComponent, CameraComponentModel cameraComponentModel, C0R5U c0r5u) {
        this.LIZ = interfaceC687550QrG;
        this.LIZIZ = recordControlCoreComponent;
        this.LIZJ = cameraComponentModel;
        this.LIZLLL = c0r5u;
    }
}
