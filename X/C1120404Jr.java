package X;

import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.LiveRoomNewState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Jr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1120404Jr {
    public static LiveRoomNewState LIZ(ContainerLifecycle containerLifecycle) {
        Intrinsics.checkNotNullParameter(containerLifecycle, "containerLifecycle");
        LiveRoomNewState liveRoomNewState = LiveRoomNewState.ROOM_CONTAINER_STATE_CHANGED;
        liveRoomNewState.setContainerLifecycle(containerLifecycle);
        return liveRoomNewState;
    }

    public static LiveRoomNewState LIZIZ(ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(containerLifecycle, "containerLifecycle");
        LiveRoomNewState liveRoomNewState = LiveRoomNewState.ROOM_CONTAINER_STATE_CHANGED;
        liveRoomNewState.setContainerLifecycle(containerLifecycle);
        liveRoomNewState.setExtraContainerData(c1128804Mx);
        return liveRoomNewState;
    }
}
