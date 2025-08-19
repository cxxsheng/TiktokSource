package X;

import android.content.Context;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.live_impl.GamePromoteRoomController;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.livesdkapi.room.controller.AbsLiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.state.UserState;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19699911ve extends AbsLiveRoomControllerProvider {
    public static final C19699911ve LIZIZ = new C19699911ve();
    public static String LIZJ = "";
    public static String LIZLLL = "";
    public static ILiveRoomControllerProvider.ProviderSource LJ = ILiveRoomControllerProvider.ProviderSource.DEFAULT;

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public final String businessType() {
        return "GamePromoteRoomControllerProvider";
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.AbsLiveRoomControllerProvider, X.InterfaceC1461290o1M, com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public final InterfaceC1447630nfK getStartLivePreviewController() {
        return new InterfaceC1447630nfK() { // from class: X.19HA
            @Override // X.InterfaceC1447630nfK
            public final void LIZ(C2344331Giy handler) {
                Intrinsics.checkNotNullParameter(handler, "handler");
            }

            @Override // X.InterfaceC1447630nfK
            public final void LIZIZ(UserState userState) {
                Intrinsics.checkNotNullParameter(userState, "userState");
            }

            @Override // X.InterfaceC1447630nfK
            public final void onContextAttached(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1447630nfK
            public final void onCreate() {
            }

            @Override // X.InterfaceC1447630nfK
            public final void onDestroy() {
            }

            @Override // X.InterfaceC1447630nfK
            public final void onDestroyView() {
            }

            @Override // X.InterfaceC1447630nfK
            public final void onStart() {
            }

            @Override // X.InterfaceC1447630nfK
            public final void onStop() {
            }

            @Override // X.InterfaceC1447630nfK
            public final void onViewCreated() {
            }
        };
    }

    @Deprecated(message = "勿用单例方式获取 controller")
    public final ILiveRoomController LJFF() {
        return super.getController(LIZJ, LIZLLL, LJ);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.AbsLiveRoomControllerProvider
    public final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        GameCPLogger.LIZJ("DefaultLiveRoomController", msg);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public final void substituteClearLiveRoomController(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        substituteClearLiveRoomController(roomId, uniqueKey, ILiveRoomControllerProvider.ProviderSource.DEFAULT);
    }

    public final ILiveRoomController LJI(String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        return super.getController(roomId, uniqueKey, source);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.AbsLiveRoomControllerProvider
    public final GamePromoteRoomController LIZ(String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource from) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(from, "from");
        LIZJ = roomId;
        if (UtilsKt.LIZIZ(uniqueKey)) {
            LIZLLL = uniqueKey;
            RoomContext.g1.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(roomId, uniqueKey, "DEFAULT");
            if (roomContextLIZIZ != null) {
                roomContextLIZIZ.l = uniqueKey;
            }
        }
        LJ = from;
        return new GamePromoteRoomController(roomId, LIZLLL, from);
    }
}
