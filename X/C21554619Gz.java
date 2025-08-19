package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.ss.android.ugc.aweme.live_ad.room.controller.LiveAdRoomController;
import com.ss.android.ugc.aweme.live_ad.store.LiveAdDataViewModel;

/* renamed from: X.19Gz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21554619Gz implements InterfaceC21552519Ge {
    public final /* synthetic */ LiveAdRoomController LIZ;

    @Override // X.InterfaceC21552519Ge
    public final boolean I2() {
        return this.LIZ.p;
    }

    @Override // X.InterfaceC21552519Ge
    public final boolean J2() {
        return this.LIZ.LJIIL();
    }

    @Override // X.InterfaceC21552519Ge
    public final String LIZ() {
        return this.LIZ.h;
    }

    @Override // X.InterfaceC21552519Ge
    public final boolean LIZIZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // X.InterfaceC21552519Ge
    public final boolean LIZJ() {
        return this.LIZ.LJIIJJI();
    }

    @Override // X.InterfaceC21552519Ge
    public final InterfaceC2344361Gj1 LIZLLL() {
        return this.LIZ.LJIIJ();
    }

    @Override // X.InterfaceC21552519Ge
    public final IRoomState LJ() {
        return this.LIZ.LJI();
    }

    @Override // X.InterfaceC21552519Ge
    public final C19H1 K2() {
        C19H1 c19h1 = this.LIZ.l;
        if (c19h1 == null) {
            C19H1 c19h12 = new C19H1();
            this.LIZ.l = c19h12;
            return c19h12;
        }
        return c19h1;
    }

    @Override // X.InterfaceC21552519Ge
    public final Context context() {
        if (LIZJ()) {
            return this.LIZ.LJIIIZ();
        }
        return null;
    }

    @Override // X.InterfaceC21552519Ge
    public final LiveAdDataViewModel H2() {
        LiveAdDataViewModel liveAdDataViewModel = this.LIZ.q;
        if (liveAdDataViewModel == null) {
            Context context = context();
            if (context != null) {
                LiveAdRoomController liveAdRoomController = this.LIZ;
                LiveAdDataViewModel liveAdDataViewModel2 = (LiveAdDataViewModel) ViewModelProviders.of((FragmentActivity) context).get(LiveAdDataViewModel.class);
                liveAdRoomController.q = liveAdDataViewModel2;
                return liveAdDataViewModel2;
            }
            return null;
        }
        return liveAdDataViewModel;
    }

    public C21554619Gz(LiveAdRoomController liveAdRoomController) {
        this.LIZ = liveAdRoomController;
    }
}
