package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17x6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21237717x6 extends AbstractC21237917x8 {
    public final C2479009gn LIZ;
    public final C2518909nE LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21237717x6) {
            return CheckNpe.checkEqual(((C21237717x6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IAnchorState$CreatingState:%s,%s", LIZ());
    }

    public C21237717x6(C2518909nE inviteItem, C2479009gn c2479009gn) {
        Intrinsics.checkNotNullParameter(c2479009gn, "switch");
        Intrinsics.checkNotNullParameter(inviteItem, "inviteItem");
        this.LIZ = c2479009gn;
        this.LIZIZ = inviteItem;
    }
}
