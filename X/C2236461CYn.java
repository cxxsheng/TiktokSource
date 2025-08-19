package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTabLabelUiRes;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CYn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236461CYn {
    public final boolean LIZ;
    public final ActivityTabLabelUiRes LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2236461CYn)) {
            return false;
        }
        C2236461CYn c2236461CYn = (C2236461CYn) obj;
        return this.LIZ == c2236461CYn.LIZ && Intrinsics.areEqual(this.LIZIZ, c2236461CYn.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        ActivityTabLabelUiRes activityTabLabelUiRes = this.LIZIZ;
        return i + (activityTabLabelUiRes == null ? 0 : activityTabLabelUiRes.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityTopicTabLabelResource(isShow=");
        sb.append(this.LIZ);
        sb.append(", labelUiRes=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2236461CYn(boolean z, ActivityTabLabelUiRes activityTabLabelUiRes) {
        this.LIZ = z;
        this.LIZIZ = activityTabLabelUiRes;
    }
}
