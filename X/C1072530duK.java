package X;

import Y.AObjectS162S0100000_24;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.pinch.ui.PinchPIPView;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0duK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072530duK extends AbstractC1072510duI {
    public final PinchPIPView k;

    @Override // X.AbstractC1072510duI
    public final void LJIILL() {
        this.k.onResume();
    }

    @Override // X.AbstractC1072510duI
    public final void LJIILJJIL() {
        Fragment fragment;
        if (!C21629519e6.LJJJIL(this.h) && !C21629519e6.LJIJI(this.h)) {
            C1658270t94 c1658270t94 = this.b;
            if (c1658270t94 != null && c1658270t94.LJJIJIL && C21629519e6.LJJIFFI(this.h)) {
                this.k.setVisibility(8);
            } else {
                this.k.setVisibility(0);
                this.k.LIZJ(this.b);
            }
        } else {
            this.k.setVisibility(8);
        }
        C1658410t9I c1658410t9I = this.f;
        if (c1658410t9I != null) {
            C1658270t94 c1658270t942 = this.b;
            if (c1658270t942 != null) {
                fragment = c1658270t942.LIZIZ;
            } else {
                fragment = null;
            }
            c1658410t9I.kk1(fragment, new AObjectS162S0100000_24(this, BuildConfig.VERSION_CODE));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1072530duK(View rootView, PinchPIPView pipView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(pipView, "pipView");
        this.k = pipView;
    }
}
