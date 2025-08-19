package X;

import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ArA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196531ArA {
    public final String LIZ;
    public final EnterMiniMethod LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2196531ArA) {
            return CheckNpe.checkEqual(((C2196531ArA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BaseMusicCardExtensionDialogFragment$EventParams:%s,%s", LIZ());
    }

    public C2196531ArA(String pageName, EnterMiniMethod enterMiniMethod) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(enterMiniMethod, "enterMiniMethod");
        this.LIZ = pageName;
        this.LIZIZ = enterMiniMethod;
    }
}
