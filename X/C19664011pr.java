package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11pr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19664011pr implements InterfaceC673990QPa {
    public final int LIZ = 1;
    public final DetailPageViewItemProps LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19664011pr)) {
            return false;
        }
        C19664011pr c19664011pr = (C19664011pr) obj;
        return this.LIZ == c19664011pr.LIZ && Intrinsics.areEqual(this.LIZIZ, c19664011pr.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        DetailPageViewItemProps detailPageViewItemProps = this.LIZIZ;
        return i + (detailPageViewItemProps == null ? 0 : detailPageViewItemProps.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomFloatingProps(style=");
        sb.append(this.LIZ);
        sb.append(", bottomFloatingProps=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19664011pr(DetailPageViewItemProps detailPageViewItemProps) {
        this.LIZIZ = detailPageViewItemProps;
    }
}
