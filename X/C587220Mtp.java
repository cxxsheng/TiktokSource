package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mtp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587220Mtp {
    public final C583840MoN LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MallHostModel:%s", this.LIZ);
    }

    public C587220Mtp(C583840MoN screenModel) {
        Intrinsics.checkNotNullParameter(screenModel, "screenModel");
        this.LIZ = screenModel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C587220Mtp)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C587220Mtp) obj).LIZ}, new Object[]{this.LIZ});
    }
}
