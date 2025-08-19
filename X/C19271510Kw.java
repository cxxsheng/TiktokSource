package X;

import com.ss.android.ugc.aweme.feedliveshare.dialog.FlsAwemeSearchDialog;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.10Kw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19271510Kw implements C0R1U {
    public final /* synthetic */ FlsAwemeSearchDialog LIZ;

    @Override // X.C0R1U
    public final void LIZJ() {
        this.LIZ.dismissAllowingStateLoss();
    }

    @Override // X.C0R1U
    public final void LIZIZ() {
        this.LIZ.getChildFragmentManager().popBackStack();
    }

    @Override // X.C0R1U
    public final void dismissAllowingStateLoss() {
        this.LIZ.dismissAllowingStateLoss();
        C10KT c10kt = this.LIZ.listener;
        if (c10kt != null) {
            c10kt.LIZ();
        }
    }

    public C19271510Kw(FlsAwemeSearchDialog flsAwemeSearchDialog) {
        this.LIZ = flsAwemeSearchDialog;
    }

    @Override // X.C0R1U
    public final void LIZ(User user) {
        this.LIZ.showOtherProfile(user);
    }
}
