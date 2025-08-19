package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.model.MixItemMoveResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.090P, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C090P {
    public final MixItemMoveResponse LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C090P)) {
            return false;
        }
        C090P c090p = (C090P) obj;
        return Intrinsics.areEqual(this.LIZ, c090p.LIZ) && Intrinsics.areEqual(this.LIZIZ, c090p.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c090p.LIZJ) && this.LIZLLL == c090p.LIZLLL && this.LJ == c090p.LJ;
    }

    public final int hashCode() {
        MixItemMoveResponse mixItemMoveResponse = this.LIZ;
        return ((((((((mixItemMoveResponse == null ? 0 : mixItemMoveResponse.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResponseData(response=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", itemId=");
        sb.append(this.LIZJ);
        sb.append(", type=");
        sb.append(this.LIZLLL);
        sb.append(", isSuccess=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C090P(MixItemMoveResponse mixItemMoveResponse, Aweme aweme, String itemId, int i, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.LIZ = mixItemMoveResponse;
        this.LIZIZ = aweme;
        this.LIZJ = itemId;
        this.LIZLLL = i;
        this.LJ = z;
    }
}
