package X;

import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oGk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1470830oGk implements InterfaceC1471260oHR {
    public final ShelfCardInfo a;
    public final C1470010oFQ b;

    @Override // X.InterfaceC1471260oHR
    public final Pair<Integer, String> LIZ(String str) {
        return this.a.LIZ(str);
    }

    @Override // X.InterfaceC1471260oHR
    public final String LIZIZ() {
        return this.a.LIZIZ();
    }

    public final String LIZJ(String str) {
        return this.a.LJIIIZ(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1470830oGk)) {
            return false;
        }
        C1470830oGk c1470830oGk = (C1470830oGk) obj;
        return Intrinsics.areEqual(this.a, c1470830oGk.a) && Intrinsics.areEqual(this.b, c1470830oGk.b);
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
        C1470010oFQ c1470010oFQ = this.b;
        return iHashCode + (c1470010oFQ == null ? 0 : c1470010oFQ.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudienceShelfDisplayCardInfo(shelfCardInfo=");
        sb.append(this.a);
        sb.append(", shelfCardSupplementInfo=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1470830oGk(ShelfCardInfo shelfCardInfo, C1470010oFQ c1470010oFQ) {
        Intrinsics.checkNotNullParameter(shelfCardInfo, "shelfCardInfo");
        this.a = shelfCardInfo;
        this.b = c1470010oFQ;
    }
}
