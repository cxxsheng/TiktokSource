package X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController;
import com.bytedance.android.ec.adapter.api.handler.IECLiveRoomFunctionHandler;
import com.bytedance.android.ec.adapter.api.handler.IECLiveRoomMessageHandler;
import com.bytedance.android.ec.adapter.api.handler.IECLiveRoomViewHandler;
import com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub;
import com.bytedance.android.ec.adapter.api.handler.IECVideoEventHub;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.livesdk.livecommerce.room.LiveRoomProvider;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.impl.ECMergeLiveRoomFunctionHandlerImpl;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gmd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2346601Gmd implements IECLiveRoomController {
    public final C0OUB LIZ;
    public final InterfaceC2346611Gme LIZIZ;

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final String businessType() {
        return "ECLiveRoomControllerAdapter";
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onActivityCreated() {
        this.LIZIZ.onActivityCreated();
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onCreate() {
        this.LIZIZ.onCreate();
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onDestroy() {
        this.LIZIZ.onDestroy();
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onDestroyView() {
        this.LIZIZ.onDestroyView();
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onEnterRoomPrepared() {
        this.LIZIZ.onEnterRoomPrepared();
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onExitRoom() {
        this.LIZIZ.onExitRoom();
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onFirstFrame() {
        this.LIZIZ.onFirstFrame();
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onP0WidgetLoadFinished() {
        this.LIZIZ.onP0WidgetLoadFinished();
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onPause() {
        this.LIZIZ.onPause();
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onResume() {
        this.LIZIZ.onResume();
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onStart() {
        this.LIZIZ.onStart();
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onStop() {
        this.LIZIZ.onStop();
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onWidgetLoadFinished() {
        this.LIZIZ.onWidgetLoadFinished();
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onFunctionHandlerAttached(IECLiveRoomFunctionHandler functionHandler) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
        this.LIZIZ.LJ(new ECMergeLiveRoomFunctionHandlerImpl(functionHandler));
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onMessageHandlerAttached(IECLiveRoomMessageHandler messageHandler) {
        Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
        this.LIZIZ.LIZLLL(new C2344081GiZ(messageHandler));
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onRoomEventHubAttached(IECRoomEventHub eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "eventHub");
        this.LIZIZ.LIZJ(new C0ZNF(eventHub));
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onRoomStatusChanged(ECRoomState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZIZ.onRoomStatusChanged(state);
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onSpecificViewAttached(String viewClassName) {
        Intrinsics.checkNotNullParameter(viewClassName, "viewClassName");
        this.LIZIZ.onSpecificViewAttached(viewClassName);
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onSpecificWidgetLoadFinished(String widgetClassName) {
        Intrinsics.checkNotNullParameter(widgetClassName, "widgetClassName");
        this.LIZIZ.onSpecificWidgetLoadFinished(widgetClassName);
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onVideoEventHubAttached(final IECVideoEventHub eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "eventHub");
        this.LIZIZ.LJFF(new C0ZNI(eventHub) { // from class: X.0ZNG
            public final Object LIZ;
            public final MutableLiveData<Boolean> LIZIZ;

            @Override // X.C0ZNI
            public final MutableLiveData<Boolean> getPlaying() {
                return this.LIZIZ;
            }

            {
                MutableLiveData<Boolean> mutableLiveData;
                Intrinsics.checkNotNullParameter(eventHub, "eventHub");
                this.LIZ = eventHub;
                if (eventHub instanceof IECRoomEventHub) {
                    mutableLiveData = ((IECRoomEventHub) eventHub).getPlaying();
                } else if (eventHub instanceof IRoomEventHub) {
                    mutableLiveData = ((IRoomEventHub) eventHub).getPlaying();
                } else {
                    mutableLiveData = new MutableLiveData<>();
                }
                this.LIZIZ = mutableLiveData;
                if (eventHub instanceof IECRoomEventHub) {
                    ((IECRoomEventHub) eventHub).getVideoSizeChanged();
                } else if (eventHub instanceof IRoomEventHub) {
                    ((IRoomEventHub) eventHub).getVideoSizeChanged();
                } else {
                    new MutableLiveData();
                }
                if (eventHub instanceof IECRoomEventHub) {
                    ((IECRoomEventHub) eventHub).getFirstFrame();
                } else if (eventHub instanceof IRoomEventHub) {
                    ((IRoomEventHub) eventHub).getFirstFrame();
                } else {
                    new MutableLiveData();
                }
                if (eventHub instanceof IECRoomEventHub) {
                    ((IECRoomEventHub) eventHub).getPlayerMute();
                } else if (eventHub instanceof IRoomEventHub) {
                    ((IRoomEventHub) eventHub).getPlayerMute();
                } else {
                    new MutableLiveData();
                }
                if (eventHub instanceof IECRoomEventHub) {
                    ((IECRoomEventHub) eventHub).getPlayPrepared();
                } else if (eventHub instanceof IRoomEventHub) {
                    ((IRoomEventHub) eventHub).getPlayPrepared();
                } else {
                    new MutableLiveData();
                }
                if (eventHub instanceof IECRoomEventHub) {
                    ((IECRoomEventHub) eventHub).getPlayerMediaError();
                } else if (eventHub instanceof IRoomEventHub) {
                    ((IRoomEventHub) eventHub).getPlayerMediaError();
                } else {
                    new MutableLiveData();
                }
            }
        });
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onViewHandlerAttached(IECLiveRoomViewHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZIZ.LJI(new C2344351Gj0(handler));
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onContextAttached(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ.onContextAttached(context);
        C0OUB c0oub = this.LIZ;
        if (c0oub.LIZJ != LiveRoomProvider.ECProviderSource.PREVIEW) {
            C2271271DoQ c2271271DoQ = ControllerCenter.LIZ;
            String roomId = c0oub.LIZ;
            String uniqueKey = c0oub.LIZIZ;
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            ControllerCenter.LJIIIZ(context, new WeakReference(this), roomId, uniqueKey);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onLiveFinished(Context context, ECRoomState eCRoomState) {
        this.LIZIZ.onLiveFinished(context, eCRoomState);
    }

    public C2346601Gmd(C0OUB roomApiInfo, InterfaceC2346611Gme controller) {
        Intrinsics.checkNotNullParameter(roomApiInfo, "roomApiInfo");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = roomApiInfo;
        this.LIZIZ = controller;
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onSpecificBehaviorUnload(String behaviorClassName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        this.LIZIZ.onSpecificBehaviorUnload(behaviorClassName, z, z2);
    }

    @Override // com.bytedance.android.ec.adapter.api.controller.IECLiveRoomController
    public final void onSpecificBehaviorLoad(String behaviorClassName, boolean z, boolean z2, String extraData) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        this.LIZIZ.onSpecificBehaviorLoad(behaviorClassName, z, z2, extraData);
    }
}
