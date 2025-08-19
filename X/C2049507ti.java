package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2049507ti {
    public final String LIZ;
    public final AwemeRawAd LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2049507ti)) {
            return false;
        }
        C2049507ti c2049507ti = (C2049507ti) obj;
        return Intrinsics.areEqual(this.LIZ, c2049507ti.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2049507ti.LIZIZ) && this.LIZJ == c2049507ti.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        AwemeRawAd awemeRawAd = this.LIZIZ;
        return ((iHashCode + (awemeRawAd == null ? 0 : awemeRawAd.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenSlideLiveRoomEvent(productId=");
        sb.append(this.LIZ);
        sb.append(", rawAd=");
        sb.append(this.LIZIZ);
        sb.append(", fromIconClick=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2049507ti(AwemeRawAd awemeRawAd, String productId, boolean z) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.LIZ = productId;
        this.LIZIZ = awemeRawAd;
        this.LIZJ = z;
    }
}
