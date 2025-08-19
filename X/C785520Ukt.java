package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ukt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785520Ukt {

    @SerializedName(Scene.SCENE_SERVICE)
    public Map<String, Map<String, Map<String, List<C0CZB>>>> LIZ;

    public final Map<String, Map<String, Map<String, List<C0CZB>>>> LIZ() {
        return this.LIZ;
    }

    public C785520Ukt() {
        this(new LinkedHashMap());
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SharePlatformModel:%s", this.LIZ);
    }

    public C785520Ukt(Map<String, Map<String, Map<String, List<C0CZB>>>> sceneMap) {
        Intrinsics.checkNotNullParameter(sceneMap, "sceneMap");
        this.LIZ = sceneMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C785520Ukt)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C785520Ukt) obj).LIZ}, new Object[]{this.LIZ});
    }
}
