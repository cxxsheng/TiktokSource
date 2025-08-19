package X;

import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OEC, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OEC {
    public final AnnieXLynxView LIZ;
    public final AnnieXLynxModel LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0OEC) {
            return CheckNpe.checkEqual(((C0OEC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GeneratedViewResult:%s,%s", LIZ());
    }

    public C0OEC(AnnieXLynxView annieXView, AnnieXLynxModel model) {
        Intrinsics.checkNotNullParameter(annieXView, "annieXView");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = annieXView;
        this.LIZIZ = model;
    }
}
