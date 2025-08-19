package X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0OXR, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0OXR implements InterfaceC2346611Gme {
    public final InterfaceC625260OXp a;
    public final CoroutineScope b;

    @Override // X.InterfaceC2346611Gme
    public void LIZJ(C0ZNH eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "eventHub");
    }

    @Override // X.InterfaceC2346611Gme
    public void LIZLLL(InterfaceC2344301Giv messageHandler) {
        Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
    }

    @Override // X.InterfaceC2346611Gme
    public void LJ(C0OWP functionHandler) {
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
    }

    @Override // X.InterfaceC2346611Gme
    public void LJI(InterfaceC2344371Gj2 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
    }

    public String LJIIIIZZ() {
        return "SubLiveRoomController";
    }

    public void LJIIJ() {
    }

    public void LJJIJIIJI() {
    }

    public void LJJIJIIJIL() {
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
    public void onDestroyView() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onEnterRoomPrepared() {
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
    public void onRoomStatusChanged(ECRoomState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // X.InterfaceC2346611Gme
    public void onSpecificViewAttached(String viewClassName) {
        Intrinsics.checkNotNullParameter(viewClassName, "viewClassName");
    }

    @Override // X.InterfaceC2346611Gme
    public void onStart() {
    }

    @Override // X.InterfaceC2346611Gme
    public void onStop() {
    }

    public final CoroutineScope LJIILL() {
        return this.b;
    }

    @Override // X.InterfaceC2346611Gme
    public void onWidgetLoadFinished() {
        LJJIJIIJI();
    }

    public final LiveRoomParams LJII() {
        return this.a.LJI();
    }

    public final Context LJIIIZ() {
        return this.a.context();
    }

    public final C2346411GmK LJIIJJI() {
        return this.a.LJII();
    }

    public final C0OWP LJIILJJIL() {
        return this.a.LJFF();
    }

    public final boolean LJIJI() {
        return this.a.LIZJ();
    }

    public final boolean LJIJJ() {
        return this.a.LJIIJ();
    }

    public final boolean LJIJJLI() {
        return this.a.LJIIIZ();
    }

    public final boolean LJIL() {
        return this.a.isPreview();
    }

    public final boolean LJJ() {
        return this.a.LIZIZ();
    }

    public final MutableLiveData<Boolean> LJJIFFI() {
        return this.a.playStatus();
    }

    public final RealRoomController LJJIIJ() {
        return this.a.LJIIIIZZ();
    }

    public final ECRoomState LJJIIZ() {
        return this.a.LJ();
    }

    public final String LJJIIZI() {
        return this.a.LIZ();
    }

    public final InterfaceC2344371Gj2 LJJIJ() {
        return this.a.LIZLLL();
    }

    public final Map<String, String> LJIIL() {
        return LJIIJJI().gl1().getValue();
    }

    public final C2346411GmK LJIILLIIL() {
        if (!LJJ()) {
            return null;
        }
        return LJIIJJI();
    }

    public final boolean LJJI() {
        return LJJIIJ().LJJIZ();
    }

    @Override // X.InterfaceC2346611Gme
    public void onDestroy() {
        LJIIJ();
        CoroutineScopeKt.cancel$default(this.b, null, 1, null);
    }

    @Override // X.InterfaceC2346611Gme
    public void onExitRoom() {
        LJJIJIIJI();
        LJIIJ();
        LJJIJIIJIL();
    }

    public final String LJIILIIL() {
        if (!LJJ()) {
            return "";
        }
        return String.valueOf(LJJIIZ().getEpisodeId());
    }

    public final boolean LJIIZILJ() {
        if (!LJJ()) {
            return false;
        }
        return LJJIIZ().isAnchor();
    }

    public final boolean LJIJ() {
        if (!LJJ()) {
            return true;
        }
        return C624480OUp.LIZ(LJJIIZ());
    }

    public final String LJJII() {
        if (!LJJ()) {
            return "";
        }
        return LJJIIZ().getRoomAnchorId();
    }

    public final String LJJIII() {
        if (!LJJ()) {
            return "";
        }
        return LJJIIZ().getRoomAnchorSecId();
    }

    public final String LJJIIJZLJL() {
        if (!LJJ()) {
            return "";
        }
        return LJJIIZ().getRoomId();
    }

    @Override // X.InterfaceC2346611Gme
    public void LJFF(C0ZNI eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "eventHub");
    }

    @Override // X.InterfaceC2346611Gme
    public void onSpecificWidgetLoadFinished(String widgetClassName) {
        Intrinsics.checkNotNullParameter(widgetClassName, "widgetClassName");
    }

    public C0OXR(InterfaceC625260OXp roomResources) {
        Intrinsics.checkNotNullParameter(roomResources, "roomResources");
        this.a = roomResources;
        this.b = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
    }

    @Override // X.InterfaceC2346611Gme
    public void onLiveFinished(Context context, ECRoomState eCRoomState) {
        LJJIJIIJI();
        LJJIJIIJIL();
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
