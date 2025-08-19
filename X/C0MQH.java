package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MQH, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MQH implements C0MQI {
    public final String LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0MQH) {
            return CheckNpe.checkEqual(((C0MQH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TitleRightButtonStyle:%s,%s", LIZ());
    }

    public C0MQH(String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = z;
    }
}
