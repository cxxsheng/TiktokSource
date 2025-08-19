package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FKr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309301FKr {
    public final String LIZ;
    public final C2301631EwI LIZIZ;
    public final String LIZJ;
    public final InterfaceC2210841BXz LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2309301FKr)) {
            return false;
        }
        C2309301FKr c2309301FKr = (C2309301FKr) obj;
        return Intrinsics.areEqual(this.LIZ, c2309301FKr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2309301FKr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2309301FKr.LIZJ) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.LIZLLL, c2309301FKr.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31 * 31;
        InterfaceC2210841BXz interfaceC2210841BXz = this.LIZLLL;
        return iHashCode + (interfaceC2210841BXz != null ? interfaceC2210841BXz.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnActivityTopicTabBarEvent(activityTabId=");
        sb.append(this.LIZ);
        sb.append(", resource=");
        sb.append(this.LIZIZ);
        sb.append(", callId=");
        sb.append(this.LIZJ);
        sb.append(", updateResultCallback=");
        sb.append((Object) null);
        sb.append(", showLottieCallback=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2309301FKr(String activityTabId, C2301631EwI resource) {
        Intrinsics.checkNotNullParameter(activityTabId, "activityTabId");
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.LIZ = activityTabId;
        this.LIZIZ = resource;
        this.LIZJ = "ActivityTopicTitle";
        this.LIZLLL = null;
    }
}
