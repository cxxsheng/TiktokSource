package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8336037j {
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
        if (obj instanceof C8336037j) {
            return CheckNpe.checkEqual(((C8336037j) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SmartVirtualPreloadServiceImpl$ActionEvent:%s,%s,%s", LIZ());
    }

    public C8336037j(String action, int i, String event) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = action;
        this.LIZIZ = i;
        this.LIZJ = event;
    }
}
