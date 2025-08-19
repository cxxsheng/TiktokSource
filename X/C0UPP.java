package X;

import com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UPP, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UPP {
    public final int LIZ;
    public final BaseComponentView.Type LIZIZ;
    public final int LIZJ;
    public int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UPP) {
            return CheckNpe.checkEqual(((C0UPP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BaseComponentView$MockHeightInfo:%s,%s,%s,%s", LIZ());
    }

    public C0UPP(int i, BaseComponentView.Type type, int i2, int i3) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = i;
        this.LIZIZ = type;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
