package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01JY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01JY {

    @SerializedName("scene_view_map")
    public final Map<String, C1FZS> LIZ;

    public final Map<String, C1FZS> LIZ() {
        return this.LIZ;
    }

    public C01JY() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public C01JY(Map<String, C1FZS> sceneViewMap) {
        Intrinsics.checkNotNullParameter(sceneViewMap, "sceneViewMap");
        this.LIZ = sceneViewMap;
    }
}
