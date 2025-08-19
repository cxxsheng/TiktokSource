package X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ld6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC551370Ld6 extends AbstractC551380Ld7 implements InterfaceC551280Lcx {
    public abstract void LJIL(C551300Lcz c551300Lcz);

    public void LJJ(C551240Lct scaleConfig) {
        Intrinsics.checkNotNullParameter(scaleConfig, "scaleConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        return false;
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // X.AbstractC551380Ld7
    public final void LJIJJ() {
        LJJI(LJIILL().getConfig().LIZ.LJII);
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    public final void LJJI(InterfaceC551310Ld0 transitionStyle) {
        Intrinsics.checkNotNullParameter(transitionStyle, "transitionStyle");
        if (transitionStyle instanceof C551240Lct) {
            LJJ((C551240Lct) transitionStyle);
            return;
        }
        if (transitionStyle instanceof C551300Lcz) {
            LJIL((C551300Lcz) transitionStyle);
        } else if (transitionStyle instanceof AbstractC551380Ld7) {
            ((AbstractC551380Ld7) transitionStyle).LJIJJ();
        } else {
            LJIILL().getActivity().overridePendingTransition(R.anim.__res_0x7f0101ce, R.anim.__res_0x7f0101cf);
        }
    }
}
