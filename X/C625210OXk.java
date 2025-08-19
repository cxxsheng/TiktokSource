package X;

import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OXk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C625210OXk {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public boolean LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public String LJI = "";
    public String LJII = "";

    public final void LIZ() throws JSONException {
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", this.LJI);
            jSONObject.put(Scene.SCENE_SERVICE, this.LJII);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("duration", jCurrentTimeMillis - this.LIZIZ);
            jSONObject2.put("duration_added", ((this.LIZJ + this.LIZLLL) + jCurrentTimeMillis) - this.LJ);
            jSONObject2.put("business_duration", this.LIZJ);
            jSONObject2.put("message_duration", this.LIZLLL);
            jSONObject2.put("live_message_center_duration", this.LJFF - this.LJ);
            jSONObject2.put("render_duration", jCurrentTimeMillis - this.LJFF);
            IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
            if (iECMonitorService != null) {
                iECMonitorService.monitorEvent("live_ec_update_message_duration", jSONObject, jSONObject2, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.mes.liv452", "r", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LJFF = System.currentTimeMillis();
        this.LJII = scene;
    }
}
