package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.portrait.api.PortraitType;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import org.json.JSONObject;

/* renamed from: X.12oK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC19909312oK {
    public boolean a;

    public abstract boolean LIZ(String str, PortraitType portraitType);

    public void LIZIZ() {
    }

    public abstract C1760580vo5 LIZJ(PortraitType portraitType, String str, String str2, JSONObject jSONObject);

    @Deprecated(message = "废弃")
    public ConcurrentHashMap<String, String> LJ() {
        return null;
    }

    public final void LJFF() {
        if (!this.a) {
            this.a = true;
            try {
                LIZIZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.por.api.PortraitProducer", "init$Portrait_release", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
