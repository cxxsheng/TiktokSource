package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967970bBg {
    public final InterfaceC2253451D1w LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C967970bBg) {
            return CheckNpe.checkEqual(((C967970bBg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SocialTabHeaderData:%s,%s", LIZ());
    }

    public C967970bBg(InterfaceC2253451D1w header, String id) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = header;
        this.LIZIZ = id;
    }
}
