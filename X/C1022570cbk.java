package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cbk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022570cbk {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<Integer, C1022560cbj> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1022570cbk)) {
            return false;
        }
        C1022570cbk c1022570cbk = (C1022570cbk) obj;
        return Intrinsics.areEqual(this.LIZ, c1022570cbk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1022570cbk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1022570cbk.LIZJ);
    }

    public final int hashCode() {
        return (((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnreadDotModel(tabId='");
        sb.append(this.LIZ);
        sb.append("', componentId='");
        sb.append(this.LIZIZ);
        sb.append("', groups=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1022570cbk(Map groups) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        this.LIZ = "homepage_notification";
        this.LIZIZ = "message_notice_number";
        this.LIZJ = groups;
    }
}
