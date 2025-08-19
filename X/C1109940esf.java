package X;

import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0esf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109940esf {
    public static final /* synthetic */ int LIZ = 0;

    static {
        DesktopAppServiceImpl.LJIIZILJ().LJIILIIL("returnDesktopAppInstallResult", "returnDesktopAppInstallResult", new InterfaceC1110430etS() { // from class: X.0ese
            @Override // X.InterfaceC1110430etS
            public final void LJIILIIL(C1110350etK sceneInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) throws JSONException {
                Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
                int i = C1109940esf.LIZ;
                C1109940esf.LIZ(desktopAppStatusChangeInfo, 1, "");
            }

            @Override // X.InterfaceC1110430etS
            public final void LIZIZ(C1110350etK c1110350etK, String str) {
                C1105450elQ.LJFF(c1110350etK, str);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                C1105450elQ.LJ(c1110350etK, c1110230et8);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJFF(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                C1105450elQ.LIZLLL(c1110350etK, c1110250etA);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJII(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                C1105450elQ.LIZJ(c1110350etK, c1110230et8);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILJJIL(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                C1105450elQ.LIZ(c1110350etK, c1110250etA);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
            }
        });
    }

    public static void LIZ(C1110240et9 desktopAppStatusChangeInfo, int i, String errTips) throws JSONException {
        Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
        Intrinsics.checkNotNullParameter(errTips, "errTips");
        if (!Intrinsics.areEqual(desktopAppStatusChangeInfo.LIZJ, "install")) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("returnDesktopInstallResultEvent, eventType is ");
        sb.append(desktopAppStatusChangeInfo.LIZJ);
        sb.append(", installName is ");
        sb.append(desktopAppStatusChangeInfo.LIZIZ);
        ALog.i("DesktopTaskEventManager", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", i);
        jSONObject.put("err_tips", errTips);
        jSONObject.put("install_type", desktopAppStatusChangeInfo.LIZ);
        jSONObject.put("install_name", desktopAppStatusChangeInfo.LIZIZ);
        EventCenter.enqueueEvent(new Event("returnDesktopAppInstallResult", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }
}
