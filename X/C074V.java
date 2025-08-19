package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.074V, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C074V implements C074W, C07VH {
    public final /* synthetic */ C074W a;

    @Override // X.C074W
    public final int LIZ() {
        return this.a.LIZ();
    }

    @Override // X.C074W
    public final int LIZIZ() {
        return this.a.LIZIZ();
    }

    @Override // X.C074W
    public final String LIZJ() {
        return this.a.LIZJ();
    }

    @Override // X.C074W
    public final String LIZLLL() {
        return this.a.LIZLLL();
    }

    @Override // X.C074W
    public final HashMap<String, String> LJFF(Episode episode, Map<String, String> map) {
        return this.a.LJFF(episode, map);
    }

    @Override // X.C074W
    public final C071S LJII(Bundle bundle, Fragment fragment, String episodeId, String userId, C18365071c videoEventHub, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(videoEventHub, "videoEventHub");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return this.a.LJII(bundle, fragment, episodeId, userId, videoEventHub, dataCenter);
    }

    @Override // X.C074W
    public final int LJIIIIZZ() {
        return this.a.LJIIIIZZ();
    }

    @Override // X.C074W
    public final int LJIIIZ() {
        return this.a.LJIIIZ();
    }

    @Override // X.C074W
    public final C074U LJIIJ(Bundle bundle) {
        return this.a.LJIIJ(bundle);
    }

    @Override // X.C074W
    public final int LJIIJJI() {
        return this.a.LJIIJJI();
    }

    @Override // X.C074W
    public final int LJIILIIL() {
        return this.a.LJIILIIL();
    }

    @Override // X.C074W
    public final int LJIILJJIL() {
        return this.a.LJIILJJIL();
    }

    @Override // X.C074W
    public final void LJIILL(FragmentActivity activity, String data) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.LJIILL(activity, data);
    }

    @Override // X.C074W
    public final String LJIILLIIL() {
        return this.a.LJIILLIIL();
    }

    @Override // X.C074W
    public final int LJIIZILJ() {
        return this.a.LJIIZILJ();
    }

    @Override // X.C074W
    public final String LJIJ() {
        return this.a.LJIJ();
    }

    @Override // X.C074W
    public final int LJIJI() {
        return this.a.LJIJI();
    }

    @Override // X.C074W
    public final void LJIJJ(int i, int i2, String str) {
        this.a.LJIJJ(i, i2, str);
    }

    @Override // X.C074W
    public final int LJIL() {
        return this.a.LJIL();
    }

    @Override // X.C074W
    public final String LJJ() {
        return this.a.LJJ();
    }

    @Override // X.C074W
    public final int LJJI() {
        return this.a.LJJI();
    }

    @Override // X.C074W
    public final InterfaceC18441074a LJJIFFI() {
        return this.a.LJJIFFI();
    }

    @Override // X.C074W
    public final InterfaceC18451074k LJJII() {
        return this.a.LJJII();
    }

    @Override // X.C074W
    public final int LJJIIJ() {
        return this.a.LJJIIJ();
    }

    @Override // X.C074W
    public final int LJJIIJZLJL() {
        return this.a.LJJIIJZLJL();
    }

    @Override // X.C074W
    public final String LJJIIZ() {
        return this.a.LJJIIZ();
    }

    @Override // X.C074W
    public final int LJJIIZI() {
        return this.a.LJJIIZI();
    }

    @Override // X.C074W
    public final String LJJIJIIJI() {
        return this.a.LJJIJIIJI();
    }

    @Override // X.C074W
    public final void LJJIJIIJIL() {
        this.a.LJJIJIIJIL();
    }

    @Override // X.C074W
    public final C074Z LJJIJIL() {
        return this.a.LJJIJIL();
    }

    @Override // X.C074W
    public final String LJJIJL() {
        return this.a.LJJIJL();
    }

    @Override // X.C074W
    public final IRoomState LJJIJLIJ(boolean z, Bundle extra, Episode room, Map eventParams, Map enterRoomParams, Function0 panelHeight) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        Intrinsics.checkNotNullParameter(enterRoomParams, "enterRoomParams");
        Intrinsics.checkNotNullParameter(panelHeight, "panelHeight");
        return this.a.LJJIJLIJ(z, extra, room, eventParams, enterRoomParams, panelHeight);
    }

    @Override // X.C074W
    public final String LJJIL() {
        return this.a.LJJIL();
    }

    @Override // X.C074W
    public final int LJJIZ() {
        return this.a.LJJIZ();
    }

    @Override // X.C074W
    public final String getPlaying() {
        return this.a.getPlaying();
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C074V(C074W monitorService) {
        Intrinsics.checkNotNullParameter(monitorService, "monitorService");
        this.a = monitorService;
    }
}
