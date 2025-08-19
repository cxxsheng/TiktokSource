package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01i3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C448401i3 {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZ;

    @SerializedName("weights")
    public Integer[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C448401i3)) {
            return false;
        }
        C448401i3 c448401i3 = (C448401i3) obj;
        return Intrinsics.areEqual(this.LIZ, c448401i3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c448401i3.LIZIZ);
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + Arrays.hashCode(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoldenHouseContentEvaluateConfigExpData(scene=");
        sb.append(this.LIZ);
        sb.append(", weights=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer[] LIZIZ() {
        return this.LIZIZ;
    }

    public C448401i3() {
        this("golden_house", new Integer[]{0, 0, 1});
    }

    public C448401i3(String scene, Integer[] weights) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(weights, "weights");
        this.LIZ = scene;
        this.LIZIZ = weights;
    }
}
