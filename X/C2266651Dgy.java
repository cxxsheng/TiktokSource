package X;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdkapi.depend.event.LiveRoomHostEvent;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.live.ui.LiveSimpleToast;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedList;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.1Dgy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2266651Dgy extends LiveContext {
    public Intent LIZJ;
    public Bundle LIZLLL;
    public Intent LJ;
    public C2266931DhQ LJFF;
    public Rect LJI;
    public C939450aRg LJIIJ;
    public LiveSimpleToast LJIJJ;
    public FrameLayout LJIJJLI;
    public final C2266641Dgx LJII = new C2266641Dgx();
    public boolean LJIIIIZZ = false;
    public final CompositeDisposable LJIIIZ = new CompositeDisposable();
    public ActivityResultListener LJIIJJI = null;
    public final List<InterfaceC714370RtQ> LJIIL = new LinkedList();
    public boolean LJIILIIL = false;
    public boolean LJIILJJIL = false;
    public boolean LJIILL = false;
    public boolean LJIILLIIL = false;
    public final C1005980cAz LJIIZILJ = new C1005980cAz();
    public Bitmap LJIJ = null;
    public Long LJIJI = null;
    public Long LJIL = 0L;
    public boolean LJJ = false;
    public C2266961DhT LJJI = null;
    public final C2266721Dh5 LJJIFFI = new C04K2() { // from class: X.1Dh5
        @Override // X.C04K2
        public final /* synthetic */ void LIZIZ(int i, String str) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LIZJ(int i, String str) {
        }

        @Override // X.C04K2
        public final void LIZLLL(boolean z) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJ(int i, String str) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJI() {
        }

        @Override // X.C04K2
        public final void LJIIIIZZ() {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIIJ(String str, String str2) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIIJJI() {
        }

        @Override // X.C04K2
        public final void LJIIL(boolean z, View view, View view2, View view3) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIILIIL() {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIILJJIL(long j, EndReason endReason) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIILL(long j) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIILLIIL(Boolean bool) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIIZILJ(String str) {
        }

        @Override // X.C04K2
        public final /* synthetic */ void LJIJJ(long j, EndReason endReason) {
        }

        @Override // X.C04K2
        public final void onConfigurationChanged(Configuration configuration) {
        }

        @Override // X.C04K2
        public /* bridge */ /* synthetic */ void onDispatchLiveRoomHostEvent(LiveRoomHostEvent liveRoomHostEvent) {
            C282610Avg.LIZ(this, liveRoomHostEvent);
        }

        @Override // X.C04K2
        public final void LJFF() {
            C2266651Dgy c2266651Dgy = this.LIZ;
            C1005980cAz c1005980cAz = c2266651Dgy.LJIIZILJ;
            Intent intentLIZLLL = c2266651Dgy.LIZLLL();
            c1005980cAz.getClass();
            if (C1005980cAz.LIZ(intentLIZLLL)) {
                this.LIZ.LJ();
            }
        }

        @Override // X.C04K2
        public final void LJII() {
            C2266651Dgy c2266651Dgy = this.LIZ;
            C1005980cAz c1005980cAz = c2266651Dgy.LJIIZILJ;
            Intent intentLIZLLL = c2266651Dgy.LIZLLL();
            c1005980cAz.getClass();
            if (C1005980cAz.LIZ(intentLIZLLL)) {
                this.LIZ.LJ();
            }
        }

        @Override // X.C04K2
        public final void LIZ(long j) {
            EventBusWrapper.post(new C923550a22(j));
        }

        @Override // X.C04K2
        public final void LJIJ(Room room) {
            C1EWD.LIZJ(4, "PlayActivityCommonContext", " onExitRoom ");
            EventBusWrapper.post(new C986703mg(room));
        }

        @Override // X.C04K2
        public final void LJIJI(Room room) {
            C1EWD.LIZJ(4, "", " onEnterRoom ");
            this.LIZ.LJIJI = Long.valueOf(room.getRoomId());
            EventBusWrapper.post(new C779000UaN(room));
        }

        @Override // X.C04K2
        public final void LJIIIZ(View view, View view2) {
            InterfaceC282640Avj interfaceC282640Avj;
            C2266931DhQ c2266931DhQ = this.LIZ.LJFF;
            if (c2266931DhQ != null && (interfaceC282640Avj = ((C1161404Zl) c2266931DhQ.LIZ.d).LJIJJLI) != null && interfaceC282640Avj.getRealAction().getCurrentFragment() != null && ((C1161404Zl) c2266931DhQ.LIZ.d).LJIJJLI.getRealAction().getCurrentFragment().getRealAction().getCurRoom() != null) {
                EventBusWrapper.post(new C0US1(((C1161404Zl) c2266931DhQ.LIZ.d).LJIJJLI.getRealAction().getCurrentFragment().getRealAction().getCurRoom().getId()));
            }
        }
    };

    public final Intent LIZLLL() {
        Intent intent = this.LJ;
        if (intent != null) {
            return intent;
        }
        return this.LIZJ;
    }

    public final void LJ() {
        ILivePlayerClient iLivePlayerClientCurPlayer;
        Pair<Bitmap, Integer> bitmapV2;
        Long l = this.LJIJI;
        if (l != null && (iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(l.longValue(), false)) != null && (bitmapV2 = iLivePlayerClientCurPlayer.getBitmapV2()) != null) {
            this.LJIJ = bitmapV2.getFirst();
        }
    }
}
