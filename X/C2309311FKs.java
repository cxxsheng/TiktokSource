package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309311FKs {
    public final String LIZ;
    public final C2309261FKn LIZIZ;
    public final String LIZJ;
    public final InterfaceC2309271FKo LIZLLL;
    public final InterfaceC1005100c9Z LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2309311FKs)) {
            return false;
        }
        C2309311FKs c2309311FKs = (C2309311FKs) obj;
        return Intrinsics.areEqual(this.LIZ, c2309311FKs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2309311FKs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2309311FKs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2309311FKs.LIZLLL) && Intrinsics.areEqual(this.LJ, c2309311FKs.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        InterfaceC2309271FKo interfaceC2309271FKo = this.LIZLLL;
        int iHashCode2 = (iHashCode + (interfaceC2309271FKo == null ? 0 : interfaceC2309271FKo.hashCode())) * 31;
        InterfaceC1005100c9Z interfaceC1005100c9Z = this.LJ;
        return iHashCode2 + (interfaceC1005100c9Z != null ? interfaceC1005100c9Z.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnActivityTopicTabBubbleEvent(activityTabId=");
        sb.append(this.LIZ);
        sb.append(", resource=");
        sb.append(this.LIZIZ);
        sb.append(", callId=");
        sb.append(this.LIZJ);
        sb.append(", callBack=");
        sb.append(this.LIZLLL);
        sb.append(", bubbleListener=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2309311FKs(String activityTabId, C2309261FKn resource, String callId, InterfaceC2309271FKo interfaceC2309271FKo, InterfaceC1005100c9Z interfaceC1005100c9Z) {
        Intrinsics.checkNotNullParameter(activityTabId, "activityTabId");
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(callId, "callId");
        this.LIZ = activityTabId;
        this.LIZIZ = resource;
        this.LIZJ = callId;
        this.LIZLLL = interfaceC2309271FKo;
        this.LJ = interfaceC1005100c9Z;
    }
}
