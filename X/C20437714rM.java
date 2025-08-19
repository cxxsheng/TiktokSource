package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.im.core.api.exp.EventSampleRate;
import com.bytedance.im.core.dependency.IImMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14rM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20437714rM implements IImMonitor {
    public static final C20437714rM LIZ = new C20437714rM();

    @Override // com.bytedance.im.core.dependency.IImMonitor
    public final boolean needDropEventBySampling(String str) {
        C20437814rN.LIZLLL();
        return C1866710yZG.LIZIZ(str);
    }

    @Override // com.bytedance.im.core.dependency.IImMonitor
    public final void LIZIZ(JSONObject jSONObject) {
        C20437814rN.LIZLLL();
        MonitorUtils.monitorCommonLog("im_event", jSONObject);
    }

    @Override // com.bytedance.im.core.dependency.IImMonitor
    public final void LIZ(Throwable th) {
        Exception exc;
        try {
            C20437814rN.LIZLLL();
            if (!(th instanceof Exception) || (exc = (Exception) th) == null) {
                exc = new Exception(th);
            }
            CrashlyticsWrapper.catchException(exc);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.i.co.sd.sdk3", "moexc", "java/lang/Throwable", ProfileManager.VERSION);
            C20437814rN.LJI();
            if (!C442610HHc.LIZIZ(C1740710vI2.LIZJ())) {
                throw th2;
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.IImMonitor
    public final boolean LJI(float f, String str) {
        return EventSampleRate.LIZ(f, str);
    }

    @Override // com.bytedance.im.core.dependency.IImMonitor
    public final void LIZJ(String serviceName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        C20437814rN.LIZLLL();
        MonitorUtils.monitorDuration(serviceName, jSONObject, null);
    }

    @Override // com.bytedance.im.core.dependency.IImMonitor
    public final void LJ(String str, JSONObject jSONObject) {
        if (str != null && str.length() != 0) {
            C20437814rN.LIZLLL();
            C20437914rO.LIZ.LIZLLL(str, jSONObject);
        }
    }

    @Override // com.bytedance.im.core.dependency.IImMonitor
    public final void monitorTeaEvent(String event, JSONObject jSONObject) {
        if (event != null && event.length() != 0) {
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO = C20437914rO.LIZ;
            Intrinsics.checkNotNullParameter(event, "event");
            if (EventSampleRate.LIZ(0.0f, event)) {
                c20437914rO.LIZLLL(event, jSONObject);
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.IImMonitor
    public final void LIZLLL(String service, String str, Map map) {
        Intrinsics.checkNotNullParameter(service, "service");
        C20437814rN.LIZLLL();
        if (str == null) {
            str = "";
        }
        C568800MCl.LJIIIZ(service, str, "im_event", map);
    }

    @Override // com.bytedance.im.core.dependency.IImMonitor
    public final void LJFF(JSONObject jSONObject, String event, float f) {
        if (event != null && event.length() != 0) {
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO = C20437914rO.LIZ;
            Intrinsics.checkNotNullParameter(event, "event");
            if (EventSampleRate.LIZ(f, event)) {
                c20437914rO.LIZLLL(event, jSONObject);
            }
        }
    }

    public static void LJII(String str, String str2, Throwable th) {
        C20440114rk.LIZ.getClass();
        if (!C20440114rk.LIZIZ) {
            return;
        }
        if (C1748690vUu.LIZ(str2)) {
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO = C20437914rO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(' ');
            sb.append(str2);
            c20437914rO.LIZJ("imsdk2", StringBuilderCache.release(sb));
        }
        if (th != null) {
            C20437814rN.LIZLLL();
            IMLog.e("iesimcore", th);
        }
    }
}
