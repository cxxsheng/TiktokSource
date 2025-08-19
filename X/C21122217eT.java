package X;

import com.bytedance.android.live.revenue.platform.container.api.CenterServiceType;
import com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17eT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21122217eT {
    public static final /* synthetic */ C21122217eT LIZ = new C21122217eT();
    public static final Set<NotifyServiceCenterStateRequest.State> LIZIZ;
    public static final Set<NotifyServiceCenterStateRequest.State> LIZJ;

    static {
        NotifyServiceCenterStateRequest.State state = NotifyServiceCenterStateRequest.State.SCRIPTS_LOADED;
        LIZIZ = SetsKt__SetsJVMKt.setOf(state);
        LIZJ = SetsKt__SetsKt.setOf((Object[]) new NotifyServiceCenterStateRequest.State[]{NotifyServiceCenterStateRequest.State.STARTED, state});
    }

    public static Set LIZ(CenterServiceType centerServiceType) {
        Intrinsics.checkNotNullParameter(centerServiceType, "centerServiceType");
        int i = C21094817a3.LIZ[centerServiceType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return SetsKt__SetsKt.setOf((Object[]) new NotifyServiceCenterStateRequest.State[]{NotifyServiceCenterStateRequest.State.STOPPED, NotifyServiceCenterStateRequest.State.PRE_STARTED, NotifyServiceCenterStateRequest.State.STARTED, NotifyServiceCenterStateRequest.State.SCRIPTS_LOADED});
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return SetsKt__SetsKt.setOf((Object[]) new NotifyServiceCenterStateRequest.State[]{NotifyServiceCenterStateRequest.State.PRE_STARTED, NotifyServiceCenterStateRequest.State.STARTED, NotifyServiceCenterStateRequest.State.SCRIPTS_LOADED});
            }
            return LIZIZ;
        }
        return LIZJ;
    }
}
