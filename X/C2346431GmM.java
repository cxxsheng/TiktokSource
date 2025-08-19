package X;

import android.content.Context;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GmM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2346431GmM implements InterfaceC2346611Gme {
    public InterfaceC2344371Gj2 a;
    public Context b;
    public ECRoomState c;
    public C0OWP d;
    public C0ZNH e;
    public C0ZNI f;

    public String LIZ() {
        return "AbsECLiveRoomController";
    }

    @Override // X.InterfaceC2346611Gme
    public void LIZLLL(InterfaceC2344301Giv messageHandler) {
        Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
    }

    @Override // X.InterfaceC2346611Gme
    public void onActivityCreated() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onCreate() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onDestroy() {
        this.e = null;
    }

    @Override // X.InterfaceC2346611Gme
    public void onDestroyView() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onEnterRoomPrepared() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onExitRoom() {
        this.e = null;
    }

    @Override // X.InterfaceC2346611Gme
    public void onFirstFrame() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onP0WidgetLoadFinished() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onPause() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onResume() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onStart() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onStop() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onWidgetLoadFinished() {
    }

    public final C0ZNH LJIIJ() {
        return this.e;
    }

    public final C0ZNI LJIIJJI() {
        return this.f;
    }

    public final boolean LJIIL() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    public final boolean LJIILIIL() {
        if (this.d != null) {
            return true;
        }
        return false;
    }

    public final boolean LJIILJJIL() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    public final boolean LJIILL() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final Context LIZIZ() {
        Context context = this.b;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final ECRoomState LJII() {
        ECRoomState eCRoomState = this.c;
        if (eCRoomState != null) {
            return eCRoomState;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentRoomState");
        return null;
    }

    public final C0OWP LJIIIIZZ() {
        C0OWP c0owp = this.d;
        if (c0owp != null) {
            return c0owp;
        }
        Intrinsics.throwUninitializedPropertyAccessException("functionHandler");
        return null;
    }

    public final InterfaceC2344371Gj2 LJIIIZ() {
        InterfaceC2344371Gj2 interfaceC2344371Gj2 = this.a;
        if (interfaceC2344371Gj2 != null) {
            return interfaceC2344371Gj2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("handler");
        return null;
    }

    public final void LJIJJ(C0ZNH c0znh) {
        this.e = c0znh;
    }

    public final void LJIJJLI(C0ZNI c0zni) {
        this.f = c0zni;
    }

    @Override // X.InterfaceC2346611Gme
    public void LIZJ(C0ZNH eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "eventHub");
        this.e = eventHub;
    }

    @Override // X.InterfaceC2346611Gme
    public void LJFF(C0ZNI eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "eventHub");
        this.f = eventHub;
    }

    public final void LJIILLIIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.b = context;
    }

    public final void LJIIZILJ(ECRoomState eCRoomState) {
        Intrinsics.checkNotNullParameter(eCRoomState, "<set-?>");
        this.c = eCRoomState;
    }

    public final void LJIJ(C0OWP c0owp) {
        Intrinsics.checkNotNullParameter(c0owp, "<set-?>");
        this.d = c0owp;
    }

    public final void LJIJI(InterfaceC2344371Gj2 interfaceC2344371Gj2) {
        Intrinsics.checkNotNullParameter(interfaceC2344371Gj2, "<set-?>");
        this.a = interfaceC2344371Gj2;
    }

    @Override // X.InterfaceC2346611Gme
    public void onSpecificViewAttached(String viewClassName) {
        Intrinsics.checkNotNullParameter(viewClassName, "viewClassName");
    }

    @Override // X.InterfaceC2346611Gme
    public void onSpecificWidgetLoadFinished(String widgetClassName) {
        Intrinsics.checkNotNullParameter(widgetClassName, "widgetClassName");
    }

    @Override // X.InterfaceC2346611Gme
    public void LJ(C0OWP functionHandler) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
        LJIJ(functionHandler);
    }

    @Override // X.InterfaceC2346611Gme
    public void LJI(InterfaceC2344371Gj2 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        LJIJI(handler);
    }

    @Override // X.InterfaceC2346611Gme
    public void onContextAttached(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LJIILLIIL(context);
    }

    @Override // X.InterfaceC2346611Gme
    public void onRoomStatusChanged(ECRoomState stateEC) {
        Intrinsics.checkNotNullParameter(stateEC, "stateEC");
        LJIIZILJ(stateEC);
    }

    @Override // X.InterfaceC2346611Gme
    public void onLiveFinished(Context context, ECRoomState eCRoomState) {
        if (eCRoomState != null) {
            LJIIZILJ(eCRoomState);
        }
    }

    @Override // X.InterfaceC2346611Gme
    public void onSpecificBehaviorUnload(String behaviorClassName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
    }

    @Override // X.InterfaceC2346611Gme
    public void onSpecificBehaviorLoad(String behaviorClassName, boolean z, boolean z2, String extraData) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
    }
}
