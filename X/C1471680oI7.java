package X;

import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oI7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471680oI7 implements InterfaceC1471260oHR {
    public final ShelfCardInfo a;
    public final C470430IQc b;

    @Override // X.InterfaceC1471260oHR
    public final Pair<Integer, String> LIZ(String str) {
        return this.a.LIZ(str);
    }

    @Override // X.InterfaceC1471260oHR
    public final String LIZIZ() {
        return this.a.LIZIZ();
    }

    public final String LIZJ(String str) {
        return this.a.LJII(str);
    }

    public final boolean LIZLLL(int i) {
        return this.a.LJJJIL(i);
    }

    public final boolean LJ(int i) {
        return this.a.LJJJJ(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1471680oI7)) {
            return false;
        }
        C1471680oI7 c1471680oI7 = (C1471680oI7) obj;
        return Intrinsics.areEqual(this.a, c1471680oI7.a) && Intrinsics.areEqual(this.b, c1471680oI7.b);
    }

    @Override // X.InterfaceC1471260oHR
    public final long getCardId() {
        return this.a.getCardId();
    }

    @Override // X.InterfaceC1471260oHR
    public final ProductInfo getProductInfo() {
        return this.a.getProductInfo();
    }

    @Override // X.InterfaceC1471260oHR
    public final long getStatus() {
        return this.a.getStatus();
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        C470430IQc c470430IQc = this.b;
        return iHashCode + (c470430IQc == null ? 0 : c470430IQc.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorShelfDisplayCardInfo(shelfCardInfo=");
        sb.append(this.a);
        sb.append(", tradeUnitList=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1471680oI7(ShelfCardInfo shelfCardInfo, C470430IQc c470430IQc) {
        Intrinsics.checkNotNullParameter(shelfCardInfo, "shelfCardInfo");
        this.a = shelfCardInfo;
        this.b = c470430IQc;
    }
}
