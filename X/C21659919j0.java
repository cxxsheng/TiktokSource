package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19j0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21659919j0 implements InterfaceC20469014wP {
    public final /* synthetic */ C21664819jn LIZ;

    public final JSONObject LIZ() {
        JSONObject header = this.LIZ.c.getHeader();
        InterfaceC21418218l7 interfaceC21418218l7 = this.LIZ.c.LJIILL;
        if (interfaceC21418218l7 != null) {
            ((C21659319iu) interfaceC21418218l7).LIZ(header);
        }
        try {
            return new JSONObject(header, new String[]{"carrier_region", "region", "app_region"});
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.app1.eng.Engine$6", "fetchExternalHeaders", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public C21659919j0(C21664819jn c21664819jn) {
        this.LIZ = c21664819jn;
    }
}
