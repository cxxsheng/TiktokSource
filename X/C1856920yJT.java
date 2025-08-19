package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yJT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856920yJT implements InterfaceC1856910yJS {
    public final Object LIZ;

    public C1856920yJT() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserAvatarVerifyConfig:%s", this.LIZ);
    }

    public C1856920yJT(int i) {
        this.LIZ = new Object();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1856920yJT)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1856920yJT) obj).LIZ}, new Object[]{this.LIZ});
    }
}
