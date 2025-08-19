package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14YE, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14YE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String scene, String memoryLevel, String enterFrom) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(memoryLevel, "memoryLevel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, scene);
        jSONObject.put("strategy", i);
        jSONObject.put("mem_level", memoryLevel);
        jSONObject.put("enter_from", enterFrom);
        JSONObject jSONObject2 = new JSONObject();
        CampaignPageReleaseMemoryMonitor campaignPageReleaseMemoryMonitor = CampaignPageReleaseMemoryMonitor.LIZ;
        jSONObject2.put("avail_mem_sys", CampaignPageReleaseMemoryMonitor.LIZJ().LIZLLL);
        ApmAgent.monitorEvent("flower_memory_downgrade_event", jSONObject, jSONObject2, new JSONObject());
    }
}
