package X;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.strategy.NearbyPinComponentStrategyViewModel;
import com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.topguide.TopGuideTriggerType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981690bXo extends RecyclerView.OnScrollListener implements InterfaceC981920bYB {
    public final NearbyContainerViewModel a;
    public final InterfaceC981800bXz b;
    public final Fragment c;
    public final NearbyPinComponentStrategyViewModel d;
    public int e;
    public volatile boolean f;
    public volatile boolean g;
    public final C981680bXn h;

    @Override // X.InterfaceC981920bYB
    public final String getName() {
        return "scroll";
    }

    @Override // X.InterfaceC981920bYB
    public final int getPriority() {
        return TopGuideTriggerType.Scroll.getValue();
    }

    @Override // X.InterfaceC981920bYB
    public final void reset() {
        this.f = false;
        this.g = false;
    }

    @Override // X.InterfaceC981920bYB
    public final void LJJIJ() {
        if (this.g) {
            InterfaceC983030bZy guideConfig = this.a.getGuideConfig();
            if (guideConfig != null) {
                this.a.setLifeGuideActType("homepage_life_slide");
                this.b.LIZIZ(guideConfig, "homepage_life_slide", null);
                this.f = true;
                this.a.setGuideConfig(null);
            }
            this.f = false;
        }
    }

    @Override // X.InterfaceC981920bYB
    public final void start() {
        C981140bWv c981140bWvIV;
        InterfaceC981650bXk interfaceC981650bXkLIZ;
        Fragment fragment = this.c;
        if ((fragment instanceof NearbyC2BaseFragment) && fragment != null) {
            InterfaceC980900bWX interfaceC980900bWXLIZIZ = C984700bcf.LIZIZ.LIZIZ(((NearbyC2BaseFragment) fragment).GV());
            if (interfaceC980900bWXLIZIZ != null) {
                interfaceC980900bWXLIZIZ.LJLZ(this);
            }
            NearbyC2BaseFragment nearbyC2BaseFragment = (NearbyC2BaseFragment) this.c;
            if (nearbyC2BaseFragment != null && (c981140bWvIV = nearbyC2BaseFragment.IV()) != null && (interfaceC981650bXkLIZ = c981140bWvIV.LIZ()) != null) {
                interfaceC981650bXkLIZ.LJIIIIZZ(this.h);
            }
        }
    }

    @Override // X.InterfaceC981920bYB
    public final void stop() {
        C981140bWv c981140bWvIV;
        InterfaceC981650bXk interfaceC981650bXkLIZ;
        Fragment fragment = this.c;
        if ((fragment instanceof NearbyC2BaseFragment) && fragment != null) {
            InterfaceC980900bWX interfaceC980900bWXLIZIZ = C984700bcf.LIZIZ.LIZIZ(((NearbyC2BaseFragment) fragment).GV());
            if (interfaceC980900bWXLIZIZ != null) {
                interfaceC980900bWXLIZIZ.removeScrollListener(this);
            }
            NearbyC2BaseFragment nearbyC2BaseFragment = (NearbyC2BaseFragment) this.c;
            if (nearbyC2BaseFragment != null && (c981140bWvIV = nearbyC2BaseFragment.IV()) != null && (interfaceC981650bXkLIZ = c981140bWvIV.LIZ()) != null) {
                interfaceC981650bXkLIZ.LIZ(this.h);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && this.f) {
            this.g = true;
            this.d.Yk1(this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 != this.e && !this.f) {
            this.f = true;
        }
        this.e = i2;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0bXn] */
    public C981690bXo(NearbyContainerViewModel containerVM, InterfaceC981800bXz trigger, Fragment fragment, NearbyPinComponentStrategyViewModel strategyVm) {
        Intrinsics.checkNotNullParameter(containerVM, "containerVM");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(strategyVm, "strategyVm");
        this.a = containerVM;
        this.b = trigger;
        this.c = fragment;
        this.d = strategyVm;
        this.h = new AppBarStateChangeListener() { // from class: X.0bXn
            @Override // com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener
            public final void LIZ(AppBarLayout appBarLayout, AppBarStateChangeListener.State state, int i) {
                Intrinsics.checkNotNullParameter(state, "state");
            }
        };
    }
}
