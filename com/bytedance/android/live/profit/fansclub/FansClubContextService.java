package com.bytedance.android.live.profit.fansclub;

import X.AbstractC1635750sYk;
import X.AbstractC21084817Wh;
import X.C07VH;
import X.C0AR6;
import X.C17X2;
import X.C17X6;
import X.C17XA;
import X.C17XB;
import X.C17XC;
import X.C17XF;
import X.C17XG;
import X.C17ZI;
import X.C183P;
import X.C21068617Qb;
import X.C21084517We;
import X.C21085117Wk;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1605870rmY;
import X.InterfaceC1614080rzn;
import X.InterfaceC1616790s4A;
import X.InterfaceC957220auL;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.anya.BaseMVIComposableView;
import com.bytedance.android.anya.internal.MVIBindingImpl;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataContextExtensionsKt;
import com.bytedance.android.live.profit.fansclub.panel.FansClubPanelService;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import com.bytedance.android.live.profit.fansclub.widget.entrance.facade.EntranceMVIFacade;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class FansClubContextService implements C07VH, InterfaceC1614080rzn {
    public final InterfaceC1605870rmY a;
    public final FansClubScope b;
    public final FansClubRepository c;
    public final FansClubDataService d;
    public final FansClubPanelService e;
    public final C17XF f;
    public C17XA g;
    public Disposable h;

    @Override // X.InterfaceC1614080rzn
    public final void VR() {
        this.c.LJIIIZ();
    }

    @Override // X.InterfaceC1614080rzn
    public final int Cp() {
        return getProfile().getValue().LIZIZ();
    }

    @Override // X.InterfaceC1614080rzn
    public final boolean isMember() {
        return getProfile().getValue().LIZJ();
    }

    @Override // X.C07VH
    public final void onStop() {
        Disposable disposable = this.h;
        if (disposable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disposable");
            disposable = null;
        }
        disposable.dispose();
    }

    @Override // X.InterfaceC1614080rzn
    public final InterfaceC1162204Zt<C17XG> Jj() {
        C17XA c17xa = this.g;
        if (c17xa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
            c17xa = null;
        }
        return (InterfaceC1162204Zt) c17xa.c.LIZ(c17xa, C17XA.i[1]);
    }

    @Override // X.InterfaceC1614080rzn
    public final View R() {
        C17XF c17xf = this.f;
        BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView = c17xf.b;
        BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView2 = null;
        if (baseMVIComposableView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entranceView");
            baseMVIComposableView = null;
        }
        if (!(baseMVIComposableView instanceof C17XB)) {
            return null;
        }
        BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView3 = c17xf.b;
        if (baseMVIComposableView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entranceView");
        } else {
            baseMVIComposableView2 = baseMVIComposableView3;
        }
        return ((C17XB) baseMVIComposableView2).LJIIL;
    }

    @Override // X.InterfaceC1614080rzn
    public final ViewGroup Sv() {
        C17XF c17xf = this.f;
        BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView = c17xf.b;
        BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView2 = null;
        if (baseMVIComposableView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entranceView");
            baseMVIComposableView = null;
        }
        if (!(baseMVIComposableView instanceof C17XB)) {
            return null;
        }
        BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView3 = c17xf.b;
        if (baseMVIComposableView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entranceView");
        } else {
            baseMVIComposableView2 = baseMVIComposableView3;
        }
        return ((C17XB) baseMVIComposableView2).LJIILJJIL;
    }

    @Override // X.InterfaceC1614080rzn
    public final ViewGroup bI0() {
        C17XF c17xf = this.f;
        BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView = c17xf.b;
        BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView2 = null;
        if (baseMVIComposableView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entranceView");
            baseMVIComposableView = null;
        }
        if (!(baseMVIComposableView instanceof C17XB)) {
            return null;
        }
        BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView3 = c17xf.b;
        if (baseMVIComposableView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entranceView");
        } else {
            baseMVIComposableView2 = baseMVIComposableView3;
        }
        return ((C17XB) baseMVIComposableView2).LJIILL;
    }

    @Override // X.InterfaceC1614080rzn
    public final ViewGroup cb0() {
        C17XF c17xf = this.f;
        BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView = c17xf.b;
        BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView2 = null;
        if (baseMVIComposableView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entranceView");
            baseMVIComposableView = null;
        }
        if (!(baseMVIComposableView instanceof C17XB)) {
            return null;
        }
        BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView3 = c17xf.b;
        if (baseMVIComposableView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entranceView");
        } else {
            baseMVIComposableView2 = baseMVIComposableView3;
        }
        return ((C17XB) baseMVIComposableView2).LJIILIIL;
    }

    @Override // X.InterfaceC1614080rzn
    public final InterfaceC1162204Zt<C21085117Wk> getParticipateIncentive() {
        C17XA c17xa = this.g;
        if (c17xa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
            c17xa = null;
        }
        return (InterfaceC1162204Zt) c17xa.h.LIZ(c17xa, C17XA.i[7]);
    }

    @Override // X.InterfaceC1614080rzn
    public final InterfaceC1162204Zt<C17X2> getProfile() {
        C17XA c17xa = this.g;
        if (c17xa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
            c17xa = null;
        }
        return (InterfaceC1162204Zt) c17xa.b.LIZ(c17xa, C17XA.i[0]);
    }

    @Override // X.InterfaceC1614080rzn
    public final InterfaceC1162204Zt<Integer> getScene() {
        C17XA c17xa = this.g;
        if (c17xa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
            c17xa = null;
        }
        return (InterfaceC1162204Zt) c17xa.e.LIZ(c17xa, C17XA.i[3]);
    }

    @Override // X.InterfaceC1614080rzn
    public final Observable<AbstractC1635750sYk> km0() {
        C17XA c17xa = this.g;
        if (c17xa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
            c17xa = null;
        }
        return ((InterfaceC1616790s4A) c17xa.g.LIZ(c17xa, C17XA.i[5])).onEvent();
    }

    @Override // X.InterfaceC1614080rzn
    public final void ww0() {
        C17XF c17xf = this.f;
        BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView = c17xf.b;
        if (baseMVIComposableView != null) {
            baseMVIComposableView.LJIIIIZZ();
            MVIBindingImpl mVIBindingImpl = c17xf.a;
            if (mVIBindingImpl != null) {
                mVIBindingImpl.unbind();
            }
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        Pair pairLIZ = C183P.LIZ(AFLambdaS341S0000000_43.get$arr$(9));
        C17XA c17xa = (C17XA) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        this.g = c17xa;
        this.h = disposable;
        FansClubRepository fansClubRepository = this.c;
        DataContextExtensionsKt.LIZ(fansClubRepository.k, getProfile());
        PropertyOwner propertyOwner = fansClubRepository.e;
        C17XA c17xa2 = this.g;
        if (c17xa2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
            c17xa2 = null;
        }
        C951570alE c951570alE = c17xa2.d;
        KProperty<?>[] kPropertyArr = C17XA.i;
        DataContextExtensionsKt.LIZ(propertyOwner, (InterfaceC1162204Zt) c951570alE.LIZ(c17xa2, kPropertyArr[2]));
        DataContextExtensionsKt.LIZ(fansClubRepository.o, getParticipateIncentive());
        DataContextExtensionsKt.LIZ(fansClubRepository.g, getScene());
        DataContextExtensionsKt.LIZ(fansClubRepository.f6044m, Jj());
        FansClubDataService fansClubDataService = this.d;
        DataContextExtensionsKt.LIZIZ(fansClubDataService.f, (InterfaceC1616790s4A) c17xa.f.LIZ(c17xa, kPropertyArr[4]));
        DataContextExtensionsKt.LIZIZ(fansClubDataService.g, (InterfaceC1616790s4A) c17xa.g.LIZ(c17xa, kPropertyArr[5]));
        this.a.LIZJ(this.b, InterfaceC1614080rzn.class);
    }

    @Override // X.InterfaceC1614080rzn
    public final InterfaceC957220auL SD(FansClubEntranceParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.e.LIZIZ(params);
    }

    @Override // X.InterfaceC1614080rzn
    public final C17X2 Vw0(IBaseUser source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C0AR6 fansClub = source.getFansClub();
        if (fansClub != null) {
            return C17X6.LIZJ(fansClub);
        }
        return null;
    }

    @Override // X.InterfaceC1614080rzn
    public final void Zl0(Context context, DataCenter dataCenter, ViewGroup containerView, boolean z, boolean z2) {
        MVIBindingImpl mVIBindingImplLIZIZ;
        EntranceDataSource entranceDataSourceLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        C17XF c17xf = this.f;
        c17xf.getClass();
        ALogger.i("EntranceMVI", "On EntranceContainer load All Views.");
        c17xf.b = new C17XC(context, containerView, z, z2);
        EntranceMVIFacade entranceMVIFacadeLIZIZ = C21068617Qb.LIZIZ();
        BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView = null;
        if (entranceMVIFacadeLIZIZ != null) {
            BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView2 = c17xf.b;
            if (baseMVIComposableView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entranceView");
                baseMVIComposableView2 = null;
            }
            mVIBindingImplLIZIZ = entranceMVIFacadeLIZIZ.LIZIZ(baseMVIComposableView2, C21084517We.class);
        } else {
            mVIBindingImplLIZIZ = null;
        }
        c17xf.a = mVIBindingImplLIZIZ;
        if (mVIBindingImplLIZIZ != null) {
            mVIBindingImplLIZIZ.LJFF();
        }
        BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView3 = c17xf.b;
        if (baseMVIComposableView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entranceView");
            baseMVIComposableView3 = null;
        }
        if ((baseMVIComposableView3 instanceof C17XC) && (entranceDataSourceLIZ = C21068617Qb.LIZ()) != null) {
            BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView4 = c17xf.b;
            if (baseMVIComposableView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entranceView");
            } else {
                baseMVIComposableView = baseMVIComposableView4;
            }
            entranceDataSourceLIZ.LJIIZILJ(((C17XC) baseMVIComposableView).LJIIJ, dataCenter);
        }
    }

    public FansClubContextService(InterfaceC1605870rmY inst, FansClubScope myScope, FansClubRepository repository, FansClubDataService dataService, FansClubPanelService panelService, C17XF widgetService) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        Intrinsics.checkNotNullParameter(myScope, "myScope");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(dataService, "dataService");
        Intrinsics.checkNotNullParameter(panelService, "panelService");
        Intrinsics.checkNotNullParameter(widgetService, "widgetService");
        this.a = inst;
        this.b = myScope;
        this.c = repository;
        this.d = dataService;
        this.e = panelService;
        this.f = widgetService;
    }

    @Override // X.InterfaceC1614080rzn
    public final void KR(Context context, DataCenter dataCenter, ViewGroup containerView, View view, ViewGroup viewGroup, ViewGroup viewGroup2, ViewGroup viewGroup3) {
        MVIBindingImpl mVIBindingImplLIZIZ;
        EntranceDataSource entranceDataSourceLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        C17XF c17xf = this.f;
        c17xf.getClass();
        ALogger.i("EntranceMVI", "On EntranceContainer load All Views.");
        c17xf.b = new C17XB(context, containerView, view, viewGroup, viewGroup2, viewGroup3);
        EntranceMVIFacade entranceMVIFacadeLIZIZ = C21068617Qb.LIZIZ();
        BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView = null;
        if (entranceMVIFacadeLIZIZ != null) {
            BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView2 = c17xf.b;
            if (baseMVIComposableView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entranceView");
                baseMVIComposableView2 = null;
            }
            mVIBindingImplLIZIZ = entranceMVIFacadeLIZIZ.LIZIZ(baseMVIComposableView2, C21084517We.class);
        } else {
            mVIBindingImplLIZIZ = null;
        }
        c17xf.a = mVIBindingImplLIZIZ;
        if (mVIBindingImplLIZIZ != null) {
            mVIBindingImplLIZIZ.LJFF();
        }
        BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView3 = c17xf.b;
        if (baseMVIComposableView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entranceView");
            baseMVIComposableView3 = null;
        }
        if ((baseMVIComposableView3 instanceof C17XB) && (entranceDataSourceLIZ = C21068617Qb.LIZ()) != null) {
            BaseMVIComposableView<C17ZI, AbstractC21084817Wh> baseMVIComposableView4 = c17xf.b;
            if (baseMVIComposableView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entranceView");
            } else {
                baseMVIComposableView = baseMVIComposableView4;
            }
            entranceDataSourceLIZ.LJIIZILJ(((C17XB) baseMVIComposableView).LJIIJ, dataCenter);
        }
    }
}
