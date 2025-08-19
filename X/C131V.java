package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.131V, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C131V {
    public final SmartSceneConfig LIZ;
    public SmartInputData LIZIZ;
    public JSONObject LIZJ;
    public int LIZLLL;
    public int LJ;
    public final JSONObject LJFF;
    public long LJI;
    public long LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public final String LJIIJJI;

    public final String toString() {
        return super.toString();
    }

    public C131V(SmartSceneConfig sceneConfig, SmartInputData input, JSONObject json) {
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = sceneConfig;
        this.LIZIZ = input;
        this.LIZJ = json;
        this.LIZLLL = sceneConfig.getRealTriggerType();
        this.LJ = sceneConfig.nextRealCnt;
        JSONObject jSONObjectOptJSONObject = this.LIZJ.optJSONObject("ext_data");
        this.LJFF = jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
        C19961712wm.LIZIZ.getClass();
        this.LJI = C19961712wm.LJ;
        this.LJII = MLConstants.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ml#");
        sb.append(sceneConfig.getScene());
        this.LJIIJJI = StringBuilderCache.release(sb);
    }
}
