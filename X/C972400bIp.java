package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bIp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972400bIp {
    public final RefreshScene LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C972400bIp) {
            return CheckNpe.checkEqual(((C972400bIp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TriggerSceneEvent:%s,%s", LIZ());
    }

    public C972400bIp(RefreshScene scene, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = z;
    }
}
