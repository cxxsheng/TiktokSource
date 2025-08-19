package com.bytedance.android.horizon.presenter;

import O.O;
import X.C0BRW;
import X.C13ZW;
import X.C1657430t7i;
import X.C1660260tCH;
import X.C1662030tF8;
import X.C1662670tGA;
import X.C1664430tJ0;
import X.InterfaceC1306230jzG;
import X.InterfaceC1660400tCV;
import X.InterfaceC1660950tDO;
import X.InterfaceC1661380tE5;
import X.InterfaceC1662150tFK;
import X.InterfaceC1662160tFL;
import X.InterfaceC20076613aD;
import X.InterfaceC20091213cZ;
import X.InterfaceC20181013r3;
import Y.AObserverS263S0100000_33;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.chainlog.ChainLogScopeType;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class VideoPlayerPresenter extends BaseHorizonViewPresenter implements InterfaceC1660400tCV {
    public final Lazy i;
    public final Function1<Integer, Unit> j;
    public final C1662030tF8 k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public int f5542m;
    public final C1657430t7i n;
    public final AObserverS263S0100000_33 o;
    public final AObserverS263S0100000_33 p;
    public final AObserverS263S0100000_33 q;
    public final AObserverS263S0100000_33 r;
    public final AObserverS263S0100000_33 s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5543t;
    public final String u;

    public final InterfaceC1662150tFK LJJIJL() {
        return (InterfaceC1662150tFK) this.i.getValue();
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, X.InterfaceC1657510t7q
    public final InterfaceC1661380tE5 LJJII() {
        return this.n;
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, X.InterfaceC1660310tCM
    public final String getTag() {
        return this.u;
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, X.InterfaceC1660280tCJ, X.InterfaceC1657510t7q
    public final C1657430t7i LJJII() {
        return this.n;
    }

    @Override // X.InterfaceC1660960tDP
    public final InterfaceC1306230jzG getPlayStateInfo() {
        return LJJIJL();
    }

    @Override // X.InterfaceC1660960tDP
    public final void LIZLLL() {
        InterfaceC1662150tFK interfaceC1662150tFKLJJIJL = LJJIJL();
        if (interfaceC1662150tFKLJJIJL != null) {
            interfaceC1662150tFKLJJIJL.LIZLLL();
        }
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
        InterfaceC1662150tFK interfaceC1662150tFKLJJIJL = LJJIJL();
        if (interfaceC1662150tFKLJJIJL != null) {
            interfaceC1662150tFKLJJIJL.LJJIFFI(this.j);
        }
        LJJIJIIJI();
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void onConfigChanged() {
        super.onConfigChanged();
        InterfaceC1662150tFK interfaceC1662150tFKLJJIJL = LJJIJL();
        if (interfaceC1662150tFKLJJIJL != null) {
            interfaceC1662150tFKLJJIJL.setMute(getParams$horizon_release().LIZIZ().LJJIII);
        }
    }

    public final void LJJIJIIJI() {
        InterfaceC1662160tFL videoModel;
        InterfaceC20076613aD interfaceC20076613aDLIZ;
        C13ZW c13zwLJ;
        this.k.s = 0;
        HorizonStruct horizonStructYk1 = getHorizonItemViewModel().Yk1();
        if (horizonStructYk1 != null && (videoModel = horizonStructYk1.getVideoModel()) != null && (interfaceC20076613aDLIZ = videoModel.LIZ()) != null && (c13zwLJ = interfaceC20076613aDLIZ.LJ()) != null) {
            c13zwLJ.LJIILL = 0;
        }
    }

    public final String LJJIJIIJIL() {
        HorizonStruct horizonStructYk1;
        InterfaceC1662160tFL videoModel;
        InterfaceC20076613aD interfaceC20076613aDLIZ;
        Function0<Boolean> function0 = getHorizonItemViewModel().b;
        if (function0 != null && function0.invoke().booleanValue() && (horizonStructYk1 = getHorizonItemViewModel().Yk1()) != null && (videoModel = horizonStructYk1.getVideoModel()) != null && (interfaceC20076613aDLIZ = videoModel.LIZ()) != null) {
            return interfaceC20076613aDLIZ.getKey();
        }
        return null;
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJII() {
        String strLJIL;
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "pausePlayVideoClip");
        c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
        Function0<Boolean> function0 = getHorizonItemViewModel().b;
        if (function0 != null && function0.invoke().booleanValue()) {
            InterfaceC1662150tFK interfaceC1662150tFKLJJIJL = LJJIJL();
            if (interfaceC1662150tFKLJJIJL != null) {
                strLJIL = interfaceC1662150tFKLJJIJL.LJIL();
            } else {
                strLJIL = null;
            }
            if (!(!Intrinsics.areEqual(strLJIL, LJJIJIIJIL()))) {
                c1664430tJ0LIZ.LIZIZ("playerManager pause");
                InterfaceC1662150tFK interfaceC1662150tFKLJJIJL2 = LJJIJL();
                if (interfaceC1662150tFKLJJIJL2 != null) {
                    interfaceC1662150tFKLJJIJL2.pause();
                }
                c1664430tJ0LIZ.LIZJ();
                return;
            }
        }
        c1664430tJ0LIZ.LIZIZ("pause failed!");
        c1664430tJ0LIZ.LIZJ();
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void onDestroy() {
        InterfaceC1662150tFK interfaceC1662150tFKLJJIJL;
        super.onDestroy();
        C1660260tCH.LIZ(this, "onDestroy").LIZLLL();
        if (getParams$horizon_release().LIZIZ().LJJ) {
            InterfaceC1662150tFK interfaceC1662150tFKLJJIJL2 = LJJIJL();
            if (interfaceC1662150tFKLJJIJL2 != null) {
                interfaceC1662150tFKLJJIJL2.LJJ(this.l, this.o);
            }
            InterfaceC1662150tFK interfaceC1662150tFKLJJIJL3 = LJJIJL();
            if (interfaceC1662150tFKLJJIJL3 != null) {
                interfaceC1662150tFKLJJIJL3.LJIIJ(this.l, this.p);
            }
            InterfaceC1662150tFK interfaceC1662150tFKLJJIJL4 = LJJIJL();
            if (interfaceC1662150tFKLJJIJL4 != null) {
                interfaceC1662150tFKLJJIJL4.LJIJJLI(this.l, this.q);
            }
            InterfaceC1662150tFK interfaceC1662150tFKLJJIJL5 = LJJIJL();
            if (interfaceC1662150tFKLJJIJL5 != null) {
                interfaceC1662150tFKLJJIJL5.LJIJI(this.l, this.q);
            }
            InterfaceC1662150tFK interfaceC1662150tFKLJJIJL6 = LJJIJL();
            if (interfaceC1662150tFKLJJIJL6 != null) {
                interfaceC1662150tFKLJJIJL6.LJIJ(this.l, this.s);
                return;
            }
            return;
        }
        if (!getParams$horizon_release().LIZIZ().LJJIL || (interfaceC1662150tFKLJJIJL = LJJIJL()) == null) {
            return;
        }
        interfaceC1662150tFKLJJIJL.LJJII(this.l);
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJ(List<? extends InterfaceC20076613aD> list) {
        InterfaceC1662150tFK interfaceC1662150tFKLJJIJL = LJJIJL();
        if (interfaceC1662150tFKLJJIJL != null) {
            interfaceC1662150tFKLJJIJL.LJ(list);
        }
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJFF(List<? extends InterfaceC20076613aD> list) {
        InterfaceC1662150tFK interfaceC1662150tFKLJJIJL = LJJIJL();
        if (interfaceC1662150tFKLJJIJL != null) {
            interfaceC1662150tFKLJJIJL.LJFF(list);
        }
    }

    @Override // X.InterfaceC1660960tDP
    public final void addIPlayListener(InterfaceC20181013r3 interfaceC20181013r3) {
        InterfaceC1662150tFK interfaceC1662150tFKLJJIJL = LJJIJL();
        if (interfaceC1662150tFKLJJIJL != null) {
            interfaceC1662150tFKLJJIJL.addIPlayListener(interfaceC20181013r3);
        }
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        if (this.f5543t) {
            this.f5543t = false;
        } else {
            LJJIJIIJI();
        }
    }

    @Override // X.InterfaceC1660960tDP
    public final void removeIPlayListener(InterfaceC20181013r3 interfaceC20181013r3) {
        InterfaceC1662150tFK interfaceC1662150tFKLJJIJL = LJJIJL();
        if (interfaceC1662150tFKLJJIJL != null) {
            interfaceC1662150tFKLJJIJL.removeIPlayListener(interfaceC20181013r3);
        }
    }

    @Override // X.InterfaceC1660960tDP
    public final void setVideoMute(boolean z) {
        InterfaceC1662150tFK interfaceC1662150tFKLJJIJL = LJJIJL();
        if (interfaceC1662150tFKLJJIJL != null) {
            interfaceC1662150tFKLJJIJL.setMute(z);
        }
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onBindInner$horizon_release(HorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.k.p = new ALambdaS864S0100000_33(this, 31);
        InterfaceC1662150tFK interfaceC1662150tFKLJJIJL = LJJIJL();
        if (interfaceC1662150tFKLJJIJL != null) {
            interfaceC1662150tFKLJJIJL.LJJIIJZLJL(this.j);
        }
    }

    public static Integer LJJIJIL(HorizonPagerAdapter.Holder holder) {
        WeakReference<InterfaceC20091213cZ> weakReference;
        InterfaceC20091213cZ interfaceC20091213cZ;
        if (holder != null) {
            ViewModel viewModel = new ViewModelProvider(holder.getInnerOwner()).get((Class<ViewModel>) C1662670tGA.class);
            Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
            C1662670tGA c1662670tGA = (C1662670tGA) viewModel;
            if (c1662670tGA != null && (weakReference = c1662670tGA.o) != null && (interfaceC20091213cZ = weakReference.get()) != null) {
                return Integer.valueOf(interfaceC20091213cZ.hashCode());
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJJIIZI(HorizonPagerAdapter.Holder holder) {
        Integer numValueOf;
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "stopPlayVideoClip");
        c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
        Integer numLJJIJIL = LJJIJIL(holder);
        InterfaceC1662150tFK interfaceC1662150tFKLJJIJL = LJJIJL();
        if (interfaceC1662150tFKLJJIJL != null) {
            numValueOf = Integer.valueOf(interfaceC1662150tFKLJJIJL.LJIIZILJ());
        } else {
            numValueOf = null;
        }
        if (!Intrinsics.areEqual(numLJJIJIL, numValueOf)) {
            c1664430tJ0LIZ.LIZIZ("currentVH.host != playerManager.host");
            return;
        }
        c1664430tJ0LIZ.LIZIZ("playerManager stop");
        InterfaceC1662150tFK interfaceC1662150tFKLJJIJL2 = LJJIJL();
        if (interfaceC1662150tFKLJJIJL2 != null) {
            interfaceC1662150tFKLJJIJL2.stop();
        }
        c1664430tJ0LIZ.LIZJ();
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJIILL(HorizonPagerAdapter.Holder holder) {
        Boolean boolValueOf;
        IHorizonProgressEnable horizonProgressEnable;
        InterfaceC1660950tDO interfaceC1660950tDO = getParams$horizon_release().LJIIJ;
        if (interfaceC1660950tDO != null && (horizonProgressEnable = interfaceC1660950tDO.getHorizonProgressEnable()) != null) {
            boolValueOf = Boolean.valueOf(horizonProgressEnable.checkTaskEnable());
        } else {
            boolValueOf = null;
        }
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "startPlayVideoClip");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "current_vh_hash_code", LJJIJIL(holder));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "check_task_enable", boolValueOf);
        c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
        Function0<Boolean> function0 = getHorizonItemViewModel().b;
        if (function0 != null && function0.invoke().booleanValue() && !Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            LJJIJLIJ(holder);
            c1664430tJ0LIZ.LIZJ();
        } else {
            c1664430tJ0LIZ.LIZIZ("not dynamic clip or checkTaskEnable is false");
            c1664430tJ0LIZ.LIZJ();
        }
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJJIIZ(HorizonPagerAdapter.Holder holder) {
        String strLJIL;
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "resumePlayVideoClip");
        c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
        Function0<Boolean> function0 = getHorizonItemViewModel().b;
        if (function0 != null && function0.invoke().booleanValue()) {
            InterfaceC1662150tFK interfaceC1662150tFKLJJIJL = LJJIJL();
            if (interfaceC1662150tFKLJJIJL != null) {
                strLJIL = interfaceC1662150tFKLJJIJL.LJIL();
            } else {
                strLJIL = null;
            }
            if (Intrinsics.areEqual(strLJIL, LJJIJIIJIL()) && this.f5542m == 4) {
                c1664430tJ0LIZ.LIZIZ("playerManager resume");
                InterfaceC1662150tFK interfaceC1662150tFKLJJIJL2 = LJJIJL();
                if (interfaceC1662150tFKLJJIJL2 != null) {
                    interfaceC1662150tFKLJJIJL2.resume();
                }
            } else {
                c1664430tJ0LIZ.LIZIZ("tryPlay");
                LJJIJLIJ(holder);
            }
            c1664430tJ0LIZ.LIZJ();
            return;
        }
        c1664430tJ0LIZ.LIZIZ("not dynamicClip");
        c1664430tJ0LIZ.LIZJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayerPresenter(HorizonParams params) {
        Object objCreateFailure;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(params, 32));
        this.j = new ALambdaS917S0100000_33(this, 15);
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
            CatcherTrace.reportThrowable(th, "c.b.a.hor.pre.VideoPlayerPresenter", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C1662030tF8 c1662030tF8 = (C1662030tF8) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure));
        this.k = c1662030tF8 == null ? new C1662030tF8() : c1662030tF8;
        this.l = "";
        this.n = C1660260tCH.LIZIZ("Video", params.LJIILL, new ALambdaS917S0100000_33(this, 16));
        this.o = new AObserverS263S0100000_33(this, 23);
        this.p = new AObserverS263S0100000_33(this, 24);
        this.q = new AObserverS263S0100000_33(this, 21);
        this.r = new AObserverS263S0100000_33(this, 20);
        this.s = new AObserverS263S0100000_33(this, 22);
        this.f5543t = true;
        this.u = "VideoPlayerPresenter";
    }

    @Override // X.InterfaceC1660960tDP
    public final void LJJIFFI(float f) {
        long duration;
        InterfaceC1662160tFL videoModel;
        InterfaceC20076613aD interfaceC20076613aDLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seekPlay(");
        sb.append(f);
        sb.append(')');
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, StringBuilderCache.release(sb));
        c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
        Function0<Boolean> function0 = getHorizonItemViewModel().b;
        if (function0 != null && function0.invoke().booleanValue()) {
            int i = this.f5542m;
            if (i != 3 && i != 4) {
                C1662030tF8 c1662030tF8 = this.k;
                HorizonStruct horizonStructYk1 = getHorizonItemViewModel().Yk1();
                if (horizonStructYk1 != null && (videoModel = horizonStructYk1.getVideoModel()) != null && (interfaceC20076613aDLIZ = videoModel.LIZ()) != null) {
                    duration = interfaceC20076613aDLIZ.getDuration();
                } else {
                    duration = 0;
                }
                c1662030tF8.s = (int) ((duration * f) / 100);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("update videoItemVM.videoInitialStartTimeMs = ");
                sb2.append(this.k.s);
                c1664430tJ0LIZ.LIZIZ(StringBuilderCache.release(sb2));
            } else {
                c1664430tJ0LIZ.LIZIZ("playerManager seek");
                InterfaceC1662150tFK interfaceC1662150tFKLJJIJL = LJJIJL();
                if (interfaceC1662150tFKLJJIJL != null) {
                    interfaceC1662150tFKLJJIJL.seek(f);
                }
            }
            c1664430tJ0LIZ.LIZJ();
            return;
        }
        c1664430tJ0LIZ.LIZIZ("not dynamic clip");
        c1664430tJ0LIZ.LIZJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ(com.bytedance.android.horizon.adapter.HorizonPagerAdapter.Holder r13) {
        /*
            Method dump skipped, instructions count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.horizon.presenter.VideoPlayerPresenter.LJJIJLIJ(com.bytedance.android.horizon.adapter.HorizonPagerAdapter$Holder):void");
    }
}
