package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11pp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19663811pp implements InterfaceC673990QPa {
    public final int LIZ;
    public final DetailPageViewItemProps LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19663811pp)) {
            return false;
        }
        C19663811pp c19663811pp = (C19663811pp) obj;
        return this.LIZ == c19663811pp.LIZ && Intrinsics.areEqual(this.LIZIZ, c19663811pp.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        DetailPageViewItemProps detailPageViewItemProps = this.LIZIZ;
        return i + (detailPageViewItemProps == null ? 0 : detailPageViewItemProps.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudienceGameTitleBarPropsV2(style=");
        sb.append(this.LIZ);
        sb.append(", titleBarContentProps=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19663811pp(int i, DetailPageViewItemProps detailPageViewItemProps) {
        this.LIZ = i;
        this.LIZIZ = detailPageViewItemProps;
    }
}
