package X;

import Y.AObjectS182S0100000_46;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BMy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207971BMy implements InterfaceC2207221BKb {
    public FragmentActivity LIZ;
    public InterfaceC2207861BMn LIZIZ;
    public final C1BN5 LIZJ;
    public C2207941BMv LIZLLL;
    public final List<InterfaceC2207921BMt> LJ;
    public final AObjectS182S0100000_46 LJFF;
    public final C2207961BMx LJI;
    public Bundle LJII;
    public final C2207981BMz LJIIIIZZ;
    public final C1BN1 LJIIIZ;

    @Override // X.InterfaceC2207221BKb
    public final C2207911BMs LIZ() {
        return LJIIIIZZ(true);
    }

    @Override // X.InterfaceC2207221BKb
    public final C2207911BMs LIZLLL() {
        return this.LIZJ.LIZ;
    }

    @Override // X.InterfaceC2207221BKb
    public final InterfaceC2207861BMn getViewPager() {
        InterfaceC2207861BMn interfaceC2207861BMn = this.LIZIZ;
        if (interfaceC2207861BMn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            return null;
        }
        return interfaceC2207861BMn;
    }

    public final void LJIIIZ() {
        FragmentActivity fragmentActivity;
        InterfaceC2207861BMn interfaceC2207861BMn = this.LIZIZ;
        if (interfaceC2207861BMn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            interfaceC2207861BMn = null;
        }
        Context context = interfaceC2207861BMn.getContext();
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            Activity topActivity = ActivityStack.getTopActivity();
            Intrinsics.checkNotNull(topActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            fragmentActivity = (FragmentActivity) topActivity;
        }
        C1BNP c1bnp = C1BNP.LIZIZ;
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c1bnp.getClass();
            PLog.LJFF("CommonTabManager", "resetChildrenPage");
        }
        C2209381BSj c2209381BSj = C2209211BRs.LIZ(fragmentActivity).g;
        C2207911BMs c2207911BMs = this.LIZJ.LIZ;
        C2208691BPs c2208691BPs = C2208691BPs.LIZ;
        String str = c2207911BMs.LIZ;
        c2208691BPs.getClass();
        String parent = C2208691BPs.LJ(str);
        c2209381BSj.getClass();
        Intrinsics.checkNotNullParameter(parent, "parent");
        C2209401BSl c2209401BSlLIZIZ = c2209381BSj.LIZIZ.LIZIZ(parent);
        if (c2209401BSlLIZIZ != null) {
            c2209401BSlLIZIZ.LJFF = null;
            c2209401BSlLIZIZ.LJIIIZ = null;
            ((ArrayList) c2209401BSlLIZIZ.LJ).clear();
        }
        c2209381BSj.LJ(parent, this.LJIIIZ);
        Iterator it = ((ArrayList) this.LIZJ.LIZ.LIZJ).iterator();
        while (it.hasNext()) {
            C2207911BMs c2207911BMs2 = (C2207911BMs) it.next();
            C2208691BPs c2208691BPs2 = C2208691BPs.LIZ;
            String str2 = c2207911BMs2.LIZ;
            c2208691BPs2.getClass();
            c2209381BSj.LIZIZ(-1, parent, C2208691BPs.LJ(str2), true, false);
        }
    }

    @Override // X.InterfaceC2207221BKb
    public final void destroy() {
        C782350Ufm viewModel;
        C2207941BMv c2207941BMv;
        C1BQV c1bqv;
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy(), ");
        sb.append(this.LIZJ.LIZ.LIZ);
        sb.append(' ');
        sb.append(this);
        c1btg.LIZLLL("CommonTabManager", StringBuilderCache.release(sb));
        Iterator it = ((ArrayList) this.LIZJ.LIZ.LIZJ).iterator();
        while (it.hasNext()) {
            C1BN7 c1bn7 = ((C2207911BMs) it.next()).LJI;
            if ((c1bn7 instanceof C1BQV) && (c1bqv = (C1BQV) c1bn7) != null) {
                C1BQV.LJJIJIL(c1bqv);
            }
        }
        this.LIZJ.LIZ.LJ("CommonTabManager_destroy");
        if (!C2250271Cve.LIZIZ.LJJII() && (c2207941BMv = this.LIZLLL) != null) {
            c2207941BMv.notifyDataSetChanged();
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null) {
            AObjectS182S0100000_46 observer = this.LJFF;
            Intrinsics.checkNotNullParameter(observer, "observer");
            LiveData liveData = (LiveData) ((LinkedHashMap) viewModel.e).get("HOME");
            if (liveData != null) {
                liveData.removeObserver(observer);
            }
        }
    }

    @Override // X.InterfaceC2207221BKb
    public final void LIZJ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.LIZ = fragmentActivity;
    }

    @Override // X.InterfaceC2207221BKb
    public final void LJ(InterfaceC2207921BMt tabChangeListener) {
        Intrinsics.checkNotNullParameter(tabChangeListener, "tabChangeListener");
        ((ArrayList) this.LJ).remove(tabChangeListener);
    }

    @Override // X.InterfaceC2207221BKb
    public final void LJFF(InterfaceC2207921BMt tabChangeListener) {
        Intrinsics.checkNotNullParameter(tabChangeListener, "tabChangeListener");
        ((ArrayList) this.LJ).add(tabChangeListener);
    }

    public final C2207911BMs LJIIIIZZ(boolean z) {
        InterfaceC2207861BMn interfaceC2207861BMn;
        C2207911BMs c2207911BMs = this.LIZJ.LIZ.LIZLLL;
        if (c2207911BMs == null && z && (interfaceC2207861BMn = this.LIZIZ) != null) {
            return this.LIZJ.LIZ.LIZIZ(interfaceC2207861BMn.getCurrentItem());
        }
        return c2207911BMs;
    }

    @Override // X.InterfaceC2207221BKb
    public final Fragment getFragment(int i) {
        C2207941BMv c2207941BMv;
        Object obj = null;
        if (this.LIZIZ != null && (c2207941BMv = this.LIZLLL) != null && i >= 0) {
            Intrinsics.checkNotNull(c2207941BMv);
            if (i < c2207941BMv.getCount()) {
                C2207941BMv c2207941BMv2 = this.LIZLLL;
                Intrinsics.checkNotNull(c2207941BMv2);
                Object obj2 = this.LIZIZ;
                if (obj2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                } else {
                    obj = obj2;
                }
                return c2207941BMv2.getItem(i, (ViewGroup) obj);
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1BMx] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1BN1] */
    public C2207971BMy(C2207911BMs rootNode) {
        Intrinsics.checkNotNullParameter(rootNode, "rootNode");
        this.LJ = new ArrayList();
        this.LJFF = new AObjectS182S0100000_46(this, 245);
        this.LJI = new ViewPager.OnPageChangeListener() { // from class: X.1BMx
            public boolean a;

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                String str;
                C1BN7 c1bn7;
                Object objCreateFailure;
                String str2;
                C1BN7 c1bn72;
                C1BNP c1bnp = C1BNP.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageSelected, position: ");
                sb.append(i);
                String strRelease = StringBuilderCache.release(sb);
                if (!HpHomeLogPerformanceOptExp.LIZ()) {
                    c1bnp.getClass();
                    PLog.LJFF("CommonTabManager", strRelease);
                }
                Bundle bundle = this.b.LJII;
                Map<String, String> mapLIZ = C1BOT.LIZ(bundle);
                String str3 = (String) ((LinkedHashMap) mapLIZ).get("enterType");
                if (str3 == null) {
                    str3 = "";
                }
                C2207911BMs c2207911BMsLJIIIIZZ = this.b.LJIIIIZZ(false);
                if (c2207911BMsLJIIIIZZ != null && (c1bn72 = c2207911BMsLJIIIIZZ.LJI) != null) {
                    c1bn72.LJIJ(bundle);
                    if (C1BTA.LIZIZ.LJJIIJ(c1bn72.tabId())) {
                        c1bn72.LJIILIIL(str3, mapLIZ);
                    } else {
                        c1bn72.LJJ(bundle, str3);
                    }
                }
                C2207971BMy c2207971BMy = this.b;
                Iterator it = ((ArrayList) c2207971BMy.LJ).iterator();
                while (it.hasNext()) {
                    InterfaceC2207921BMt interfaceC2207921BMt = (InterfaceC2207921BMt) it.next();
                    C2207911BMs c2207911BMsLJIIIIZZ2 = c2207971BMy.LJIIIIZZ(false);
                    if (c2207911BMsLJIIIIZZ2 != null) {
                        int i2 = c2207911BMsLJIIIIZZ2.LJ;
                        C2207911BMs c2207911BMsLIZIZ = c2207971BMy.LIZJ.LIZ.LIZIZ(i);
                        if (c2207911BMsLIZIZ == null || (str2 = c2207911BMsLIZIZ.LIZ) == null) {
                            str2 = "";
                        }
                        interfaceC2207921BMt.LIZIZ(i2, str2);
                    }
                }
                C2207971BMy c2207971BMy2 = this.b;
                if (i < ((ArrayList) c2207971BMy2.LIZJ.LIZ.LIZJ).size()) {
                    C2207911BMs c2207911BMs = c2207971BMy2.LIZJ.LIZ;
                    c2207911BMs.LIZLLL = (C2207911BMs) ((ArrayList) c2207911BMs.LIZJ).get(i);
                }
                Activity currentActivity = this.b.LIZ;
                if (currentActivity == null) {
                    currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                }
                if (currentActivity instanceof FragmentActivity) {
                    try {
                        C2209371BSi.LJ(C2209211BRs.LIZ((FragmentActivity) currentActivity).f, this.b.LIZJ.LIZ.LIZ, i);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.commontab.CommonTabManagerInnerProxy$pageChangeListener$1", "opagsel1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    C2207971BMy c2207971BMy3 = this.b;
                    if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                        Throwable th2 = new Throwable();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(c2207971BMy3.LIZJ.LIZ.LIZ);
                        sb2.append(" CommonTabManager onPageSelected.");
                        Ensure.ensureNotReachHereWithLogType("CommonTabManager", th2, StringBuilderCache.release(sb2));
                    }
                    Result.m1865boximpl(objCreateFailure);
                } else {
                    CrashlyticsWrapper.catchException(new RuntimeException("推荐双列CommonTabManager activity 为null"));
                }
                C2207911BMs c2207911BMsLJIIIIZZ3 = this.b.LJIIIIZZ(false);
                if (c2207911BMsLJIIIIZZ3 != null && (c1bn7 = c2207911BMsLJIIIIZZ3.LJI) != null) {
                    c1bn7.LJIILL(bundle);
                    if (this.a) {
                        if (C1BTA.LIZIZ.LJJIIJ(c1bn7.tabId())) {
                            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                            if (topTabAbility != null) {
                                topTabAbility.onEnterMob(c1bn7.tabId(), mapLIZ, str3);
                            }
                        } else {
                            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                            if (topTabAbility2 != null) {
                                topTabAbility2.onEnter(c1bn7.tabId(), bundle, str3);
                            }
                        }
                    }
                }
                C2207971BMy c2207971BMy4 = this.b;
                Iterator it2 = ((ArrayList) c2207971BMy4.LJ).iterator();
                while (it2.hasNext()) {
                    InterfaceC2207921BMt interfaceC2207921BMt2 = (InterfaceC2207921BMt) it2.next();
                    C2207911BMs c2207911BMsLIZIZ2 = c2207971BMy4.LIZJ.LIZ.LIZIZ(i);
                    if (c2207911BMsLIZIZ2 == null || (str = c2207911BMsLIZIZ2.LIZ) == null) {
                        str = "";
                    }
                    interfaceC2207921BMt2.LIZ(str);
                }
                this.a = true;
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                if (!this.a && i == 0 && f == 0.0f && i2 == 0) {
                    C1BNP c1bnp = C1BNP.LIZIZ;
                    if (!HpHomeLogPerformanceOptExp.LIZ()) {
                        c1bnp.getClass();
                        PLog.LJFF("CommonTabManager", "onPageScrolled, landing position 0, dispatch onPageSelected.");
                    }
                    onPageSelected(i);
                }
            }
        };
        this.LJIIIIZZ = new C2207981BMz(this);
        this.LJIIIZ = new InterfaceC2209461BSr() { // from class: X.1BN1
            @Override // X.InterfaceC2209461BSr
            public final String zg() {
                return null;
            }

            @Override // X.InterfaceC2209461BSr
            public final boolean V6(int i, Bundle args) {
                Intrinsics.checkNotNullParameter(args, "args");
                return this.a.LJIIIIZZ.switchToTab(i, args);
            }

            @Override // X.InterfaceC2209461BSr
            public final boolean Da(Bundle args, String to) {
                Intrinsics.checkNotNullParameter(to, "to");
                Intrinsics.checkNotNullParameter(args, "args");
                C2207981BMz c2207981BMz = this.a.LJIIIIZZ;
                C2208691BPs.LIZ.getClass();
                String strLIZLLL = C2208691BPs.LIZLLL(to);
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                return c2207981BMz.switchToTab(strLIZLLL, args);
            }
        };
        C2207981BMz tabSwitcher = this.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(tabSwitcher, "tabSwitcher");
        rootNode.LJII = new WeakReference<>(tabSwitcher);
        this.LIZJ = new C1BN5(rootNode);
    }

    @Override // X.InterfaceC2207221BKb
    public final void LJJZ(String str) {
        if (!C2250271Cve.LIZIZ.LJJII() || this.LIZIZ == null) {
            return;
        }
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyDataSetChanged(), ");
        sb.append(this.LIZJ.LIZ.LIZ);
        sb.append(' ');
        sb.append(this);
        c1btg.LIZLLL("CommonTabManager", StringBuilderCache.release(sb));
        Iterator it = ((ArrayList) this.LIZJ.LIZ.LIZJ).iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(((C2207911BMs) it.next()).LIZ, str)) {
                if (i2 >= 0) {
                    i = i2;
                }
            } else {
                i2++;
            }
        }
        LJIIIZ();
        C2207911BMs c2207911BMs = this.LIZJ.LIZ;
        c2207911BMs.LIZLLL = c2207911BMs.LIZIZ(i);
        C2207941BMv c2207941BMv = this.LIZLLL;
        if (c2207941BMv != null) {
            c2207941BMv.notifyDataSetChanged();
        }
    }

    @Override // X.InterfaceC2207221BKb
    public final void LJII(InterfaceC2207861BMn viewPager, FragmentManager fm) {
        IHomeBottomTabAbility bottomTabAbility;
        C782350Ufm viewModel;
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.LIZIZ = viewPager;
        InterfaceC2207861BMn interfaceC2207861BMn = null;
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            InterfaceC2207861BMn interfaceC2207861BMn2 = this.LIZIZ;
            if (interfaceC2207861BMn2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                interfaceC2207861BMn2 = null;
            }
            mPFTabChangeAbility.Un0(interfaceC2207861BMn2, this.LIZJ.LIZ.LIZ);
        }
        InterfaceC2207861BMn interfaceC2207861BMn3 = this.LIZIZ;
        if (interfaceC2207861BMn3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            interfaceC2207861BMn3 = null;
        }
        interfaceC2207861BMn3.removeOnPageChangeListener(this.LJI);
        InterfaceC2207861BMn interfaceC2207861BMn4 = this.LIZIZ;
        if (interfaceC2207861BMn4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            interfaceC2207861BMn4 = null;
        }
        interfaceC2207861BMn4.addOnPageChangeListener(this.LJI);
        this.LIZLLL = new C2207941BMv(this, fm);
        InterfaceC2207861BMn interfaceC2207861BMn5 = this.LIZIZ;
        if (interfaceC2207861BMn5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            interfaceC2207861BMn = interfaceC2207861BMn5;
        }
        C2207941BMv c2207941BMv = this.LIZLLL;
        Intrinsics.checkNotNull(c2207941BMv);
        interfaceC2207861BMn.setAdapter(c2207941BMv);
        if ((viewPager.getContext() instanceof FragmentActivity) && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null && (viewModel = bottomTabAbility.getViewModel()) != null) {
            Context context = viewPager.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            ComponentActivity owner = (ComponentActivity) context;
            AObjectS182S0100000_46 observer = this.LJFF;
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(observer, "observer");
            LinkedHashMap linkedHashMap = (LinkedHashMap) viewModel.e;
            Object mutableLiveData = linkedHashMap.get("HOME");
            if (mutableLiveData == null) {
                mutableLiveData = new MutableLiveData();
                linkedHashMap.put("HOME", mutableLiveData);
            }
            LiveData liveData = (LiveData) mutableLiveData;
            liveData.removeObserver(observer);
            liveData.observe(owner, observer);
        }
        LJIIIZ();
    }

    @Override // X.InterfaceC2207221BKb
    public final void LJI(Context context, C2207951BMw tabItem, Bundle bundle) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabItem, "tabItem");
        if (!C2250271Cve.LIZIZ.LJJII()) {
            return;
        }
        C2207911BMs c2207911BMsLIZ = this.LIZJ.LIZ(context, tabItem);
        if (c2207911BMsLIZ != null) {
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZJ.LIZ.LIZ);
            sb.append(" bindChildNode ");
            sb.append(c2207911BMsLIZ.LIZ);
            c1btg.LIZLLL("CommonTabManager", StringBuilderCache.release(sb));
            c2207911BMsLIZ.LIZIZ = this.LIZJ.LIZ;
            C1BN7 c1bn7 = c2207911BMsLIZ.LJI;
            if (c1bn7 != null) {
                c1bn7.LIZ(bundle);
            }
        }
        C1BTG c1btg2 = C1BTG.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZJ.LIZ.LIZ);
        sb2.append(" child count ");
        sb2.append(((ArrayList) this.LIZJ.LIZ.LIZJ).size());
        c1btg2.LIZLLL("CommonTabManager", StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC2207221BKb
    public final void LIZIZ(Context context, List<C2207951BMw> tabItemList, Bundle bundle) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabItemList, "tabItemList");
        Iterator it = ((ArrayList) tabItemList).iterator();
        while (it.hasNext()) {
            C2207911BMs c2207911BMsLIZ = this.LIZJ.LIZ(context, (C2207951BMw) it.next());
            if (c2207911BMsLIZ != null) {
                C1BTG c1btg = C1BTG.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZJ.LIZ.LIZ);
                sb.append(" bindChildNode ");
                sb.append(c2207911BMsLIZ.LIZ);
                c1btg.LIZLLL("CommonTabManager", StringBuilderCache.release(sb));
                c2207911BMsLIZ.LIZIZ = this.LIZJ.LIZ;
                C1BN7 c1bn7 = c2207911BMsLIZ.LJI;
                if (c1bn7 != null) {
                    c1bn7.LIZ(bundle);
                }
            }
        }
        C1BTG c1btg2 = C1BTG.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZJ.LIZ.LIZ);
        sb2.append(" child count ");
        sb2.append(((ArrayList) this.LIZJ.LIZ.LIZJ).size());
        c1btg2.LIZLLL("CommonTabManager", StringBuilderCache.release(sb2));
        C2207941BMv c2207941BMv = this.LIZLLL;
        if (c2207941BMv != null) {
            c2207941BMv.notifyDataSetChanged();
        }
    }
}
