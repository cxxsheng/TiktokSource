package X;

import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleMessage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594960NFb {
    public final MallBubbleMessage LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C594960NFb) {
            return CheckNpe.checkEqual(((C594960NFb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BubbleShowInfo:%s,%s", LIZ());
    }

    public C594960NFb(MallBubbleMessage message, long j) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
        this.LIZIZ = j;
    }
}
