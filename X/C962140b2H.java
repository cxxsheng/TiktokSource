package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b2H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962140b2H {
    public final String LIZ = "clickAudioMessage";

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InterruptFormatAudioPlayEvent:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962140b2H)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C962140b2H) obj).LIZ}, new Object[]{this.LIZ});
    }
}
