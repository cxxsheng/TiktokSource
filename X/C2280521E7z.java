package X;

import android.content.Context;
import com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController;
import com.bytedance.android.ec.adapter.api.controller.IECLiveRoomControllerProvider;
import com.bytedance.android.ec.adapter.api.controller.IECStartLivePreviewController;
import com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler;
import com.bytedance.android.ec.adapter.api.state.ECUserState;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.LiveRoomProvider;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealStartLiveController;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E7z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2280521E7z implements IECLiveRoomControllerProvider, InterfaceC2280511E7y<IECLiveRoomController, IECStartLivePreviewController> {
    public static final C2280521E7z LIZ = new C2280521E7z();

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomControllerProvider
    public final String businessType() {
        return "LiveRoomProviderV1";
    }

    @Override // X.InterfaceC2280511E7y
    public final IECStartLivePreviewController LIZ() {
        final RealStartLiveController realStartLiveController = new RealStartLiveController();
        return new IECStartLivePreviewController(realStartLiveController) { // from class: X.1Gj6
            public final InterfaceC2344421Gj7 LIZ;

            @Override // com.bytedance.android.ec.adapter.api.controller.IECStartLivePreviewController
            public final void onCreate() {
                this.LIZ.onCreate();
            }

            @Override // com.bytedance.android.ec.adapter.api.controller.IECStartLivePreviewController
            public final void onDestroy() {
                this.LIZ.onDestroy();
            }

            @Override // com.bytedance.android.ec.adapter.api.controller.IECStartLivePreviewController
            public final void onDestroyView() {
                this.LIZ.onDestroyView();
            }

            @Override // com.bytedance.android.ec.adapter.api.controller.IECStartLivePreviewController
            public final void onStart() {
                this.LIZ.onStart();
            }

            @Override // com.bytedance.android.ec.adapter.api.controller.IECStartLivePreviewController
            public final void onStop() {
                this.LIZ.onStop();
            }

            @Override // com.bytedance.android.ec.adapter.api.controller.IECStartLivePreviewController
            public final void onViewCreated() {
                this.LIZ.onViewCreated();
            }

            {
                Intrinsics.checkNotNullParameter(realStartLiveController, "controller");
                this.LIZ = realStartLiveController;
            }

            @Override // com.bytedance.android.ec.adapter.api.controller.IECStartLivePreviewController
            public final void onContextAttached(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZ.onContextAttached(context);
            }

            @Override // com.bytedance.android.ec.adapter.api.controller.IECStartLivePreviewController
            public final void onUserInfoChanged(ECUserState ECUserState) {
                Intrinsics.checkNotNullParameter(ECUserState, "ECUserState");
                this.LIZ.onUserInfoChanged(ECUserState);
            }

            @Override // com.bytedance.android.ec.adapter.api.controller.IECStartLivePreviewController
            public final void onViewHandlerAttached(IECLiveRoomViewHandler handler) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                this.LIZ.LIZ(new C2344351Gj0(handler));
            }
        };
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomControllerProvider
    public final IECStartLivePreviewController getStartLivePreviewController() {
        return (IECStartLivePreviewController) LiveRoomProvider.INSTANCE.getStartLivePreviewController(this);
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomControllerProvider
    public final void substituteClearLiveRoomController(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveRoomProvider.INSTANCE.substituteClearLiveRoomController(roomId, uniqueKey);
    }

    @Override // X.InterfaceC2280511E7y
    public final IECLiveRoomController LIZJ(String roomId, String uniqueKey, LiveRoomProvider.ECProviderSource env) {
        InterfaceC2346611Gme realRoomController;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(env, "env");
        if (env == LiveRoomProvider.ECProviderSource.PREVIEW && ECLiveABUtils.INSTANCE.getEC_LIVE_FORBID_PREVIEW_CONTROLLER()) {
            realRoomController = new C2344451GjA(roomId, uniqueKey, env);
        } else {
            realRoomController = new RealRoomController(roomId, uniqueKey, env);
        }
        return new C2346601Gmd(new C0OUB(roomId, uniqueKey, env), realRoomController);
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomControllerProvider
    public final IECLiveRoomController getController(String roomId, String uniqueKey, String env) {
        LiveRoomProvider.ECProviderSource eCProviderSource;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(env, "env");
        if (Intrinsics.areEqual(env, "PREVIEW")) {
            eCProviderSource = LiveRoomProvider.ECProviderSource.PREVIEW;
        } else {
            eCProviderSource = LiveRoomProvider.ECProviderSource.DEFAULT;
        }
        return (IECLiveRoomController) LiveRoomProvider.INSTANCE.getController(roomId, uniqueKey, eCProviderSource, this);
    }
}
