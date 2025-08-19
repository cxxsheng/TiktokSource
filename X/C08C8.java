package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;

/* renamed from: X.08C8, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08C8 {
    public static final /* synthetic */ int LIZ = 0;

    public static HashMap LIZ() {
        try {
            InterfaceC1042510d7u interfaceC1042510d7uLIZ = C1067750dmc.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            if (interfaceC1042510d7uLIZ != null) {
                HashMap map = (HashMap) new Gson().fromJson(interfaceC1042510d7uLIZ.getJump2ThirdPermissionDateMap(""), new TypeToken<HashMap<String, String>>() { // from class: X.08A8
                }.getType());
                if (map == null) {
                    return new HashMap();
                }
                return map;
            }
            return new HashMap();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.thi2.thi3", "glaspedama", "java/lang/Exception", ProfileManager.VERSION);
            return new HashMap();
        }
    }
}
