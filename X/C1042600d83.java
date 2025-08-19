package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;

@SettingsKey("ecommerce_desc")
/* renamed from: X.0d83, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042600d83 {
    public static final C1042600d83 LIZ = new C1042600d83();

    public static C1042610d84 LIZ() {
        String strLIZJ;
        Object objFromJson = null;
        C1042610d84 c1042610d84 = (C1042610d84) SettingsManager.getInstance().getValueSafely("ecommerce_desc", C1042610d84.class, null);
        if (c1042610d84 != null) {
            return c1042610d84;
        }
        try {
            InterfaceC1042510d7u interfaceC1042510d7uLIZ = C1067750dmc.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            if (interfaceC1042510d7uLIZ != null && (strLIZJ = interfaceC1042510d7uLIZ.LIZJ()) != null && strLIZJ.length() > 0) {
                objFromJson = new Gson().fromJson(strLIZJ, C1042610d84.class);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.set.ecs28", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
        }
        return (C1042610d84) objFromJson;
    }
}
