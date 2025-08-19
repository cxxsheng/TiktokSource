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

/* renamed from: X.0bix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988600bix implements XBaseModel {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C988600bix) {
            return CheckNpe.checkEqual(((C988600bix) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DiamondLifeCycleParams:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
    public final Map<String, Object> convert() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("state", this.LIZ);
        linkedHashMap.put(Scene.SCENE_SERVICE, this.LIZIZ);
        linkedHashMap.put("timestamp", this.LIZJ);
        linkedHashMap.put("source_type", this.LJ);
        linkedHashMap.put("page_type", this.LIZLLL);
        linkedHashMap.put("is_cache", this.LJII);
        linkedHashMap.put("is_preload", this.LJI);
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
        jSONObject.put("is_cache", this.LJII);
        jSONObject.put("is_preload", this.LJI);
        return jSONObject;
    }

    public C988600bix(String state, String scene, String timestamp, String pageType, String sourceType, String refreshType, String isPreload, String isCache) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        Intrinsics.checkNotNullParameter(isPreload, "isPreload");
        Intrinsics.checkNotNullParameter(isCache, "isCache");
        this.LIZ = state;
        this.LIZIZ = scene;
        this.LIZJ = timestamp;
        this.LIZLLL = pageType;
        this.LJ = sourceType;
        this.LJFF = refreshType;
        this.LJI = isPreload;
        this.LJII = isCache;
    }
}
