package X;

import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.profile.panda.titlebar.MoleInfo;
import com.ss.android.ugc.aweme.profile.ui.view.UnClickableFrameLayout;

/* renamed from: X.0XWA, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XWA extends C0XZ1 {
    public UnClickableFrameLayout e;
    public final C0XWB f = new Observer(this) { // from class: X.0XWB
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
        }
    };

    @Override // X.C0XZ1
    public final void LJIJ() {
    }

    @Override // X.C0XZ1
    public final boolean LIZ() {
        return false;
    }

    @Override // X.C0XZ1
    public final MoleInfo LJ() {
        return MoleInfo.EDIT_PROFILE;
    }

    @Override // X.C0XZ1
    public final View LJIIIZ() {
        return this.e;
    }

    @Override // X.C0XZ1
    public final void LJIILIIL() {
        MutableLiveData<Boolean> mutableLiveData;
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        if (fragmentActivityLIZJ == null) {
            return;
        }
        UnClickableFrameLayout unClickableFrameLayout = new UnClickableFrameLayout(fragmentActivityLIZJ, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(unClickableFrameLayout, new LinearLayout.LayoutParams(-2, -1));
        this.e = unClickableFrameLayout;
        C0XVG c0xvg = this.d;
        if (c0xvg != null && (mutableLiveData = c0xvg.a) != null) {
            mutableLiveData.observe(LJII(), this.f);
        }
    }
}
