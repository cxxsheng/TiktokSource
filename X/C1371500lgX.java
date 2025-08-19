package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lgX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371500lgX implements InterfaceC1371260lg9 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextContent:%s", this.LIZ);
    }

    public C1371500lgX(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1371500lgX)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1371500lgX) obj).LIZ}, new Object[]{this.LIZ});
    }
}
