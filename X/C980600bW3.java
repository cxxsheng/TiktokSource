package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bW3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980600bW3 {
    public final Activity LIZ;
    public final C994360bsF LIZIZ;
    public final NearbyPageType LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C980600bW3)) {
            return false;
        }
        C980600bW3 c980600bW3 = (C980600bW3) obj;
        return Intrinsics.areEqual(this.LIZ, c980600bW3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c980600bW3.LIZIZ) && this.LIZJ == c980600bW3.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C994360bsF c994360bsF = this.LIZIZ;
        return ((iHashCode + (c994360bsF == null ? 0 : c994360bsF.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyHalfDialogUpdateParam(activity=");
        sb.append(this.LIZ);
        sb.append(", param=");
        sb.append(this.LIZIZ);
        sb.append(", pageType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C980600bW3(Activity activity, C994360bsF c994360bsF, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = activity;
        this.LIZIZ = c994360bsF;
        this.LIZJ = pageType;
    }
}
