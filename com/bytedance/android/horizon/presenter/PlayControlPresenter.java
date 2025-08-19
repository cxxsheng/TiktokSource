package com.bytedance.android.horizon.presenter;

import O.O;
import X.C0BRW;
import X.C1657430t7i;
import X.C1660260tCH;
import X.C1662030tF8;
import X.C1664430tJ0;
import X.InterfaceC1660290tCK;
import X.InterfaceC1660580tCn;
import X.InterfaceC1661380tE5;
import X.InterfaceC20181013r3;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.chainlog.ChainLogScopeType;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayControllerRegistry;
import com.bytedance.android.horizon.presenter.playcontrol.IBizPlayControllerRegistry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayControlPresenter extends BaseHorizonViewPresenter implements InterfaceC1660290tCK {
    public InterfaceC1660580tCn i;
    public final Lazy j;
    public final Map<String, InterfaceC1660580tCn> k;
    public final C1657430t7i l;

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, X.InterfaceC1660310tCM
    public final String getTag() {
        return "PlayControlPresenter";
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, X.InterfaceC1660280tCJ, X.InterfaceC1657510t7q
    public final C1657430t7i LJJII() {
        return this.l;
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, X.InterfaceC1657510t7q
    public final InterfaceC1661380tE5 LJJII() {
        return this.l;
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void initialLoop() {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.initialLoop();
        }
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void onConfigChanged() {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.onConfigChanged();
        }
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void onDestroy() {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.onDestroy();
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void onDragByUser() {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.onDragByUser();
        }
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.unbind();
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void pauseLoop() {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.pauseLoop();
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void restartLoop() {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.restartLoop();
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void resumeLoop() {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.resumeLoop();
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void startSingleLoop() {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.startSingleLoop();
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void stopLoop() {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.stopLoop();
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final boolean enableAutoPlay() {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null && interfaceC1660580tCn.enableAutoPlay()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void addIPlayListener(InterfaceC20181013r3 interfaceC20181013r3) {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.addIPlayListener(interfaceC20181013r3);
        }
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void onSelected(boolean z) {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.onSelected(z);
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void removeIPlayListener(InterfaceC20181013r3 interfaceC20181013r3) {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.removeIPlayListener(interfaceC20181013r3);
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void setEnableAutoPlay(boolean z) {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.setEnableAutoPlay(z);
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void setSingleLoop(boolean z) {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.setSingleLoop(z);
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void startLoop(boolean z) {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.startLoop(z);
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void updateSpeed(float f) {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.updateSpeed(f);
        }
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        super.onPageScrollStateChanged(i);
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.onPageScrollStateChanged(i);
        }
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.onPageSelected(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayControlPresenter(HorizonParams params) {
        Object objCreateFailure;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(8));
        this.k = new LinkedHashMap();
        try {
            new StringBuilder();
            String name = C1662030tF8.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
            String strC = O.C(name, getUniqueKey());
            C0BRW c0brw = new C0BRW();
            LifecycleOwner lifecycleOwner = params.LIZ;
            Fragment fragment = (Fragment) (lifecycleOwner instanceof Fragment ? lifecycleOwner : null);
            if (fragment == null || (objCreateFailure = ViewModelProviders.of(fragment, c0brw).get(strC, (Class<Object>) C1662030tF8.class)) == null) {
                LifecycleOwner lifecycleOwner2 = params.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) (lifecycleOwner2 instanceof FragmentActivity ? lifecycleOwner2 : null);
                if (fragmentActivity != null) {
                    objCreateFailure = ViewModelProviders.of(fragmentActivity, c0brw).get(strC, (Class<Object>) C1662030tF8.class);
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.hor.pre.PlayControlPresenter", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (((ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure)) == null) {
            new C1662030tF8();
        }
        this.l = C1660260tCH.LIZIZ("PlayControl", params.LJIILL, null);
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onBindInner$horizon_release(HorizonModel model) {
        Object next;
        Intrinsics.checkNotNullParameter(model, "model");
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "selectPlayController");
        c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
        Iterator it = ((List) this.j.getValue()).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((IBizPlayControllerRegistry) next).LIZ(getParams$horizon_release(), getHorizonModel$horizon_release())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IBizPlayControllerRegistry defaultPlayControllerRegistry = (IBizPlayControllerRegistry) next;
        if (defaultPlayControllerRegistry == null) {
            defaultPlayControllerRegistry = new DefaultPlayControllerRegistry();
        }
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "registry", defaultPlayControllerRegistry.getId());
        InterfaceC1660580tCn interfaceC1660580tCnLIZIZ = (InterfaceC1660580tCn) ((LinkedHashMap) this.k).get(defaultPlayControllerRegistry.getId());
        if (interfaceC1660580tCnLIZIZ != null) {
            c1664430tJ0LIZ.LIZIZ("cached");
        } else {
            interfaceC1660580tCnLIZIZ = defaultPlayControllerRegistry.LIZIZ(getParams$horizon_release());
            this.k.put(defaultPlayControllerRegistry.getId(), interfaceC1660580tCnLIZIZ);
            c1664430tJ0LIZ.LIZIZ("create");
        }
        c1664430tJ0LIZ.LIZJ();
        this.i = interfaceC1660580tCnLIZIZ;
        if (interfaceC1660580tCnLIZIZ != null) {
            interfaceC1660580tCnLIZIZ.bind(model);
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void reset(int i, long j) {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.reset(i, j);
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void seek(float f, boolean z) {
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.seek(f, z);
        }
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        super.onPageScrolled(i, f, i2);
        InterfaceC1660580tCn interfaceC1660580tCn = this.i;
        if (interfaceC1660580tCn != null) {
            interfaceC1660580tCn.onPageScrolled(i, f, i2);
        }
    }
}
