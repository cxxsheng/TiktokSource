package X;

import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublishAction;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04lS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1233904lS implements IFlowControlUIPublishAction {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1233904lS) {
            return CheckNpe.checkEqual(((C1233904lS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniCustomBottomBarActions:%s,%s,%s", LIZ());
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublishAction
    public final Function0<Unit> getOnCloseFriendPublishStoryClick() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublishAction
    public final Function0<Unit> getOnFriendPublishStoryClick() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublishAction
    public final Function0<Unit> getOnShareImClick() {
        return this.LIZ;
    }

    public C1233904lS(Function0<Unit> onShareImClick, Function0<Unit> onFriendPublishStoryClick, Function0<Unit> onCloseFriendPublishStoryClick) {
        Intrinsics.checkNotNullParameter(onShareImClick, "onShareImClick");
        Intrinsics.checkNotNullParameter(onFriendPublishStoryClick, "onFriendPublishStoryClick");
        Intrinsics.checkNotNullParameter(onCloseFriendPublishStoryClick, "onCloseFriendPublishStoryClick");
        this.LIZ = onShareImClick;
        this.LIZIZ = onFriendPublishStoryClick;
        this.LIZJ = onCloseFriendPublishStoryClick;
    }
}
