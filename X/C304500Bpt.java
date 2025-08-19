package X;

import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bpt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C304500Bpt {
    public final LinkWindowLayoutConfig LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C304500Bpt) {
            return CheckNpe.checkEqual(((C304500Bpt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GetLayoutConfigResponse:%s,%s", LIZ());
    }

    public C304500Bpt(LinkWindowLayoutConfig layoutConfig, String step) {
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZ = layoutConfig;
        this.LIZIZ = step;
    }
}
