package X;

import com.bytedance.ies.ugc.aweme.evil.lifecycle.Lifecycle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ycO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868650ycO {
    public Lifecycle.State LIZ;
    public final InterfaceC1868700ycT LIZIZ;

    public C1868650ycO(InterfaceC1868700ycT observer, Lifecycle.State initialState) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.LIZIZ = observer;
        this.LIZ = initialState;
    }

    public final void LIZ(InterfaceC1868720ycV interfaceC1868720ycV, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Lifecycle.State targetState = event.getTargetState();
        Lifecycle.State state1 = this.LIZ;
        Intrinsics.checkNotNullParameter(state1, "state1");
        if (targetState != null && targetState.compareTo(state1) < 0) {
            state1 = targetState;
        }
        this.LIZ = state1;
        InterfaceC1868700ycT interfaceC1868700ycT = this.LIZIZ;
        Intrinsics.checkNotNull(interfaceC1868720ycV);
        interfaceC1868700ycT.LIZ(interfaceC1868720ycV, event);
        this.LIZ = targetState;
    }
}
