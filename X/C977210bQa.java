package X;

import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.locallife.aweme.groupon.guesslike.lynx.GuessLikeLynxCard;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.prerender.PrerenderStatus;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977210bQa {
    public final PrerenderStatus LIZ;
    public final int LIZIZ;
    public final GuessLikeNode LIZJ;
    public final InterfaceC973870bLC LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C977210bQa)) {
            return false;
        }
        C977210bQa c977210bQa = (C977210bQa) obj;
        return this.LIZ == c977210bQa.LIZ && this.LIZIZ == c977210bQa.LIZIZ && Intrinsics.areEqual(this.LIZJ, c977210bQa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c977210bQa.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        InterfaceC973870bLC interfaceC973870bLC = this.LIZLLL;
        return iHashCode + (interfaceC973870bLC == null ? 0 : interfaceC973870bLC.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrerenderResult(status=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", node=");
        sb.append(this.LIZJ);
        sb.append(", view=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C977210bQa(PrerenderStatus status, int i, GuessLikeNode node, GuessLikeLynxCard guessLikeLynxCard) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(node, "node");
        this.LIZ = status;
        this.LIZIZ = i;
        this.LIZJ = node;
        this.LIZLLL = guessLikeLynxCard;
    }
}
