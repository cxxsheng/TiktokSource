package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11pq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19663911pq implements InterfaceC673990QPa {
    public final int LIZ = 1;
    public final DetailPageViewItemProps LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19663911pq)) {
            return false;
        }
        C19663911pq c19663911pq = (C19663911pq) obj;
        return this.LIZ == c19663911pq.LIZ && Intrinsics.areEqual(this.LIZIZ, c19663911pq.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        DetailPageViewItemProps detailPageViewItemProps = this.LIZIZ;
        return i + (detailPageViewItemProps == null ? 0 : detailPageViewItemProps.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomConvertBarProps(style=");
        sb.append(this.LIZ);
        sb.append(", bottomConvertBarProps=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19663911pq(DetailPageViewItemProps detailPageViewItemProps) {
        this.LIZIZ = detailPageViewItemProps;
    }
}
