package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Wk5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835980Wk5 extends AbstractC835960Wk3 {
    public final int LIZIZ;

    public C835980Wk5() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C835980Wk5) {
            return CheckNpe.checkEqual(((C835980Wk5) obj).LIZ(), LIZ());
        }
        return false;
    }

    @Override // X.AbstractC835960Wk3
    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorContentStyle$Normal:%s", LIZ());
    }

    public C835980Wk5(int i) {
        super(0);
        this.LIZIZ = 0;
    }
}
