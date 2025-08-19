package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FL7, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FL7 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final C2236461CYn LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1FL7)) {
            return false;
        }
        C1FL7 c1fl7 = (C1FL7) obj;
        return this.LIZ == c1fl7.LIZ && Intrinsics.areEqual(this.LIZIZ, c1fl7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1fl7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1fl7.LIZLLL) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        return (((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnActivityTopicTabLabelEvent(isOnlyHide=");
        sb.append(this.LIZ);
        sb.append(", activityTabId=");
        sb.append(this.LIZIZ);
        sb.append(", resource=");
        sb.append(this.LIZJ);
        sb.append(", callId=");
        sb.append(this.LIZLLL);
        sb.append(", callback=");
        sb.append((Object) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1FL7(boolean z, String activityTabId, C2236461CYn resource, String callId) {
        Intrinsics.checkNotNullParameter(activityTabId, "activityTabId");
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(callId, "callId");
        this.LIZ = z;
        this.LIZIZ = activityTabId;
        this.LIZJ = resource;
        this.LIZLLL = callId;
    }
}
