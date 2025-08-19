package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19656411od implements InterfaceC19626311jm {
    public final DetailPageViewItemProps LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19656411od) && Intrinsics.areEqual(this.LIZ, ((C19656411od) obj).LIZ);
    }

    public final int hashCode() {
        DetailPageViewItemProps detailPageViewItemProps = this.LIZ;
        if (detailPageViewItemProps == null) {
            return 0;
        }
        return detailPageViewItemProps.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudienceGameDetailCenterPropsState(contentProp=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19656411od(C19656111oa c19656111oa) {
        this.LIZ = c19656111oa;
    }
}
