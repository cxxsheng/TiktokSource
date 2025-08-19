package X;

import android.os.SystemClock;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.113f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194804113f {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public long LIZLLL;
    public long LJ;

    public final void LIZ(boolean z) {
        C194805113g c194805113g = new C194805113g(this.LIZ, this.LIZIZ, this.LIZJ, z);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.LIZLLL;
        c194805113g.LJ = jElapsedRealtime - j;
        long j2 = this.LJ;
        if (j2 > 0) {
            c194805113g.LJFF = j2 - j;
        }
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        eventJsonBuilder.addValuePair("service", c194805113g.LIZ);
        eventJsonBuilder.addValuePair("action", c194805113g.LIZIZ);
        eventJsonBuilder.addValuePair(Scene.SCENE_SERVICE, c194805113g.LIZJ);
        eventJsonBuilder.addValuePair("cost", Long.valueOf(c194805113g.LJ));
        long j3 = c194805113g.LJFF;
        if (j3 > 0) {
            eventJsonBuilder.addValuePair("cache_cost", Long.valueOf(j3));
        }
        eventJsonBuilder.addValuePair("success", Boolean.valueOf(c194805113g.LIZLLL));
        JSONObject jSONObjectBuild = eventJsonBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("social_relation_invoke", jSONObjectBuild, "com.ss.android.ugc.aweme.socialrelation.utils.SRMonitorUtils", "com.ss.android.ugc.aweme.socialrelation.utils.SRMonitorUtils", "mobAction", "(Lcom/ss/android/ugc/aweme/socialrelation/utils/SRMobParam;)V", "0");
    }

    public C194804113f(String dataTag, String action, String scene) {
        Intrinsics.checkNotNullParameter(dataTag, "dataTag");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = dataTag;
        this.LIZIZ = action;
        this.LIZJ = scene;
        this.LIZLLL = SystemClock.elapsedRealtime();
    }
}
