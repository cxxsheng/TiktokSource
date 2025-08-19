package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ucp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780520Ucp implements InterfaceC780500Ucn {
    public final int LIZ = R.string.__res_0x7f111449;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C780520Ucp) {
            return CheckNpe.checkEqual(((C780520Ucp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonTitleViewItem:%s", LIZ());
    }
}
