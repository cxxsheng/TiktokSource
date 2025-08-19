package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublish;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublishState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04tU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1283704tU implements IFlowControlUIPublishState {
    public final String LIZ;
    public final IFlowControlUIPublish LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1283704tU)) {
            return false;
        }
        C1283704tU c1283704tU = (C1283704tU) obj;
        return Intrinsics.areEqual(this.LIZ, c1283704tU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1283704tU.LIZIZ) && this.LIZJ == c1283704tU.LIZJ && this.LIZLLL == c1283704tU.LIZLLL && this.LJ == c1283704tU.LJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        IFlowControlUIPublish iFlowControlUIPublish = this.LIZIZ;
        return ((((((iHashCode + (iFlowControlUIPublish == null ? 0 : iFlowControlUIPublish.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniCustomBottomBarStates(name=");
        sb.append(this.LIZ);
        sb.append(", customView=");
        sb.append(this.LIZIZ);
        sb.append(", shouldShowIMShare=");
        sb.append(this.LIZJ);
        sb.append(", shouldFriendsStoryPublish=");
        sb.append(this.LIZLLL);
        sb.append(", shouldCloseStoryPublish=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublishState
    public final boolean getShouldCloseStoryPublish() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublishState
    public final boolean getShouldFriendsStoryPublish() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublishState
    public final boolean getShouldShowIMShare() {
        return this.LIZJ;
    }

    public static C1283704tU LIZ(C1283704tU c1283704tU, boolean z, boolean z2) {
        String name = c1283704tU.LIZ;
        IFlowControlUIPublish iFlowControlUIPublish = c1283704tU.LIZIZ;
        boolean z3 = c1283704tU.LIZJ;
        c1283704tU.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        return new C1283704tU(name, iFlowControlUIPublish, z3, z, z2);
    }

    public C1283704tU(String name, IFlowControlUIPublish iFlowControlUIPublish, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = iFlowControlUIPublish;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
    }
}
