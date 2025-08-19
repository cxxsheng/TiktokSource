package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0EwJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384920EwJ extends AbstractC384930EwK {
    public final String LIZ = "竞拍还有10s结束，抓紧出价";

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PopCardEffect$Toast:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C384920EwJ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C384920EwJ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
