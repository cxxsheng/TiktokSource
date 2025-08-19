package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Wk8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836010Wk8 extends AbstractC835960Wk3 {
    public final String LIZIZ;

    public C836010Wk8() {
        this(0);
    }

    @Override // X.AbstractC835960Wk3
    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorContentStyle$Gray:%s", this.LIZIZ);
    }

    public C836010Wk8(int i) {
        super(1);
        this.LIZIZ = "#C4C4C4";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C836010Wk8)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C836010Wk8) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
