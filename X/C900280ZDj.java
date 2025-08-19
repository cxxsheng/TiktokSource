package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZDj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900280ZDj {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final void LIZ() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("scene_tag", this.LIZ);
        jSONObject.put("previousSearchFrom", this.LIZIZ);
        jSONObject.put("previousKeyword", this.LIZJ);
        jSONObject.put("currentSearchFrom", this.LIZLLL);
        jSONObject.put("currentKeyword", this.LJ);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_restore", jSONObject, "com.ss.android.ugc.aweme.discover.mob.SearchRestoreEvent", "com.ss.android.ugc.aweme.discover.mob.SearchRestoreEvent", "sendEvent", "()V", "0");
    }

    public C900280ZDj(String sceneTag, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        this.LIZ = sceneTag;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
