package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.experiment.HpTabLoadingRefreshStyleExperiment;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BTy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2209791BTy implements InterfaceC202449143g {
    public final String LIZ = "AbsSwipeRefreshListener";
    public WeakReference<Fragment> LIZIZ;
    public int LIZJ;

    public abstract void LIZJ();

    public abstract void LIZLLL(float f, float f2);

    public abstract void LJ();

    public abstract void LJFF(boolean z);

    public abstract void LJI();

    public abstract void LJII();

    public abstract void LJIIIIZZ();

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndScrollBack() {
        LJIIIIZZ();
    }

    @Override // X.InterfaceC202449143g
    public final void onRefreshFinish() {
        LJ();
        this.LIZJ = 0;
    }

    @Override // X.InterfaceC202449143g
    public final void onRefreshStartManually() {
        if (HpTabLoadingRefreshStyleExperiment.LIZLLL() && !LIZIZ()) {
            return;
        }
        LJI();
        this.LIZJ = 1;
    }

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndRefresh() {
        if (HpTabLoadingRefreshStyleExperiment.LIZLLL() && !LIZIZ()) {
            LJIIIIZZ();
        } else {
            LJII();
            this.LIZJ = 1;
        }
    }

    public final boolean LIZIZ() {
        Fragment fragment;
        InterfaceC2209201BRr interfaceC2209201BRrUE;
        WeakReference<Fragment> weakReference = this.LIZIZ;
        Fragment fragment2 = null;
        if (weakReference != null) {
            fragment = weakReference.get();
        } else {
            fragment = null;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            int iCurrentTabPosition = topTabAbility.currentTabPosition();
            C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
            if (iMFViewPagerAbility != null && (interfaceC2209201BRrUE = iMFViewPagerAbility.UE()) != null) {
                fragment2 = interfaceC2209201BRrUE.getFragment(iCurrentTabPosition);
            }
        }
        if (!Intrinsics.areEqual(fragment, fragment2)) {
            String str = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isCurrentFragmentShow() return false, tabFragment = ");
            sb.append(fragment);
            sb.append(", selectedFragment = ");
            sb.append(fragment2);
            ALog.i(str, StringBuilderCache.release(sb));
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC202449143g
    public final void LIZ(boolean z) {
        LJFF(z);
        this.LIZJ = 0;
    }

    @Override // X.InterfaceC202449143g
    public final void onOverScroll(float f, float f2) {
        LIZLLL(f, f2);
    }
}
