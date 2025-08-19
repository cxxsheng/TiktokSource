package X;

import android.content.Context;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.livesdk.livecommerce.room.LiveRoomProvider;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.impl.ECMergeLiveRoomFunctionHandlerImpl;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gmc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2346591Gmc implements ILiveMergeRoomController {
    public final C0OUB a;
    public final InterfaceC2346611Gme b;

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final String businessType() {
        return "ECLiveRoomControllerAdapter";
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onActivityCreated() {
        this.b.onActivityCreated();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onCreate() {
        this.b.onCreate();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onDestroy() {
        this.b.onDestroy();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onDestroyView() {
        this.b.onDestroyView();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onEnterRoomPrepared() {
        this.b.onEnterRoomPrepared();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onExitRoom() {
        this.b.onExitRoom();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onP0WidgetLoadFinished() {
        this.b.onP0WidgetLoadFinished();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController
    public final void onPause() {
        this.b.onPause();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController
    public final void onResume() {
        this.b.onResume();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onStart() {
        this.b.onStart();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onStop() {
        this.b.onStop();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onWidgetLoadFinished() {
        this.b.onWidgetLoadFinished();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZ(IRoomEventHub eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "eventHub");
        this.b.LIZJ(new C0ZNF(eventHub));
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZIZ(InterfaceC2344361Gj1 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.b.LJI(new C2344351Gj0(handler));
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZJ(InterfaceC19703311wC messageHandler) {
        Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
        this.b.LIZLLL(new C2344081GiZ(messageHandler));
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZLLL(IBaseLiveRoomFunctionHandler functionHandler) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
        this.b.LJ(new ECMergeLiveRoomFunctionHandlerImpl(functionHandler));
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificViewAttached(String viewClassName) {
        Intrinsics.checkNotNullParameter(viewClassName, "viewClassName");
        this.b.onSpecificViewAttached(viewClassName);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificWidgetLoadFinished(String widgetClassName) {
        Intrinsics.checkNotNullParameter(widgetClassName, "widgetClassName");
        this.b.onSpecificWidgetLoadFinished(widgetClassName);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJFF(IRoomState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ECRoomState eCRoomStateLIZLLL = C2344151Gig.LIZLLL(state, this.a);
        if (eCRoomStateLIZLLL != null) {
            this.b.onRoomStatusChanged(eCRoomStateLIZLLL);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onContextAttached(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b.onContextAttached(context);
        C0OUB c0oub = this.a;
        if (c0oub.LIZJ != LiveRoomProvider.ECProviderSource.PREVIEW) {
            C2271271DoQ c2271271DoQ = ControllerCenter.LIZ;
            String roomId = c0oub.LIZ;
            String uniqueKey = c0oub.LIZIZ;
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            ControllerCenter.LJIIIZ(context, new WeakReference(this), roomId, uniqueKey);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJII(Context context, IRoomState iRoomState) {
        this.b.onLiveFinished(context, C2344151Gig.LIZLLL(iRoomState, this.a));
    }

    public C2346591Gmc(C0OUB roomApiInfo, InterfaceC2346611Gme controller) {
        Intrinsics.checkNotNullParameter(roomApiInfo, "roomApiInfo");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.a = roomApiInfo;
        this.b = controller;
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJ(String behaviorClassName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        this.b.onSpecificBehaviorLoad(behaviorClassName, z, z2, "");
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificBehaviorUnload(String behaviorClassName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        this.b.onSpecificBehaviorUnload(behaviorClassName, z, z2);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificBehaviorLoad(String behaviorClassName, boolean z, boolean z2, String extraData) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        this.b.onSpecificBehaviorLoad(behaviorClassName, z, z2, extraData);
    }
}
