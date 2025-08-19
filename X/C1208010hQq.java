package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0hQq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208010hQq {
    public final boolean LIZ;
    public final int LIZIZ;

    public C1208010hQq() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1208010hQq) {
            return CheckNpe.checkEqual(((C1208010hQq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiPopupUIStyle:%s,%s", LIZ());
    }

    public /* synthetic */ C1208010hQq(int i) {
        this(false, R.color.__res_0x7f060004);
    }

    public C1208010hQq(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
