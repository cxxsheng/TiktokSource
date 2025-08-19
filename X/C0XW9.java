package X;

import Y.AObjectS158S0100000_20;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.titlebar.MoleInfo;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;
import com.ss.android.ugc.aweme.profile.ui.view.UnClickableFrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XW9, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XW9 extends C0XZ1 {
    public C0XYZ e;
    public UnClickableFrameLayout f;
    public final AObjectS158S0100000_20 g = new AObjectS158S0100000_20(this, 81);

    @Override // X.C0XZ1
    public final void LJIJ() {
    }

    @Override // X.C0XZ1
    public final boolean LIZ() {
        return true;
    }

    @Override // X.C0XZ1
    public final MoleInfo LJ() {
        return MoleInfo.ADD_FRIEND;
    }

    @Override // X.C0XZ1
    public final View LJIIIZ() {
        return this.f;
    }

    @Override // X.C0XZ1
    public final void LJIILIIL() {
        MutableLiveData<Boolean> mutableLiveData;
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        if (fragmentActivityLIZJ == null) {
            return;
        }
        C0XYZ c0xyz = null;
        UnClickableFrameLayout unClickableFrameLayout = new UnClickableFrameLayout(fragmentActivityLIZJ, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(unClickableFrameLayout, new LinearLayout.LayoutParams(-2, -1));
        this.f = unClickableFrameLayout;
        C0XYZ c0xyz2 = (C0XYZ) LIZIZ(C0XYZ.class);
        if (c0xyz2 != null) {
            UnClickableFrameLayout unClickableFrameLayout2 = this.f;
            if (unClickableFrameLayout2 != null) {
                unClickableFrameLayout2.addView(c0xyz2.d);
            }
            c0xyz = c0xyz2;
        }
        this.e = c0xyz;
        C0XVG c0xvg = this.d;
        if (c0xvg != null && (mutableLiveData = c0xvg.a) != null) {
            mutableLiveData.observe(LJII(), this.g);
        }
    }

    @Override // X.C0XZ1
    public void onEvent(TitleBarEvent event, User user) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event, user);
        int[] iArr = C0XVS.LIZ;
        event.ordinal();
    }
}
