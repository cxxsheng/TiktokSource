package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IQV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IQV {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZ;

    @SerializedName("threshold")
    public float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IQV) {
            return CheckNpe.checkEqual(((C0IQV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ServerChooseUnConsumedFeedConfigData:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public C0IQV() {
        this("unconsumed_server", -3.4028235E38f);
    }

    public C0IQV(String scene, float f) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = f;
    }
}
