package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vrq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815310Vrq {
    public final String LIZ;
    public final int LIZIZ;
    public final Aweme LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C815310Vrq)) {
            return false;
        }
        C815310Vrq c815310Vrq = (C815310Vrq) obj;
        return Intrinsics.areEqual(this.LIZ, c815310Vrq.LIZ) && this.LIZIZ == c815310Vrq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c815310Vrq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c815310Vrq.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        Aweme aweme = this.LIZJ;
        return ((iHashCode + (aweme != null ? aweme.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StartListenAwemeParam(eventType=");
        sb.append(this.LIZ);
        sb.append(", listenMode=");
        sb.append(this.LIZIZ);
        sb.append(", shareAweme=");
        sb.append(this.LIZJ);
        sb.append(", enterMethod=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C815310Vrq(String str, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = str;
        this.LIZIZ = 0;
        this.LIZJ = null;
        this.LIZLLL = enterMethod;
    }
}
