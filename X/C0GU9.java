package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0GU9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GU9 extends AbstractC420440GTv {
    public final String LIZ;

    public C0GU9() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcTaskDefaultBizModel:%s", this.LIZ);
    }

    public C0GU9(int i) {
        this.LIZ = "dafault";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GU9)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0GU9) obj).LIZ}, new Object[]{this.LIZ});
    }
}
