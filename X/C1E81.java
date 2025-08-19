package X;

import android.util.Log;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.room.LiveRoomProvider;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E81, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E81 extends ECEventV3 {
    public C1E81() {
        super("ec_controller_invoke");
    }

    @Override // com.bytedance.android.livesdk.livecommerce.event.ECEventV3
    public final void LJII() {
        LIZLLL("c_current_room_id", ControllerCenter.LIZJ);
        LiveRoomProvider liveRoomProvider = LiveRoomProvider.INSTANCE;
        LIZLLL("c_cache_snapshot", liveRoomProvider.cacheSnapshot());
        LIZLLL("c_provider_snapshot", liveRoomProvider.providerSnapshot());
        LIZLLL("c_process_snapshot", liveRoomProvider.processSnapshot());
        LIZLLL("c_invoke_stack", Log.getStackTraceString(new Throwable()));
        super.LJII();
    }

    public final void LJIIJ(String what) {
        Intrinsics.checkNotNullParameter(what, "what");
        LIZLLL("c_what", what);
    }
}
