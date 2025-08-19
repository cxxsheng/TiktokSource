package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Ad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C586002Ad {

    @SerializedName("scene_config")
    public final Map<String, C587702Au[]> LIZ;

    public final Map<String, C587702Au[]> LIZ() {
        return this.LIZ;
    }

    public C586002Ad() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContentScoreSceneEvaluatorConfigData:%s", this.LIZ);
    }

    public C586002Ad(Map<String, C587702Au[]> sceneConfig) {
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        this.LIZ = sceneConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C586002Ad)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C586002Ad) obj).LIZ}, new Object[]{this.LIZ});
    }
}
