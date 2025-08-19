package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0umz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721460umz extends AbstractC1721480un1 {
    public final int LIZ;

    public C1721460umz() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1721460umz) {
            return CheckNpe.checkEqual(((C1721460umz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CallIcon$Merge:%s", LIZ());
    }

    public C1721460umz(int i) {
        this.LIZ = R.drawable.im_ic_titlebar_video;
    }
}
