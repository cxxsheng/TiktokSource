package X;

import com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xNc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821050xNc {
    public final XrFusionTexturePresenter.TaskType LIZ;
    public final Object LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1821050xNc) {
            return CheckNpe.checkEqual(((C1821050xNc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XrFusionTexturePresenter$TaskInfo:%s,%s", LIZ());
    }

    public C1821050xNc(XrFusionTexturePresenter.TaskType type, Object extra) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = type;
        this.LIZIZ = extra;
    }
}
