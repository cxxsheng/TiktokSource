package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n8u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1427530n8u {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public C1427530n8u() {
        this(null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1427530n8u) {
            return CheckNpe.checkEqual(((C1427530n8u) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerDialogPageStatus:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1427530n8u(String str, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) == 0 ? null : "", 0L);
    }

    public C1427530n8u(String tabKey, String secondaryTabKey, long j) {
        Intrinsics.checkNotNullParameter(tabKey, "tabKey");
        Intrinsics.checkNotNullParameter(secondaryTabKey, "secondaryTabKey");
        this.LIZ = tabKey;
        this.LIZIZ = secondaryTabKey;
        this.LIZJ = j;
    }
}
