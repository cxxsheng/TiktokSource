package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b2K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962170b2K {
    public final int LIZ;

    public C962170b2K() {
        this((Object) null);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962170b2K) {
            return CheckNpe.checkEqual(((C962170b2K) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameDeveloperStyle:%s", LIZ());
    }

    public /* synthetic */ C962170b2K(Object obj) {
        this(R.color.__res_0x7f060ce7);
    }

    public C962170b2K(int i) {
        this.LIZ = i;
    }
}
