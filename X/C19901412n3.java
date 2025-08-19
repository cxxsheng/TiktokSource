package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12n3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19901412n3 {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19901412n3) {
            return CheckNpe.checkEqual(((C19901412n3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SmartFollowRedDotServiceImpl$ActionEvent:%s,%s,%s", LIZ());
    }

    public C19901412n3(String action, int i, String event) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = action;
        this.LIZIZ = i;
        this.LIZJ = event;
    }
}
