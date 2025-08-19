package X;

import com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17em, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21124117em {
    public final InterfaceC21124217en LIZ;
    public final NotifyServiceCenterStateRequest.State LIZIZ;

    public C21124117em() {
        this(0);
    }

    public /* synthetic */ C21124117em(int i) {
        this(null, NotifyServiceCenterStateRequest.State.STOPPED);
    }

    public C21124117em(InterfaceC21124217en interfaceC21124217en, NotifyServiceCenterStateRequest.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = interfaceC21124217en;
        this.LIZIZ = state;
    }
}
