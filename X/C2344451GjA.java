package X;

import android.content.Context;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.livesdk.livecommerce.room.LiveRoomProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GjA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344451GjA implements InterfaceC2346611Gme {
    public final String a;
    public final String b;

    public String LIZ() {
        return "ec_live";
    }

    @Override // X.InterfaceC2346611Gme
    public void LIZLLL(InterfaceC2344301Giv messageHandler) {
        Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
    }

    @Override // X.InterfaceC2346611Gme
    public void LJI(InterfaceC2344371Gj2 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
    }

    @Override // X.InterfaceC2346611Gme
    public void onActivityCreated() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onContextAttached(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC2346611Gme
    public void onCreate() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onDestroy() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onDestroyView() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onEnterRoomPrepared() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onExitRoom() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onFirstFrame() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onLiveFinished(Context context, ECRoomState eCRoomState) {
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

    public final String LIZIZ() {
        return this.a;
    }

    public final String LJII() {
        return this.b;
    }

    @Override // X.InterfaceC2346611Gme
    public void LIZJ(C0ZNH eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "eventHub");
    }

    @Override // X.InterfaceC2346611Gme
    public void LJ(C0OWP functionHandler) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
    }

    @Override // X.InterfaceC2346611Gme
    public void LJFF(C0ZNI eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "eventHub");
    }

    @Override // X.InterfaceC2346611Gme
    public void onRoomStatusChanged(ECRoomState state) {
        Intrinsics.checkNotNullParameter(state, "state");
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
    public void onSpecificBehaviorUnload(String behaviorClassName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
    }

    public C2344451GjA(String roomId, String uniqueKey, LiveRoomProvider.ECProviderSource env) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(env, "env");
        this.a = roomId;
        this.b = uniqueKey;
    }

    @Override // X.InterfaceC2346611Gme
    public void onSpecificBehaviorLoad(String behaviorClassName, boolean z, boolean z2, String extraData) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
    }
}
