package X;

import O.O;
import X.C0XF5;
import X.C0XHH;
import X.C1BQX;
import X.C853060XRt;
import Y.AObjectS158S0100000_20;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle;
import com.ss.android.ugc.aweme.sidebar.LiteComponentManager;
import com.ss.android.ugc.aweme.sidebar.bubble.BaseSideBarBubbleManager;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0XRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853060XRt implements C0XJ0, C0XS1, C0XFV {
    public final Fragment a;
    public final C0XPU b;
    public final LiteComponentManager<BaseSideBarCellComponent> c;
    public final Lazy d;
    public final Lazy e;
    public int f;
    public int g;
    public final HomeSideBarContainerViewModel h;
    public C853090XRw i;

    @Override // X.C0XS1
    public final void LJIJ() {
        this.i = null;
    }

    @Override // X.C0XJ0
    public final String LJI() {
        return this.b.LJI();
    }

    @Override // X.C0XJ0
    public final String LJIIL() {
        return this.b.LJIIL();
    }

    @Override // X.C0XJ0
    public final String LJJIIJZLJL() {
        return this.b.LJIILJJIL();
    }

    @Override // X.C0XJ0
    public final long LJJJJIZL() {
        return this.b.LJIILL();
    }

    @Override // X.C0XJ0
    public final String getEnterFrom() {
        return this.b.getEnterFrom();
    }

    @Override // X.C0XJ0
    public final String getEnterMethod() {
        return this.b.getEnterMethod();
    }

    @Override // X.C0XJ0
    public final boolean LJJIIZI() {
        if (LIZ("recently_apps") != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0XS1
    public final void LJJIJIL() {
        C853090XRw c853090XRw = this.i;
        this.i = null;
        if (c853090XRw != null) {
            LJJIJLIJ(c853090XRw.LIZ, c853090XRw.LIZIZ, c853090XRw.LIZJ, c853090XRw.LIZLLL);
        }
    }

    @Override // X.C0XJ0
    public final C0XOJ LJJIL() {
        BaseSideBarBubbleManager baseSideBarBubbleManager = (BaseSideBarBubbleManager) this.d.getValue();
        baseSideBarBubbleManager.getClass();
        return new C0XOJ(baseSideBarBubbleManager.LJI, baseSideBarBubbleManager.LJ, baseSideBarBubbleManager.LJFF);
    }

    public final boolean LIZIZ() {
        AbstractC21633419ej abstractC21633419ej = (AbstractC21633419ej) this.e.getValue();
        if (abstractC21633419ej != null && abstractC21633419ej.isCurrentPager("page_side_bar")) {
            return true;
        }
        AbstractC21633419ej abstractC21633419ej2 = (AbstractC21633419ej) this.e.getValue();
        if (abstractC21633419ej2 != null && abstractC21633419ej2.isCurrentPager("page_setting")) {
            return true;
        }
        return false;
    }

    @Override // X.C0XJ0
    public final long LJJLI() {
        long jLJIILL = this.b.LJIILL();
        if (jLJIILL <= 0) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("durationAfterEnterSideBar, enterTimeStamp:");
            sb.append(jLJIILL);
            sb.append(", sidebar is opened:");
            sb.append(LIZIZ());
            c1bqx.LIZ("SideBarInnerAbilityCombine", StringBuilderCache.release(sb));
            return 0L;
        }
        return SystemClock.elapsedRealtime() - jLJIILL;
    }

    @Override // X.C0XJ0
    public final void LJJLL(final String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.sidebar.ability.SideBarInnerAbilityCombine$removeComponent$1
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean c = true;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                C0XF5 homeSideBarEntranceAbility;
                ViewParent parent;
                ViewGroup viewGroup;
                C1BQX.LIZIZ.LIZLLL("SideBarInnerAbilityCombine", O.C("Remove Component:", businessId));
                C853060XRt c853060XRt = this;
                String str = businessId;
                boolean z = this.c;
                try {
                    BaseSideBarCellComponent baseSideBarCellComponent = (BaseSideBarCellComponent) c853060XRt.c.LIZIZ(str);
                    if (baseSideBarCellComponent != 0) {
                        List<String> listFl1 = null;
                        if ((baseSideBarCellComponent instanceof C0XHH) && ((C0XHH) baseSideBarCellComponent).LJIJI() >= 0) {
                            ((C0XHH) baseSideBarCellComponent).LJIIIIZZ(new ALambdaS851S0100000_20(baseSideBarCellComponent, 718));
                        } else {
                            View viewLJJ = BaseSideBarCellComponent.LJJ(baseSideBarCellComponent);
                            if (viewLJJ != null) {
                                parent = viewLJJ.getParent();
                            } else {
                                parent = null;
                            }
                            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLJJ);
                                if (viewGroup.getChildCount() <= 0) {
                                    ViewExtensionsKt.LJIIIZ(viewGroup);
                                }
                            }
                            baseSideBarCellComponent.LJII();
                            baseSideBarCellComponent.LJIIIZ();
                        }
                        c853060XRt.c.LIZLLL(str);
                        HomeSideBarContainerViewModel homeSideBarContainerViewModel = c853060XRt.h;
                        if (homeSideBarContainerViewModel != null) {
                            listFl1 = homeSideBarContainerViewModel.fl1();
                        }
                        if (TypeIntrinsics.isMutableList(listFl1) && listFl1 != null) {
                            listFl1.remove(str);
                        }
                    }
                    if (z && (homeSideBarEntranceAbility = EzHomePage.INSTANCE.getHomeSideBarEntranceAbility()) != null) {
                        homeSideBarEntranceAbility.LJI(str);
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.si.abi.SideBarInnerAbilityCombine$removeComponent$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C1BQX.LIZIZ.LIZIZ("SideBarInnerAbilityCombine", "HomeSideBar#removeComponent", thM1869exceptionOrNullimpl);
                    EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "HomeSideBar#removeComponent");
                }
            }
        });
    }

    @Override // X.C0XFV
    public final BaseSideBarCellComponent LJL(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return (BaseSideBarCellComponent) this.c.LIZIZ(businessId);
    }

    @Override // X.C0XJ0
    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.b.setEnterFrom(enterFrom);
    }

    public final BaseSideBarCellComponent LIZ(String str) {
        C0XRZ c0xrz;
        BaseSideBarCellComponent baseSideBarCellComponent = (BaseSideBarCellComponent) this.c.LIZIZ(str);
        if (baseSideBarCellComponent == null) {
            ILiteComponentLifeCycle iLiteComponentLifeCycleLIZIZ = this.c.LIZIZ("more_function_page");
            if (!(iLiteComponentLifeCycleLIZIZ instanceof C0XRZ) || (c0xrz = (C0XRZ) iLiteComponentLifeCycleLIZIZ) == null) {
                return null;
            }
            return c0xrz.LIZLLL(str);
        }
        return baseSideBarCellComponent;
    }

    @Override // X.C0XJ0
    public final void LJJLIIIIJ(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (businessId.length() > 0) {
            ((C0XS9) this.d.getValue()).LIZLLL(businessId);
        }
    }

    @Override // X.C0XFV
    public final void LJJIZ(String businessId, List<String> tabIds) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(tabIds, "tabIds");
        this.b.yj(businessId, tabIds);
    }

    @Override // X.C0XJ0
    public final void setEnterMethod(String enterMethod, boolean z) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.b.setEnterMethod(enterMethod, z);
    }

    public C853060XRt(CommonPageFragment fragment, C0XPU logic, C0XG6 componentManager) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(logic, "logic");
        Intrinsics.checkNotNullParameter(componentManager, "componentManager");
        this.a = fragment;
        this.b = logic;
        this.c = componentManager;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 717));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 719));
        this.e = lazy;
        this.f = -1;
        this.g = -1;
        AbstractC21633419ej abstractC21633419ej = (AbstractC21633419ej) lazy.getValue();
        if (abstractC21633419ej != null) {
            abstractC21633419ej.rl1(fragment, new AObjectS158S0100000_20(this, 102));
        }
        AbstractC21633419ej abstractC21633419ej2 = (AbstractC21633419ej) lazy.getValue();
        if (abstractC21633419ej2 != null) {
            abstractC21633419ej2.ul1(fragment, new AObjectS158S0100000_20(this, 103));
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            this.h = (HomeSideBarContainerViewModel) ViewModelProviders.of(activity).get(HomeSideBarContainerViewModel.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013c  */
    @Override // X.C0XJ0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ(java.lang.String r14, java.lang.String r15, com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C853060XRt.LJJIJLIJ(java.lang.String, java.lang.String, com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener, java.lang.String):void");
    }
}
