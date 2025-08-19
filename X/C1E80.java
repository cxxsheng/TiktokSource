package X;

import android.content.Context;
import com.bytedance.android.ec.adapter.api.state.ECUserState;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.LiveRoomProvider;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealStartLiveController;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.state.UserState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E80, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E80 implements ILiveMergeRoomControllerProvider, InterfaceC2280511E7y<ILiveRoomController, InterfaceC1447630nfK> {
    public static final C1E80 LIZ = new C1E80();

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public final String businessType() {
        return "LiveRoomProviderV2";
    }

    @Override // X.InterfaceC2280511E7y
    public final InterfaceC1447630nfK LIZ() {
        final RealStartLiveController realStartLiveController = new RealStartLiveController();
        return new InterfaceC1447630nfK(realStartLiveController) { // from class: X.1Gj5
            public final InterfaceC2344421Gj7 LIZ;

            @Override // X.InterfaceC1447630nfK
            public final void onCreate() {
                this.LIZ.onCreate();
            }

            @Override // X.InterfaceC1447630nfK
            public final void onDestroy() {
                this.LIZ.onDestroy();
            }

            @Override // X.InterfaceC1447630nfK
            public final void onDestroyView() {
                this.LIZ.onDestroyView();
            }

            @Override // X.InterfaceC1447630nfK
            public final void onStart() {
                this.LIZ.onStart();
            }

            @Override // X.InterfaceC1447630nfK
            public final void onStop() {
                this.LIZ.onStop();
            }

            @Override // X.InterfaceC1447630nfK
            public final void onViewCreated() {
                this.LIZ.onViewCreated();
            }

            {
                Intrinsics.checkNotNullParameter(realStartLiveController, "controller");
                this.LIZ = realStartLiveController;
            }

            @Override // X.InterfaceC1447630nfK
            public final void LIZ(C2344331Giy handler) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                this.LIZ.LIZ(new C2344351Gj0(handler));
            }

            @Override // X.InterfaceC1447630nfK
            public final void onContextAttached(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZ.onContextAttached(context);
            }

            @Override // X.InterfaceC1447630nfK
            public final void LIZIZ(UserState userState) {
                Intrinsics.checkNotNullParameter(userState, "userState");
                this.LIZ.onUserInfoChanged(new ECUserState(null, null, userState.getUid(), userState.getSecUid(), "", "", userState.isLoginFunc(), userState.getReportParams(), userState.getExtra()));
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public final InterfaceC1447630nfK getStartLivePreviewController() {
        return (InterfaceC1447630nfK) LiveRoomProvider.INSTANCE.getStartLivePreviewController(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public final void substituteClearLiveRoomController(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveRoomProvider.INSTANCE.substituteClearLiveRoomController(roomId, uniqueKey);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public final ILiveRoomController getController(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        return getController(roomId, uniqueKey, ILiveRoomControllerProvider.ProviderSource.DEFAULT);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomControllerProvider
    public final void substituteClearLiveRoomController(String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        substituteClearLiveRoomController(roomId, uniqueKey);
    }

    @Override // X.InterfaceC2280511E7y
    public final ILiveRoomController LIZJ(String roomId, String uniqueKey, LiveRoomProvider.ECProviderSource env) {
        InterfaceC2346611Gme realRoomController;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(env, "env");
        if (env == LiveRoomProvider.ECProviderSource.PREVIEW && ECLiveABUtils.INSTANCE.getEC_LIVE_FORBID_PREVIEW_CONTROLLER()) {
            realRoomController = new C2344451GjA(roomId, uniqueKey, env);
        } else {
            realRoomController = new RealRoomController(roomId, uniqueKey, env);
        }
        return new C2346591Gmc(new C0OUB(roomId, uniqueKey, env), realRoomController);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomControllerProvider
    public final ILiveRoomController getController(String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source) {
        LiveRoomProvider.ECProviderSource eCProviderSource;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        if (C1559305wq.LIZ[source.ordinal()] == 1) {
            eCProviderSource = LiveRoomProvider.ECProviderSource.PREVIEW;
        } else {
            eCProviderSource = LiveRoomProvider.ECProviderSource.DEFAULT;
        }
        return (ILiveRoomController) LiveRoomProvider.INSTANCE.getController(roomId, uniqueKey, eCProviderSource, this);
    }
}
