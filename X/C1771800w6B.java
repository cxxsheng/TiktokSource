package X;

import com.bytedance.alligator.tools.now.camera.viewmodel.LandingState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w6B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771800w6B {
    public LandingState LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobData:%s", this.LIZ);
    }

    public C1771800w6B(LandingState landingState) {
        Intrinsics.checkNotNullParameter(landingState, "landingState");
        this.LIZ = landingState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1771800w6B)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1771800w6B) obj).LIZ}, new Object[]{this.LIZ});
    }
}
