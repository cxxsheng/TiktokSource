package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.v2.util.PlayMethod;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13kI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20139113kI {
    public final Aweme LIZ;
    public final int LIZIZ;
    public final PlayMethod LIZJ;
    public float LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20139113kI)) {
            return false;
        }
        C20139113kI c20139113kI = (C20139113kI) obj;
        return Intrinsics.areEqual(this.LIZ, c20139113kI.LIZ) && this.LIZIZ == c20139113kI.LIZIZ && this.LIZJ == c20139113kI.LIZJ && Float.compare(this.LIZLLL, c20139113kI.LIZLLL) == 0;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        return ((((((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + Float.floatToIntBits(this.LIZLLL);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayTimeParam(aweme=");
        sb.append(this.LIZ);
        sb.append(", isRecommend=");
        sb.append(this.LIZIZ);
        sb.append(", playMethod=");
        sb.append(this.LIZJ);
        sb.append(", playSpeed=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20139113kI(Aweme aweme, int i, PlayMethod playMethod, float f) {
        Intrinsics.checkNotNullParameter(playMethod, "playMethod");
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = playMethod;
        this.LIZLLL = f;
    }
}
