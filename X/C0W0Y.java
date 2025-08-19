package X;

import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W0Y, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W0Y {
    public final String LIZ;
    public final CommonItemView LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0W0Y)) {
            return false;
        }
        C0W0Y c0w0y = (C0W0Y) obj;
        return Intrinsics.areEqual(this.LIZ, c0w0y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0w0y.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        CommonItemView commonItemView = this.LIZIZ;
        return iHashCode + (commonItemView == null ? 0 : commonItemView.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivacyItemRegisterStruct(type=");
        sb.append(this.LIZ);
        sb.append(", itemView=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0W0Y(CommonItemView commonItemView, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = commonItemView;
    }
}
