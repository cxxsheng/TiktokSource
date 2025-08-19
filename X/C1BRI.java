package X;

import androidx.activity.result.ActivityResultCaller;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.HpFragmentDelayPageSelectedLoadDelay;
import com.ss.android.ugc.aweme.experiment.HpTabFragLastTabNotLoadFix;
import com.ss.android.ugc.aweme.experiment.HpTopTabFragLoadAvoid;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotGestureController;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotManager;
import com.ss.android.ugc.aweme.homepage.experiment.HpTabFragmentDuplicateAddCheck;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1BRI, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BRI implements InterfaceC1660210tCC {
    public final int a;
    public Function0<Unit> b;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public final FlippableViewPager k;
    public boolean l;
    public int c = -1;
    public boolean d = true;
    public float i = -1.0f;
    public final List<Function0<Unit>> j = new ArrayList();

    @Override // X.InterfaceC1660210tCC
    public final String getListenerId() {
        return "DummyPlaceHolder";
    }

    public final void LIZIZ() {
        InterfaceC1676750tcs interfaceC1676750tcs;
        if (!this.e) {
            return;
        }
        this.e = false;
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetTabBg position:");
        sb.append(this.a);
        c1btg.LIZLLL("DummyPlaceHolder", StringBuilderCache.release(sb));
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        C1BRK homepageContainerAbility = ezHomePage.getHomepageContainerAbility();
        if (homepageContainerAbility != null) {
            homepageContainerAbility.ca0();
        }
        if (this.g) {
            this.g = false;
            InterfaceC1676770tcu mainFragmentAbility = ezHomePage.getMainFragmentAbility();
            ActivityResultCaller activityResultCallerSY0 = null;
            if (mainFragmentAbility != null) {
                activityResultCallerSY0 = mainFragmentAbility.SY0();
            }
            if ((activityResultCallerSY0 instanceof InterfaceC1676750tcs) && (interfaceC1676750tcs = (InterfaceC1676750tcs) activityResultCallerSY0) != null) {
                interfaceC1676750tcs.GH(false);
            }
        }
    }

    public C1BRI(int i) {
        FlippableViewPager viewPager;
        this.a = i;
        C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
        if (iMFViewPagerAbility != null) {
            viewPager = iMFViewPagerAbility.getViewPager();
        } else {
            viewPager = null;
        }
        this.k = viewPager;
        if (viewPager != null) {
            if (viewPager.V1 == null) {
                viewPager.V1 = new ArrayList();
            }
            ((ArrayList) viewPager.V1).add(0, this);
        }
        this.l = true;
    }

    public final void LIZ(String str) {
        if (HpTabFragmentDuplicateAddCheck.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("printStackTraceWhenAddFragment setTabFragLoadTrigger add fragment, targetPosition: ");
            sb.append(this.a);
            sb.append(", tag: ");
            sb.append(str);
            ALog.e("DummyPlaceHolder", StringBuilderCache.release(sb));
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("printStackTraceWhenAddFragment setTabFragLoadTrigger add fragmentm, targetPosition: ");
            sb2.append(this.a);
            sb2.append(", tag: ");
            sb2.append(str);
            c1btg.LIZ("DummyPlaceHolder", StringBuilderCache.release(sb2));
        }
    }

    public final void LIZJ(int i) {
        InterfaceC1676750tcs interfaceC1676750tcs;
        if (!this.e && this.a == i) {
            this.e = true;
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setTargetTabBg position:");
            sb.append(i);
            c1btg.LIZLLL("DummyPlaceHolder", StringBuilderCache.release(sb));
            if (((Number) HpTopTabFragLoadAvoid.LIZ.getValue()).intValue() == 2) {
                SnapShotManager.LIZ().LIZ(SnapShotGestureController.QuitAction.TOP_TAB_BACKGROUND_AVOID);
            }
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            C1BRK homepageContainerAbility = ezHomePage.getHomepageContainerAbility();
            if (homepageContainerAbility != null) {
                homepageContainerAbility.MD(i);
            }
            InterfaceC1676770tcu mainFragmentAbility = ezHomePage.getMainFragmentAbility();
            ActivityResultCaller activityResultCallerSY0 = null;
            if (mainFragmentAbility != null) {
                activityResultCallerSY0 = mainFragmentAbility.SY0();
            }
            if ((activityResultCallerSY0 instanceof InterfaceC1676750tcs) && (interfaceC1676750tcs = (InterfaceC1676750tcs) activityResultCallerSY0) != null) {
                this.g = true;
                interfaceC1676750tcs.GH(true);
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        int iCurrentTabPosition;
        LifecycleOwner mainActivityLifecycleOwner;
        if (this.h) {
            return;
        }
        if (i == 0) {
            FlippableViewPager flippableViewPager = this.k;
            if (flippableViewPager != null && this.a == flippableViewPager.getCurrentItem() && (mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner()) != null) {
                C788130Up6.LIZ.getClass();
                InterfaceC2208901BQn interfaceC2208901BQn = (InterfaceC2208901BQn) C788130Up6.LJFF(InterfaceC2208901BQn.class, mainActivityLifecycleOwner);
                if (interfaceC2208901BQn != null) {
                    interfaceC2208901BQn.qV(this.a, true);
                }
            }
            LIZ("onPageScrollStateChanged");
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                iCurrentTabPosition = topTabAbility.currentTabPosition();
            } else {
                iCurrentTabPosition = -1;
            }
            LIZLLL(iCurrentTabPosition, "PageScrollStateChanged");
            LIZIZ();
        }
        this.c = i;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(final int i) {
        if (this.h) {
            return;
        }
        if (i == this.a && this.b != null) {
            LIZJ(i);
        }
        if (((Boolean) HpFragmentDelayPageSelectedLoadDelay.LIZ.getValue()).booleanValue() && this.c == 2) {
            return;
        }
        LIZ("onPageSelected");
        if (this.c == 0) {
            LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
            if (mainActivityLifecycleOwner != null) {
                C788130Up6.LIZ.getClass();
                InterfaceC2208901BQn interfaceC2208901BQn = (InterfaceC2208901BQn) C788130Up6.LJFF(InterfaceC2208901BQn.class, mainActivityLifecycleOwner);
                if (interfaceC2208901BQn != null) {
                    interfaceC2208901BQn.qV(i, false);
                }
            }
            LIZLLL(i, "onPageSelected");
            LIZIZ();
            return;
        }
        if (i != this.a) {
            return;
        }
        LifecycleOwner mainActivityLifecycleOwner2 = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if (mainActivityLifecycleOwner2 != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC2208901BQn interfaceC2208901BQn2 = (InterfaceC2208901BQn) C788130Up6.LJFF(InterfaceC2208901BQn.class, mainActivityLifecycleOwner2);
            if (interfaceC2208901BQn2 != null) {
                interfaceC2208901BQn2.qV(i, false);
            }
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BRJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZLLL(i, "onPageSelected");
                this.a.LIZIZ();
            }
        });
    }

    public final void LIZLLL(int i, String str) {
        if (this.b != null && this.a == i) {
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("triggerLoad from:");
            sb.append(str);
            sb.append(", targetPosition:");
            sb.append(this.a);
            sb.append(", this:");
            sb.append(this);
            c1btg.LIZLLL("DummyPlaceHolder", StringBuilderCache.release(sb));
            Function0<Unit> function0 = this.b;
            if (function0 != null) {
                function0.invoke();
            }
            this.b = null;
            Iterator it = ((ArrayList) this.j).iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
            ((ArrayList) this.j).clear();
            this.f = false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        boolean z;
        if (this.k == null || this.h) {
            return;
        }
        Lazy lazy = HpTabFragLastTabNotLoadFix.LIZ;
        if (((Boolean) HpTabFragLastTabNotLoadFix.LIZ.getValue()).booleanValue() && this.l && this.a == 0 && i == 0 && Float.compare(f, 0.0f) == 0 && i2 == 0) {
            onPageSelected(0);
        }
        this.l = false;
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.i = -1.0f;
            return;
        }
        if (this.i == -1.0f) {
            this.i = f;
        }
        float f2 = this.i;
        if (f == f2) {
            return;
        }
        if (f - f2 > 0.0f && f >= 0.1f) {
            i++;
        } else if (f - f2 >= 0.0f || 1 - f < 0.1f) {
            return;
        }
        if (i >= 0) {
            LIZJ(i);
        }
    }
}
