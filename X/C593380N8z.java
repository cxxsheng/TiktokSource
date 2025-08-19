package X;

import O.O;
import Y.AObjectS152S0100000_14;
import android.app.Activity;
import android.view.View;
import android.view.Window;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage;
import com.bytedance.android.shopping.api.mall.multitab.RefreshType;
import com.bytedance.android.shopping.api.mall.multitab.ability.IMultiTabRefreshAbility;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N8z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593380N8z extends QFragmentPresenter implements IMultiTabRefreshAbility {
    public long a;
    public float b;
    public C592500N5p c;
    public DoubleBallSwipeRefreshLayout d;
    public boolean e;
    public long f;
    public Float g;
    public RefreshType h;
    public final C0N90 i;

    public final void LLJJL() {
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) getQuery().find(R.id.rpb).viewNullable();
        this.d = doubleBallSwipeRefreshLayout;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setOnSwipeChangeListener(this.i);
            doubleBallSwipeRefreshLayout.h = true;
            doubleBallSwipeRefreshLayout.g = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0N90] */
    public C593380N8z(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.i = new InterfaceC202449143g() { // from class: X.0N90
            @Override // X.InterfaceC202449143g
            public final /* synthetic */ void LIZ(boolean z) {
            }

            @Override // X.InterfaceC202449143g
            public final void onRefreshStartManually() {
            }

            @Override // X.InterfaceC202449143g
            public final void onRefreshFinish() {
                EzMallMultiTab.INSTANCE.getClass();
                InterfaceC593320N8t interfaceC593320N8tLJI = EzMallMultiTab.LJI();
                if (interfaceC593320N8tLJI != null) {
                    interfaceC593320N8tLJI.Vg("ec.event.tabEndRefresh", MapsKt__MapsKt.emptyMap(), false);
                }
            }

            @Override // X.InterfaceC202449143g
            public final void onReleaseAndRefresh() {
                String strNP;
                EzMallMultiTab.INSTANCE.getClass();
                InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
                if (interfaceC592420N5hLJ != null) {
                    strNP = interfaceC592420N5hLJ.nP();
                } else {
                    strNP = null;
                }
                this.LIZ.Za(strNP, RefreshType.PULL);
            }

            @Override // X.InterfaceC202449143g
            public final void onReleaseAndScrollBack() {
                EzMallMultiTab.INSTANCE.getClass();
                InterfaceC593320N8t interfaceC593320N8tLJI = EzMallMultiTab.LJI();
                if (interfaceC593320N8tLJI != null) {
                    interfaceC593320N8tLJI.Vg("ec.event.tabCancelRefresh", MapsKt__MapsKt.emptyMap(), false);
                }
            }

            @Override // X.InterfaceC202449143g
            public final void onOverScroll(float f, float f2) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
                DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.LIZ.d;
                if (doubleBallSwipeRefreshLayout != null && f >= doubleBallSwipeRefreshLayout.getDistanceToTrigger()) {
                    C593380N8z c593380N8z = this.LIZ;
                    float f3 = c593380N8z.b;
                    DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = c593380N8z.d;
                    if (doubleBallSwipeRefreshLayout2 == null || f3 < doubleBallSwipeRefreshLayout2.getDistanceToTrigger()) {
                        C593380N8z c593380N8z2 = this.LIZ;
                        try {
                            if (System.currentTimeMillis() - c593380N8z2.a > 550.0f) {
                                c593380N8z2.a = System.currentTimeMillis();
                                Activity topActivity = ActivityStack.getTopActivity();
                                if (topActivity != null && !topActivity.isFinishing() && !topActivity.isDestroyed()) {
                                    Window window = topActivity.getWindow();
                                    if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.setHapticFeedbackEnabled(true);
                                    }
                                    Window window2 = topActivity.getWindow();
                                    if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.performHapticFeedback(3);
                                    }
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.mul.pre.mul90", "trivib1", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e, O.C("MultiTabRefreshPresenter triggerVibrator error: ", e.getMessage()));
                        }
                    }
                }
                Float f4 = this.LIZ.g;
                if (f4 == null || C592400N5f.LIZ(f4.floatValue(), this.LIZ.f)) {
                    this.LIZ.f = System.currentTimeMillis();
                    InterfaceC593320N8t interfaceC593320N8tLJI = EzMallMultiTab.LJI();
                    if (interfaceC593320N8tLJI != null) {
                        interfaceC593320N8tLJI.Vg("ec.event.tabOnOverScroll", MapsKt__MapsKt.mapOf(TuplesKt.to("overScrollDistance", Float.valueOf(f)), TuplesKt.to("percent", Float.valueOf(f2))), false);
                    }
                }
                this.LIZ.b = f;
            }
        };
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.ability.IMultiTabRefreshAbility
    public final void onFinishRefresh(String str) {
        String strNP;
        EzMallMultiTab.INSTANCE.getClass();
        InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
        if (interfaceC592420N5hLJ != null) {
            strNP = interfaceC592420N5hLJ.nP();
        } else {
            strNP = null;
        }
        if (Intrinsics.areEqual(strNP, str)) {
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.d;
            if (doubleBallSwipeRefreshLayout != null) {
                doubleBallSwipeRefreshLayout.setRefreshing(false);
            }
            if (this.h == RefreshType.BOTTOM_TAP) {
                C0NE6.d4.getClass();
                C0NE6 c0ne6LIZ = C0NGJ.LIZ();
                if (c0ne6LIZ != null) {
                    c0ne6LIZ.Kp();
                }
            }
            this.h = null;
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.ability.IMultiTabRefreshAbility
    public final void Tz(String str) {
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.d;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setRefreshing(false);
        }
        boolean zAD = true;
        if (Intrinsics.areEqual(str, "mall_tab_feed")) {
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = this.d;
            if (doubleBallSwipeRefreshLayout2 != null) {
                EzMallMultiTab.INSTANCE.getClass();
                InterfaceC594700NEb interfaceC594700NEbLIZIZ = EzMallMultiTab.LIZIZ();
                if (interfaceC594700NEbLIZIZ != null) {
                    zAD = interfaceC594700NEbLIZIZ.aD();
                }
                doubleBallSwipeRefreshLayout2.g = zAD;
            }
        } else {
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout3 = this.d;
            if (doubleBallSwipeRefreshLayout3 != null) {
                doubleBallSwipeRefreshLayout3.g = true;
            }
        }
        if (this.h == RefreshType.BOTTOM_TAP) {
            C0NE6.d4.getClass();
            C0NE6 c0ne6LIZ = C0NGJ.LIZ();
            if (c0ne6LIZ != null) {
                c0ne6LIZ.Kp();
            }
        }
        this.h = null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        MutableLiveData<Boolean> first;
        this.e = ECUserService.INSTANCE.isLogin();
        this.c = (C592500N5p) getQContext().vmOfFragment(C592500N5p.class);
        EzMallMultiTab.INSTANCE.getClass();
        EzMallMultiTab.LIZ(IMultiTabRefreshAbility.class, this);
        Float fLIZ = C555301zI.LIZ();
        if (fLIZ != null) {
            this.g = Float.valueOf(fLIZ.floatValue());
        }
        if (this.e) {
            LLJJL();
        }
        C592500N5p c592500N5p = this.c;
        if (c592500N5p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c592500N5p = null;
        }
        Pair<? extends MutableLiveData<Boolean>, ? extends Object> pair = c592500N5p.d;
        if (pair != null && (first = pair.getFirst()) != null) {
            first.observe(getFragment(), new AObjectS152S0100000_14(this, 367));
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.ability.IMultiTabRefreshAbility
    public final void setRefreshEnable(String str, boolean z) {
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout;
        if (str != null && str.length() != 0) {
            C592500N5p c592500N5p = this.c;
            String str2 = null;
            if (c592500N5p == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c592500N5p = null;
            }
            C592580N5x value = c592500N5p.n.getValue();
            if (value != null) {
                str2 = value.LIZ;
            }
            if (Intrinsics.areEqual(str, str2) && (doubleBallSwipeRefreshLayout = this.d) != null) {
                doubleBallSwipeRefreshLayout.g = z;
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.ability.IMultiTabRefreshAbility
    public final boolean Za(String str, RefreshType refreshType) {
        ActivityResultCaller activityResultCallerLJLLL;
        IECMultiTabPage iECMultiTabPage;
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        if (this.h != null) {
            return false;
        }
        EzMallMultiTab.INSTANCE.getClass();
        InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
        if (interfaceC592420N5hLJ == null || (activityResultCallerLJLLL = interfaceC592420N5hLJ.LJLLL(str)) == null) {
            return false;
        }
        this.h = refreshType;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.d;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setRefreshing(true);
        }
        InterfaceC593320N8t interfaceC593320N8tLJI = EzMallMultiTab.LJI();
        if (interfaceC593320N8tLJI != null) {
            interfaceC593320N8tLJI.Vg("ec.event.tabStartRefresh", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("refreshType", refreshType.getValue())), false);
        }
        if ((activityResultCallerLJLLL instanceof IECMultiTabPage) && (iECMultiTabPage = (IECMultiTabPage) activityResultCallerLJLLL) != null) {
            iECMultiTabPage.onRefresh(refreshType);
        }
        return true;
    }
}
