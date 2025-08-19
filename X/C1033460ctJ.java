package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ctJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033460ctJ implements InterfaceC1033450ctI {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CFItemSectionTitle:%s", this.LIZ);
    }

    public C1033460ctJ(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1033460ctJ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1033460ctJ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
