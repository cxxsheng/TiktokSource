package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.ActivityTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z4Z, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z4Z {
    public final ActivityTag LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0Z4Z) && Intrinsics.areEqual(this.LIZ, ((C0Z4Z) obj).LIZ);
    }

    public final int hashCode() {
        ActivityTag activityTag = this.LIZ;
        if (activityTag == null) {
            return 0;
        }
        return activityTag.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchTabActivityTagEvent(activityTag=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0Z4Z(ActivityTag activityTag) {
        this.LIZ = activityTag;
    }
}
