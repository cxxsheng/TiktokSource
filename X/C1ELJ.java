package X;

import Y.ARunnableS385S0100000_49;
import androidx.core.view.ViewCompat;
import com.bytedance.android.livesdk.drawer.LiveDrawerDialog;
import com.bytedance.android.livesdk.drawer.LiveDrawerLayout;
import t.TimonTransmit;

/* renamed from: X.1ELJ, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1ELJ implements InterfaceC285760B1v {
    public final /* synthetic */ C1ELH LIZ;

    @Override // X.InterfaceC285760B1v
    public final void closeDialog() {
        C286060B2z c286060B2z;
        LiveDrawerLayout liveDrawerLayout = this.LIZ.d.mDrawerLayout;
        if (liveDrawerLayout != null && ViewCompat.isAttachedToWindow(liveDrawerLayout) && this.LIZ.d.mDrawerLayout.isDrawerOpen(8388613)) {
            LiveDrawerDialog liveDrawerDialog = this.LIZ.d;
            liveDrawerDialog.clickClose = true;
            liveDrawerDialog.mDrawerLayout.closeDrawer(8388613);
        } else {
            this.LIZ.d.dismiss();
        }
        if (this.LIZ.d.mOpenHistory.booleanValue() && (c286060B2z = this.LIZ.d.mSingleDrawViewModel) != null) {
            c286060B2z.f.setValue(Boolean.TRUE);
            this.LIZ.d.mSingleDrawViewModel.j = true;
        }
    }

    public C1ELJ(C1ELH c1elh) {
        this.LIZ = c1elh;
    }

    @Override // X.InterfaceC285760B1v
    public final void LIZ(boolean z) {
        if (z) {
            LiveDrawerDialog liveDrawerDialog = this.LIZ.d;
            liveDrawerDialog.switchToFragment(liveDrawerDialog.mHistoryFragment);
            TimonTransmit.android_view_View_post(this.LIZ.d.mTopBarContainer, new ARunnableS385S0100000_49(this, 11));
        } else if (this.LIZ.d.mOpenHistory.booleanValue()) {
            this.LIZ.d.mOpenHistory = Boolean.FALSE;
            closeDialog();
        } else {
            LiveDrawerDialog liveDrawerDialog2 = this.LIZ.d;
            liveDrawerDialog2.switchToFragment(liveDrawerDialog2.mPanelFragment);
            this.LIZ.d.mTopBarContainer.setVisibility(0);
        }
    }
}
