package X;

import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12IT, reason: invalid class name */
/* loaded from: classes35.dex */
public abstract class C12IT extends AbstractC19830212bZ {
    public InterfaceC2344361Gj1 b;
    public Context c;
    public IBaseLiveRoomFunctionHandler d;
    public InterfaceC19703311wC e;
    public IRoomEventHub f;

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController
    public void onPause() {
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController
    public void onResume() {
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onActivityCreated() {
        ILiveMergeRoomController.DefaultImpls.onActivityCreated(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onCreate() {
        ILiveMergeRoomController.DefaultImpls.onCreate(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onDestroy() {
        ILiveMergeRoomController.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onDestroyView() {
        ILiveMergeRoomController.DefaultImpls.onDestroyView(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onExitRoom() {
        ILiveMergeRoomController.DefaultImpls.onExitRoom(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onStart() {
        ILiveMergeRoomController.DefaultImpls.onStart(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onStop() {
        ILiveMergeRoomController.DefaultImpls.onStop(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onWidgetLoadFinished() {
        ILiveMergeRoomController.DefaultImpls.onWidgetLoadFinished(this);
    }

    public final boolean LJIIJJI() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    public final boolean LJIIL() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    public final Context LJIIIZ() {
        Context context = this.c;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final InterfaceC2344361Gj1 LJIIJ() {
        InterfaceC2344361Gj1 interfaceC2344361Gj1 = this.b;
        if (interfaceC2344361Gj1 != null) {
            return interfaceC2344361Gj1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("handler");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void LIZIZ(InterfaceC2344361Gj1 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.b = handler;
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void LIZJ(InterfaceC19703311wC messageHandler) {
        Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
        this.e = messageHandler;
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void LIZLLL(IBaseLiveRoomFunctionHandler functionHandler) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
        this.d = functionHandler;
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onContextAttached(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = context;
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void LIZ(IRoomEventHub eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "eventHub");
        ILiveMergeRoomController.DefaultImpls.onRoomEventHubAttached(this, eventHub);
        this.f = eventHub;
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void LJFF(IRoomState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.a = state;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRoomStatusChanged->currentRoomState =");
        sb.append(LJI());
        sb.append("， ");
        sb.append(LJI().hashCode());
        sb.append(", ");
        sb.append(hashCode());
        sb.append(' ');
        sb.append(LJI().getRoomId());
        ALogger.i("AbsLiveRoomController", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void LJII(Context context, IRoomState iRoomState) {
        if (iRoomState != null) {
            this.a = iRoomState;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLiveFinished，  ");
            sb.append(LJI().hashCode());
            ALogger.i("AbsLiveRoomController", StringBuilderCache.release(sb));
        }
        if (context != null) {
            this.c = context;
        }
    }
}
