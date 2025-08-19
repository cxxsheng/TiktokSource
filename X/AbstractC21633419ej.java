package X;

import Y.AObserverS272S0100000_44;
import Y.AObserverS276S0100000_50;
import android.view.KeyEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.api.interaction.ViewPagerFlingEndEvent;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19ej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21633419ej extends ViewModel {
    public final MutableLiveData<Pair<Boolean, String>> a;
    public final MutableLiveData<Integer> b;
    public final MutableLiveData<Triple<Integer, Float, Integer>> c;
    public final MutableLiveData<ViewPagerFlingEndEvent> d;
    public final NextLiveData<Pair<String, TabRouteConfig>> e;
    public final NextLiveData<String> f;
    public final MutableLiveData<InterfaceC21538819Ax> g;
    public final MutableLiveData<C19BR> h;
    public final MutableLiveData<Boolean> i;
    public String j;
    public final MutableLiveData<Triple<Integer, Float, Integer>> k;
    public final MutableLiveData<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Integer> f4537m;
    public InterfaceC21633519ek n;

    public abstract void Cl1(LifecycleOwner lifecycleOwner, Observer<Integer> observer);

    public abstract void Dl1(LifecycleOwner lifecycleOwner, Observer observer);

    public abstract int El1(String str);

    public abstract boolean Fl1(Observer<Integer> observer);

    public abstract void Gl1(String str, TabRouteConfig tabRouteConfig);

    public abstract void Hl1(TabRouteConfig tabRouteConfig, String str, boolean z);

    public abstract void Il1(String str, TabRouteConfig tabRouteConfig);

    @Deprecated(message = "use IHomePageRouteAbility.landTo() instead")
    public abstract void Jl1(int i, boolean z, TabRouteConfig tabRouteConfig);

    public abstract void Kl1(TabRouteConfig tabRouteConfig);

    public abstract void Ll1(TabRouteConfig tabRouteConfig);

    public abstract Fragment Yk1();

    public abstract int Zk1();

    public abstract int al1();

    public abstract String bl1();

    public abstract Fragment cl1();

    public abstract CommonPageFragment dl1(String str);

    public abstract CommonPageFragment el1(int i);

    public abstract Fragment fl1(String str);

    public abstract String getCurrentPagerName();

    public abstract String getPagerNameByIndex(int i);

    public abstract CommonPageFragment gl1();

    public abstract boolean isCurrentPager(String str);

    public abstract Integer jl1();

    public abstract int kl1(String str);

    public abstract boolean pl1(String str);

    public abstract void setShowPage(String str);

    public abstract void tl1(FragmentActivity fragmentActivity, AObserverS276S0100000_50 aObserverS276S0100000_50);

    public abstract void ul1(LifecycleOwner lifecycleOwner, Observer<Integer> observer);

    public abstract void vl1(LifecycleOwner lifecycleOwner, Observer observer, String str, boolean z);

    public abstract void wl1(FragmentActivity fragmentActivity, AObserverS276S0100000_50 aObserverS276S0100000_50);

    public abstract void zl1(LifecycleOwner lifecycleOwner, Observer<String> observer);

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.n = null;
        super.onCleared();
    }

    public final int hl1() {
        Integer value = this.b.getValue();
        if (value != null) {
            return value.intValue();
        }
        return 0;
    }

    public AbstractC21633419ej() {
        MutableLiveData<Pair<Boolean, String>> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        this.e = new NextLiveData<>();
        this.f = new NextLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
        this.f4537m = new MutableLiveData<>();
        if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            mutableLiveData.setValue(TuplesKt.to(Boolean.TRUE, "init"));
        } else {
            mutableLiveData.postValue(TuplesKt.to(Boolean.TRUE, "init"));
        }
    }

    public final void Nl1(int i) {
        this.b.setValue(Integer.valueOf(i));
    }

    public final void Pl1(C21538219Ar checker) {
        Intrinsics.checkNotNullParameter(checker, "checker");
        this.g.setValue(checker);
    }

    public final boolean ll1(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        CommonPageFragment commonPageFragmentDl1 = dl1(pageName);
        if (commonPageFragmentDl1 != null && commonPageFragmentDl1.handleBackPress()) {
            return true;
        }
        return false;
    }

    public final int il1(int i) {
        int iLIZ;
        String tabId;
        InterfaceC21633519ek interfaceC21633519ek = this.n;
        if (interfaceC21633519ek != null) {
            iLIZ = interfaceC21633519ek.LIZ(i);
        } else {
            iLIZ = 0;
        }
        C1BTA c1bta = C1BTA.LIZIZ;
        if (iLIZ == c1bta.LJIJI("homepage_hot_container")) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                tabId = topTabAbility.getTabId(i);
            } else {
                tabId = null;
            }
            return c1bta.LJIJI(tabId);
        }
        return iLIZ;
    }

    public final void Al1(LifecycleOwner owner, Observer<Integer> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.l.observe(owner, observer);
    }

    public final void Bl1(FragmentActivity owner, Observer observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.k.observe(owner, observer);
    }

    public final void rl1(LifecycleOwner owner, Observer<Integer> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.b.observe(owner, observer);
    }

    public final void sl1(LifecycleOwner owner, Observer<Triple<Integer, Float, Integer>> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.c.observe(owner, observer);
    }

    public final void xl1(FragmentActivity owner, Observer observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.observe(owner, observer);
    }

    public final void yl1(FragmentActivity owner, Observer observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.g.observe(owner, observer);
    }

    public final void Ol1(String caller, boolean z) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        this.a.setValue(TuplesKt.to(Boolean.valueOf(z), caller));
    }

    public final boolean ml1(int i, KeyEvent keyEvent) {
        CommonPageFragment commonPageFragmentDl1 = dl1("page_record");
        if (commonPageFragmentDl1 != null && commonPageFragmentDl1.onKeyDown(i, keyEvent)) {
            return true;
        }
        return false;
    }

    public final boolean nl1(int i, KeyEvent keyEvent) {
        CommonPageFragment commonPageFragmentDl1 = dl1("page_record");
        if (commonPageFragmentDl1 != null && commonPageFragmentDl1.onKeyLongPress(i, keyEvent)) {
            return true;
        }
        return false;
    }

    public final boolean ol1(int i, KeyEvent keyEvent) {
        CommonPageFragment commonPageFragmentDl1 = dl1("page_record");
        if (commonPageFragmentDl1 != null && commonPageFragmentDl1.onKeyUp(i, keyEvent)) {
            return true;
        }
        return false;
    }

    public final void ql1(LifecycleOwner owner, Observer<String> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.e.observe(owner, new AObserverS272S0100000_44(observer, 39));
    }

    public final void Ml1(float f, int i, int i2) {
        this.c.setValue(new Triple<>(Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)));
    }
}
