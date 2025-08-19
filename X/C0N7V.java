package X;

import com.bytedance.android.shopping.api.mall.categorytab.ability.EnterPageType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N7V, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N7V {
    public final String LIZ;
    public final EnterPageType LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0N7V)) {
            return false;
        }
        C0N7V c0n7v = (C0N7V) obj;
        return Intrinsics.areEqual(this.LIZ, c0n7v.LIZ) && this.LIZIZ == c0n7v.LIZIZ && this.LIZJ == c0n7v.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        EnterPageType enterPageType = this.LIZIZ;
        return ((iHashCode + (enterPageType == null ? 0 : enterPageType.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectedTabInfo(tabId=");
        sb.append(this.LIZ);
        sb.append(", enterPageType=");
        sb.append(this.LIZIZ);
        sb.append(", forceRefresh=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0N7V(EnterPageType enterPageType, String tabId, boolean z) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZ = tabId;
        this.LIZIZ = enterPageType;
        this.LIZJ = z;
    }
}
