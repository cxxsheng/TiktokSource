package X;

import android.widget.RelativeLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.ViewCompat;
import com.bytedance.android.livesdk.drawer.LiveDrawerDialog;
import com.bytedance.android.livesdk.drawer.LiveDrawerLayout;

/* renamed from: X.1ELG, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1ELG extends C1EL3 {
    public final /* synthetic */ C1ELH LIZ;

    @Override // X.C1EL3, X.InterfaceC2283991ELi
    public final C0B7L LIZJ() {
        return new C0B7K(this);
    }

    @Override // X.C1EL3, X.InterfaceC2283991ELi
    public final void LIZLLL() {
        this.LIZ.d.enterHistory();
    }

    @Override // X.C1EL3, X.InterfaceC2283991ELi
    public final void LJJLIIIIJ() {
        this.LIZ.d.feedEnd();
    }

    @Override // X.C1EL3, X.InterfaceC2283991ELi
    public final void LJI() {
        this.LIZ.d.disableDrawerSlide(true);
    }

    @Override // X.C1EL3, X.InterfaceC2283991ELi
    public final void LIZIZ() {
        ActivityResultCaller activityResultCaller = this.LIZ.d.mSearchFragment;
        if (activityResultCaller instanceof C1ELD) {
            ((C1ELD) activityResultCaller).aI(true);
        }
    }

    @Override // X.C1EL3, X.InterfaceC2283991ELi
    public final void LIZ() {
        LiveDrawerLayout liveDrawerLayout = this.LIZ.d.mDrawerLayout;
        if (liveDrawerLayout != null && ViewCompat.isAttachedToWindow(liveDrawerLayout) && this.LIZ.d.mDrawerLayout.isDrawerOpen(8388613)) {
            LiveDrawerDialog liveDrawerDialog = this.LIZ.d;
            liveDrawerDialog.clickClose = true;
            liveDrawerDialog.mDrawerLayout.closeDrawer(8388613);
            return;
        }
        this.LIZ.d.dismiss();
    }

    public C1ELG(C1ELH c1elh) {
        this.LIZ = c1elh;
    }

    @Override // X.C1EL3, X.InterfaceC2283991ELi
    public final void LJFF(int i) {
        this.LIZ.d.mobHistoryShow(false, i, true);
    }

    @Override // X.C1EL3, X.InterfaceC2283991ELi
    public final void LJII(InterfaceC1214290hay interfaceC1214290hay) {
        LiveDrawerLayout liveDrawerLayout = this.LIZ.d.mDrawerLayout;
        if (liveDrawerLayout != null) {
            liveDrawerLayout.setDrawerLayoutInterceptor(interfaceC1214290hay);
        }
    }

    @Override // X.C1EL3, X.InterfaceC2283991ELi
    public final void LJ(int i) {
        RelativeLayout relativeLayout;
        if (i == 5 && (relativeLayout = this.LIZ.d.chosenTabBackground) != null) {
            relativeLayout.setVisibility(0);
            return;
        }
        RelativeLayout relativeLayout2 = this.LIZ.d.chosenTabBackground;
        if (relativeLayout2 == null) {
            return;
        }
        relativeLayout2.setVisibility(4);
    }
}
