package X;

import O.O;
import X.C0XF5;
import X.C0XHH;
import X.C1BQX;
import X.C853070XRu;
import Y.AObjectS158S0100000_20;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.sidebar.AbsHomeSideBarFragment;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarFragmentV2;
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

/* renamed from: X.0XRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853070XRu implements C0XJ0, C0XS1, C0XFV {
    public final AbsHomeSideBarFragment a;
    public final LiteComponentManager<BaseSideBarCellComponent> b;
    public final Lazy c;
    public final Lazy d;
    public int e;
    public int f;
    public final HomeSideBarContainerViewModel g;
    public C853090XRw h;

    @Override // X.C0XS1
    public final void LJIJ() {
        this.h = null;
    }

    @Override // X.C0XJ0
    public final String LJI() {
        return this.a.h;
    }

    @Override // X.C0XJ0
    public final String LJIIL() {
        return this.a.j;
    }

    @Override // X.C0XJ0
    public final String LJJIIJZLJL() {
        return this.a.uV();
    }

    @Override // X.C0XJ0
    public final long LJJJJIZL() {
        return this.a.r;
    }

    @Override // X.C0XJ0
    public final String getEnterFrom() {
        return this.a.g;
    }

    @Override // X.C0XJ0
    public final String getEnterMethod() {
        return this.a.getEnterMethod();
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
        C853090XRw c853090XRw = this.h;
        this.h = null;
        if (c853090XRw != null) {
            LJJIJLIJ(c853090XRw.LIZ, c853090XRw.LIZIZ, c853090XRw.LIZJ, c853090XRw.LIZLLL);
        }
    }

    @Override // X.C0XJ0
    public final C0XOJ LJJIL() {
        BaseSideBarBubbleManager baseSideBarBubbleManager = (BaseSideBarBubbleManager) this.c.getValue();
        baseSideBarBubbleManager.getClass();
        return new C0XOJ(baseSideBarBubbleManager.LJI, baseSideBarBubbleManager.LJ, baseSideBarBubbleManager.LJFF);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    @Override // X.C0XJ0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LJJLI() {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.sidebar.AbsHomeSideBarFragment r0 = r8.a
            long r3 = r0.r
            r6 = 0
            int r0 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r0 > 0) goto L3f
            X.1BQX r5 = X.C1BQX.LIZIZ
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "durationAfterEnterSideBar, enterTimeStamp:"
            r2.append(r0)
            r2.append(r3)
            java.lang.String r0 = ", sidebar is opened:"
            r2.append(r0)
            kotlin.Lazy r0 = r8.d
            java.lang.Object r1 = r0.getValue()
            X.19ej r1 = (X.AbstractC21633419ej) r1
            if (r1 == 0) goto L3d
            java.lang.String r0 = "page_side_bar"
            boolean r1 = r1.isCurrentPager(r0)
            r0 = 1
            if (r1 != r0) goto L3d
        L30:
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "SideBarInnerAbilityNormal"
            r5.LIZ(r0, r1)
            return r6
        L3d:
            r0 = 0
            goto L30
        L3f:
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r0 = r0 - r3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C853070XRu.LJJLI():long");
    }

    @Override // X.C0XJ0
    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // X.C0XJ0
    public final void LJJLL(final String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.sidebar.ability.SideBarInnerAbilityNormal$removeComponent$1
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean c = true;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                C0XF5 homeSideBarEntranceAbility;
                ViewParent parent;
                ViewGroup viewGroup;
                C1BQX.LIZIZ.LIZLLL("SideBarInnerAbilityNormal", O.C("Remove Component:", businessId));
                C853070XRu c853070XRu = this;
                String str = businessId;
                boolean z = this.c;
                try {
                    BaseSideBarCellComponent baseSideBarCellComponent = (BaseSideBarCellComponent) c853070XRu.b.LIZIZ(str);
                    if (baseSideBarCellComponent != 0) {
                        List<String> listFl1 = null;
                        if ((baseSideBarCellComponent instanceof C0XHH) && ((C0XHH) baseSideBarCellComponent).LJIJI() >= 0) {
                            ((C0XHH) baseSideBarCellComponent).LJIIIIZZ(new ALambdaS851S0100000_20(baseSideBarCellComponent, 721));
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
                        c853070XRu.b.LIZLLL(str);
                        HomeSideBarContainerViewModel homeSideBarContainerViewModel = c853070XRu.g;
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
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.si.abi.SideBarInnerAbilityNormal$removeComponent$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C1BQX.LIZIZ.LIZIZ("SideBarInnerAbilityNormal", "HomeSideBar#removeComponent", thM1869exceptionOrNullimpl);
                    EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "HomeSideBar#removeComponent");
                }
            }
        });
    }

    @Override // X.C0XFV
    public final BaseSideBarCellComponent LJL(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return (BaseSideBarCellComponent) this.b.LIZIZ(businessId);
    }

    public final BaseSideBarCellComponent LIZ(String str) {
        C0XRZ c0xrz;
        BaseSideBarCellComponent baseSideBarCellComponent = (BaseSideBarCellComponent) this.b.LIZIZ(str);
        if (baseSideBarCellComponent == null) {
            ILiteComponentLifeCycle iLiteComponentLifeCycleLIZIZ = this.b.LIZIZ("more_function_page");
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
            ((C0XS9) this.c.getValue()).LIZLLL(businessId);
        }
    }

    @Override // X.C0XJ0
    public final void setEnterMethod(String enterMethod, boolean z) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
    }

    @Override // X.C0XFV
    public final void LJJIZ(String businessId, List<String> tabIds) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(tabIds, "tabIds");
        ((HomeSideBarFragmentV2) this.a).yj(businessId, tabIds);
    }

    public C853070XRu(AbsHomeSideBarFragment fragment, C0XG6 componentManager) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(componentManager, "componentManager");
        this.a = fragment;
        this.b = componentManager;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, OpenOptimizeTakePhotoMaxW.OPTION_W));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 722));
        this.d = lazy;
        this.e = -1;
        this.f = -1;
        AbstractC21633419ej abstractC21633419ej = (AbstractC21633419ej) lazy.getValue();
        if (abstractC21633419ej != null) {
            abstractC21633419ej.rl1(fragment, new AObjectS158S0100000_20(this, 104));
        }
        AbstractC21633419ej abstractC21633419ej2 = (AbstractC21633419ej) lazy.getValue();
        if (abstractC21633419ej2 != null) {
            abstractC21633419ej2.ul1(fragment, new AObjectS158S0100000_20(this, 105));
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            this.g = (HomeSideBarContainerViewModel) ViewModelProviders.of(activity).get(HomeSideBarContainerViewModel.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0114  */
    @Override // X.C0XJ0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ(java.lang.String r15, java.lang.String r16, com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C853070XRu.LJJIJLIJ(java.lang.String, java.lang.String, com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener, java.lang.String):void");
    }
}
