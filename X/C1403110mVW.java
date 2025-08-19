package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.viewmodel.MomentFeedVideoStateViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mVW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403110mVW implements InterfaceC1402700mUr {
    public final Function0<Fragment> LIZ;

    @Override // X.InterfaceC1402700mUr
    public final InterfaceC1403140mVZ LIZJ() {
        FragmentActivity fragmentActivityLJII = LJII();
        if (fragmentActivityLJII != null) {
            return C1300080jpL.LIZ(fragmentActivityLJII).a;
        }
        return null;
    }

    @Override // X.InterfaceC1402700mUr
    public final C1401370mSi LIZLLL() {
        FragmentActivity fragmentActivityLJII = LJII();
        if (fragmentActivityLJII != null) {
            return C1401330mSe.LIZ(fragmentActivityLJII);
        }
        return null;
    }

    @Override // X.InterfaceC1402700mUr
    public final InterfaceC1402970mVI LJ() {
        FragmentActivity fragmentActivityLJII = LJII();
        if (fragmentActivityLJII != null) {
            return C1300080jpL.LIZ(fragmentActivityLJII).b;
        }
        return null;
    }

    @Override // X.InterfaceC1402700mUr
    public final InterfaceC1402710mUs LJFF() {
        FragmentActivity fragmentActivityLJII = LJII();
        if (fragmentActivityLJII != null) {
            return C1300080jpL.LIZ(fragmentActivityLJII).c;
        }
        return null;
    }

    @Override // X.InterfaceC1402700mUr
    public final C1404270mXO LIZ() {
        Fragment fragmentLJIIIIZZ = LJIIIIZZ();
        if (fragmentLJIIIIZZ == null || !fragmentLJIIIIZZ.isAdded() || fragmentLJIIIIZZ.isDetached()) {
            return null;
        }
        return (C1404270mXO) ViewModelProviders.of(fragmentLJIIIIZZ).get(C1404270mXO.class);
    }

    @Override // X.InterfaceC1402700mUr
    public final C1396940mLZ LIZIZ() {
        Fragment fragmentLJIIIIZZ = LJIIIIZZ();
        if (fragmentLJIIIIZZ != null) {
            return (C1396940mLZ) ViewModelProviders.of(fragmentLJIIIIZZ).get(C1396940mLZ.class);
        }
        return null;
    }

    @Override // X.InterfaceC1402700mUr
    public final MomentFeedVideoStateViewModel LJI() {
        Fragment fragmentLJIIIIZZ = LJIIIIZZ();
        if (fragmentLJIIIIZZ != null) {
            return (MomentFeedVideoStateViewModel) ViewModelProviders.of(fragmentLJIIIIZZ).get(MomentFeedVideoStateViewModel.class);
        }
        return null;
    }

    public final FragmentActivity LJII() {
        Fragment fragmentInvoke = this.LIZ.invoke();
        if (fragmentInvoke != null) {
            return fragmentInvoke.getActivity();
        }
        return null;
    }

    public final Fragment LJIIIIZZ() {
        Fragment fragmentInvoke = this.LIZ.invoke();
        if (fragmentInvoke == null || !fragmentInvoke.isAdded() || fragmentInvoke.isDetached()) {
            return null;
        }
        return fragmentInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1403110mVW(Function0<? extends Fragment> feedFragmentProvider) {
        Intrinsics.checkNotNullParameter(feedFragmentProvider, "feedFragmentProvider");
        this.LIZ = feedFragmentProvider;
    }
}
