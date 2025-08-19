package X;

import com.bytedance.apm.data.type.PerfData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0H5a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC439470H5a implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ long b;
    public final /* synthetic */ String c;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(this.a, this.b);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(Scene.SCENE_SERVICE, this.c);
            C1284700jQX.LJI().LIZIZ(new PerfData("page_load", "page_load", jSONObject, jSONObject2, null));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.mon.MonitorTool$5", "ru", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public RunnableC439470H5a(String str, long j, String str2) {
        this.a = str;
        this.b = j;
        this.c = str2;
    }
}
