package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01IH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01IH {

    @SerializedName("schema")
    public final String LIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final Map<String, Object> LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, Object> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01IH) {
            return CheckNpe.checkEqual(((C01IH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MallTeachPopupWindowConfig:%s,%s,%s", LIZ());
    }

    public final Map<String, Object> LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C01IH() {
        this("", new LinkedHashMap(), new LinkedHashMap());
    }

    public C01IH(String schema, Map<String, Object> scene, Map<String, Object> extra) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = schema;
        this.LIZIZ = scene;
        this.LIZJ = extra;
    }
}
