package X;

import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0bj1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988640bj1 implements XBaseModel {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C988640bj1) {
            return CheckNpe.checkEqual(((C988640bj1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyLifeCycleParams:%s,%s,%s,%s,%s", LIZ());
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
    public final Map<String, Object> convert() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("state", this.LIZ);
        linkedHashMap.put(Scene.SCENE_SERVICE, this.LIZIZ);
        linkedHashMap.put("timestamp", this.LIZJ);
        linkedHashMap.put("source_type", this.LJ);
        linkedHashMap.put("page_type", this.LIZLLL);
        return linkedHashMap;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("state", this.LIZ);
        jSONObject.put(Scene.SCENE_SERVICE, this.LIZIZ);
        jSONObject.put("timestamp", this.LIZJ);
        jSONObject.put("source_type", this.LJ);
        jSONObject.put("page_type", this.LIZLLL);
        return jSONObject;
    }

    public C988640bj1(String state, String scene, String timestamp, String pageType, String sourceType) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        this.LIZ = state;
        this.LIZIZ = scene;
        this.LIZJ = timestamp;
        this.LIZLLL = pageType;
        this.LJ = sourceType;
    }
}
