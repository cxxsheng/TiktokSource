package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Wk6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835990Wk6 extends AbstractC835960Wk3 {
    public final int LIZIZ;

    public C835990Wk6() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C835990Wk6) {
            return CheckNpe.checkEqual(((C835990Wk6) obj).LIZ(), LIZ());
        }
        return false;
    }

    @Override // X.AbstractC835960Wk3
    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorContentStyle$Pic:%s", LIZ());
    }

    public C835990Wk6(int i) {
        super(2);
        this.LIZIZ = 0;
    }
}
