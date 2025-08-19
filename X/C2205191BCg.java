package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BCg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2205191BCg {
    public final Aweme LIZ;
    public final View LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2205191BCg)) {
            return false;
        }
        C2205191BCg c2205191BCg = (C2205191BCg) obj;
        return Intrinsics.areEqual(this.LIZ, c2205191BCg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2205191BCg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2205191BCg.LIZJ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        View view = this.LIZIZ;
        return ((iHashCode + (view != null ? view.hashCode() : 0)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardClickInfo(model=");
        sb.append(this.LIZ);
        sb.append(", rootView=");
        sb.append(this.LIZIZ);
        sb.append(", cardType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2205191BCg(View view, Aweme aweme, String cardType) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        this.LIZ = aweme;
        this.LIZIZ = view;
        this.LIZJ = cardType;
    }
}
