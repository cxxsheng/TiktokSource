package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qY2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558430qY2 {
    public final Fragment LIZ;
    public final C1567870qnG LIZIZ;
    public final InterfaceC21510018zv LIZJ;
    public final Aweme LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1558430qY2)) {
            return false;
        }
        C1558430qY2 c1558430qY2 = (C1558430qY2) obj;
        return Intrinsics.areEqual(this.LIZ, c1558430qY2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1558430qY2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1558430qY2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1558430qY2.LIZLLL);
    }

    public final int hashCode() {
        Fragment fragment = this.LIZ;
        int iHashCode = (((fragment == null ? 0 : fragment.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        InterfaceC21510018zv interfaceC21510018zv = this.LIZJ;
        int iHashCode2 = (iHashCode + (interfaceC21510018zv == null ? 0 : interfaceC21510018zv.hashCode())) * 31;
        Aweme aweme = this.LIZLLL;
        return iHashCode2 + (aweme != null ? aweme.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LokiCardBridgeData(feedItemFragment=");
        sb.append(this.LIZ);
        sb.append(", bridgeHelper=");
        sb.append(this.LIZIZ);
        sb.append(", lokiComponent=");
        sb.append(this.LIZJ);
        sb.append(", aweme=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1558430qY2(Fragment fragment, C1567870qnG bridgeHelper, InterfaceC21510018zv interfaceC21510018zv, Aweme aweme) {
        Intrinsics.checkNotNullParameter(bridgeHelper, "bridgeHelper");
        this.LIZ = fragment;
        this.LIZIZ = bridgeHelper;
        this.LIZJ = interfaceC21510018zv;
        this.LIZLLL = aweme;
    }
}
