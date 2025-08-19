package X;

import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977230bQc {
    public final int LIZ;
    public final GuessLikeNode LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C977230bQc) {
            return CheckNpe.checkEqual(((C977230bQc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PrerenderInfo:%s,%s", LIZ());
    }

    public C977230bQc(int i, GuessLikeNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.LIZ = i;
        this.LIZIZ = node;
    }
}
