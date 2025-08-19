package X;

import com.ss.android.ugc.aweme.smart.EntBillOpenPredictScene;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0URf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776480URf {
    public final EntBillOpenPredictScene LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EntBillOpenPredictRequest:%s", this.LIZ);
    }

    public C776480URf(EntBillOpenPredictScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C776480URf)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C776480URf) obj).LIZ}, new Object[]{this.LIZ});
    }
}
