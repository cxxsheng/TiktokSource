package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* renamed from: X.0IGl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467920IGl {
    public static volatile C467920IGl LIZIZ;
    public final Map<String, Object> LIZ = new HashMap();

    public static String LIZ() {
        if (LIZIZ == null) {
            LIZIZ = new C467920IGl();
        }
        Object obj = ((HashMap) LIZIZ.LIZ).get("release_build");
        if (obj != null) {
            String strValueOf = String.valueOf(obj);
            if (strValueOf.length() >= 16) {
                return strValueOf;
            }
            return "invalid";
        }
        return "invalid";
    }

    public C467920IGl() throws IOException {
        Context contextLJ = C1264990iuk.LJ();
        if (contextLJ == null) {
            return;
        }
        Properties properties = new Properties();
        try {
            properties.load(contextLJ.getAssets().open("slardar.properties"));
            for (Map.Entry entry : properties.entrySet()) {
                this.LIZ.put(String.valueOf(entry.getKey()), entry.getValue());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.con1.BitsConfig", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
