package X;

import com.bytedance.locallife.dito.host.ui.LoadingMode;
import com.bytedance.locallife.dito.host.ui.SkinMode;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ztE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917530ztE {
    public final LoadingMode LIZ;
    public final SkinMode LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1917530ztE) {
            return CheckNpe.checkEqual(((C1917530ztE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoadingOptions:%s,%s", LIZ());
    }

    public C1917530ztE(LoadingMode mode, SkinMode skinMode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(skinMode, "skinMode");
        this.LIZ = mode;
        this.LIZIZ = skinMode;
    }
}
