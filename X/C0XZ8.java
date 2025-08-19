package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.profile.experiment.ProfileDisableShakeButtonOpt;
import com.ss.android.ugc.aweme.profile.fansshake.FansShakeView;
import com.ss.android.ugc.aweme.profile.model.UrgeStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.titlebar.MoleInfo;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.view.UnClickableFrameLayout;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XZ8, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XZ8 extends C0XZ1 {
    public UnClickableFrameLayout e;
    public FansShakeView f;
    public String g = "";

    public final void onUrgeEvent(C194759111m c194759111m) {
    }

    @Override // X.C0XZ1
    public final MoleInfo LJ() {
        return MoleInfo.FANS_SHAKE;
    }

    @Override // X.C0XZ1
    public final View LJIIIZ() {
        return this.e;
    }

    @Override // X.C0XZ1
    public final boolean LIZ() {
        Boolean boolValueOf;
        if (((Boolean) ProfileDisableShakeButtonOpt.LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (this.d != null) {
            boolValueOf = Boolean.valueOf(C19270310Kk.LIZIZ.LJ());
        } else {
            boolValueOf = null;
        }
        boolean zLIZIZ = C098S.LIZIZ(boolValueOf);
        if (!LJIILJJIL() || !zLIZIZ) {
            return true;
        }
        return C194969119o.LIZIZ.LIZJ(this.c);
    }

    @Override // X.C0XZ1
    public final void LJIJ() {
        FragmentManager childFragmentManager;
        FansShakeView fansShakeView = this.f;
        if (fansShakeView != null) {
            BasePandaFragment basePandaFragmentLJII = LJII();
            if (basePandaFragmentLJII != null) {
                childFragmentManager = basePandaFragmentLJII.getChildFragmentManager();
            } else {
                childFragmentManager = null;
            }
            fansShakeView.setChildFragmentManager(childFragmentManager);
            C1065250dia.LIZIZ(44, 44, this.f);
            fansShakeView.LIZJ(this.c, LJI().LJIILIIL(), LJI().LJIIJJI(), 0);
        }
    }

    @Override // X.C0XZ1
    public final void LJIILIIL() {
        int iLJIIZILJ;
        LiveData<C0XZ2> liveDataLJJI;
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        if (fragmentActivityLIZJ == null) {
            return;
        }
        this.f = new FansShakeView(fragmentActivityLIZJ, null);
        UnClickableFrameLayout unClickableFrameLayout = new UnClickableFrameLayout(fragmentActivityLIZJ, null);
        this.e = unClickableFrameLayout;
        if (ProfileLargeFontRefineExp.LIZ()) {
            iLJIIZILJ = ProfileLargeFontModeUtil.LIZ.LIZIZ(32, 2, 4);
        } else {
            ProfileLargeFontModeUtil.LIZ.getClass();
            iLJIIZILJ = ProfileLargeFontModeUtil.LJIIZILJ(32);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(unClickableFrameLayout, new ViewGroup.LayoutParams(-2, iLJIIZILJ));
        UnClickableFrameLayout unClickableFrameLayout2 = this.e;
        if (unClickableFrameLayout2 != null) {
            unClickableFrameLayout2.addView(this.f);
        }
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        if (iPadMultiScreenDelegate.LJI(LJI().LJIIL()) && !LJIILL() && (liveDataLJJI = iPadMultiScreenDelegate.LJJI(fragmentActivityLIZJ)) != null) {
            liveDataLJJI.observe(LJII(), new C511370Jum(new ALambdaS904S0100000_20(this, 279)));
        }
    }

    @Override // X.C0XZ1
    public final void LJIILLIIL(PandaEventViewModel.PageVisibleChangedEvent event) {
        FansShakeView fansShakeView;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.pageChangeBySwipOrPage == 0 && (fansShakeView = this.f) != null) {
            boolean z = LJI().i;
            User user = this.c;
            if (z) {
                if (fansShakeView.a != null && user != null) {
                    fansShakeView.LIZJ(user, fansShakeView.r, fansShakeView.q, 1);
                    return;
                }
                return;
            }
            if (fansShakeView.a == null) {
                return;
            }
            ObjectAnimator objectAnimator = fansShakeView.j;
            if (objectAnimator != null && objectAnimator.isRunning()) {
                fansShakeView.j.end();
            }
            AnimatorSet animatorSet = fansShakeView.i;
            if (animatorSet == null || !animatorSet.isRunning()) {
                return;
            }
            fansShakeView.i.end();
        }
    }

    @Override // X.C0XZ1
    public void onEvent(TitleBarEvent event, User user) {
        User user2;
        UrgeStruct urgeDetail;
        FansShakeView fansShakeView;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event, user);
        int i = C0XVT.LIZ[event.ordinal()];
        String uid = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (fansShakeView = this.f) != null) {
                    fansShakeView.setChildFragmentManager(null);
                    return;
                }
                return;
            }
            FansShakeView fansShakeView2 = this.f;
            if (fansShakeView2 != null) {
                fansShakeView2.LIZIZ();
                fansShakeView2.setVisibility(8);
            }
            this.g = "";
            return;
        }
        FansShakeView fansShakeView3 = this.f;
        if (fansShakeView3 == null) {
            return;
        }
        if (!LJIILJJIL()) {
            if (user != null) {
                uid = user.getUid();
            }
            if (TextUtils.equals(uid, this.g) && (user2 = this.c) != null && (urgeDetail = user2.getUrgeDetail()) != null) {
                urgeDetail.setUserUrged(1);
            }
        }
        fansShakeView3.LIZJ(user, LJI().LJIILIIL(), LJI().LJIIJJI(), 0);
    }
}
