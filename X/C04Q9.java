package X;

import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.LiveSessionState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Q9, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04Q9 {
    public static LiveSessionState LIZ(ContainerLifecycle containerLifecycle) {
        Intrinsics.checkNotNullParameter(containerLifecycle, "containerLifecycle");
        LiveSessionState liveSessionState = LiveSessionState.SESSION_CONTAINER_STATE_CHANGED;
        liveSessionState.setContainerLifecycle(containerLifecycle);
        return liveSessionState;
    }
}
