package X;

import android.content.Context;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.ss.android.ugc.aweme.live_ad.store.LiveAdDataViewModel;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19GY, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C19GY implements ILiveRoomController, InterfaceC21554519Gy {
    public final InterfaceC21552519Ge a;
    public final BehaviorSubject<IRoomState> b;

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void LIZIZ(InterfaceC2344361Gj1 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZJ(InterfaceC19703311wC messageHandler) {
        Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZLLL(IBaseLiveRoomFunctionHandler functionHandler) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
    }

    public void LJIIJJI() {
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final String businessType() {
        return "LiveAdBusinessController";
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onActivityCreated() {
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onContextAttached(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onCreate() {
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onDestroyView() {
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onEnterRoomPrepared() {
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onStart() {
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onStop() {
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onWidgetLoadFinished() {
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onDestroy() {
        LJIIJJI();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onExitRoom() {
        LJIIJJI();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onP0WidgetLoadFinished() {
        ILiveRoomController.DefaultImpls.onP0WidgetLoadFinished(this);
    }

    public final Context LJIIIZ() {
        return this.a.context();
    }

    public final LiveAdDataViewModel LJIIJ() {
        return this.a.H2();
    }

    public final boolean LJIILIIL() {
        return this.a.LIZIZ();
    }

    public final C19H1 LJIILJJIL() {
        return this.a.K2();
    }

    public final IRoomState LJIIZILJ() {
        return this.a.LJ();
    }

    public final boolean LJIIL() {
        if (!LJIILIIL()) {
            return false;
        }
        return LJIIZILJ().isAnchor();
    }

    public final String LJIILL() {
        if (!LJIILIIL()) {
            return "";
        }
        return LJIIZILJ().getRoomAnchorId();
    }

    public final String LJIILLIIL() {
        if (!LJIILIIL()) {
            return "";
        }
        return LJIIZILJ().getRoomId();
    }

    public final boolean LJIIIIZZ() {
        if (this.a.LIZJ() && LJIILIIL() && this.a.I2() && this.a.J2()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZ(IRoomEventHub eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "eventHub");
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificViewAttached(String viewClassName) {
        Intrinsics.checkNotNullParameter(viewClassName, "viewClassName");
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificWidgetLoadFinished(String widgetClassName) {
        Intrinsics.checkNotNullParameter(widgetClassName, "widgetClassName");
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJFF(IRoomState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ILiveRoomController.DefaultImpls.onRoomStatusChanged(this, state);
        this.b.onNext(state);
    }

    public C19GY(C21554619Gz roomResourceProvider) {
        Intrinsics.checkNotNullParameter(roomResourceProvider, "roomResourceProvider");
        this.a = roomResourceProvider;
        BehaviorSubject<IRoomState> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.b = behaviorSubjectCreate;
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LJII(Context context, IRoomState iRoomState) {
        ILiveRoomController.DefaultImpls.onLiveFinished(this, context, iRoomState);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    @Deprecated(message = "请使用onSpecificBehaviorLoad，extraData 为上车消息携带业务参数", replaceWith = @ReplaceWith(expression = "onSpecificBehaviorLoad(behaviorClassName, isFold, isFromMsg, \"\")", imports = {"com.bytedance.android.livesdkapi.room.controller.ILiveRoomController.onSpecificBehaviorLoad"}))
    public void LJ(String behaviorClassName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onSpecificBehaviorUnload(String behaviorClassName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificBehaviorLoad(String behaviorClassName, boolean z, boolean z2, String extraData) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        LJ(behaviorClassName, z, z2);
    }
}
