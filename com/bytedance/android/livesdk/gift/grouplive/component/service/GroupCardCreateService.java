package com.bytedance.android.livesdk.gift.grouplive.component.service;

import X.C07VH;
import X.C1148580fsz;
import X.C1503405np;
import X.C1621630sBy;
import X.C1624240sGB;
import X.C1624250sGC;
import X.C1624260sGD;
import X.C1646460sq1;
import X.C20936016pX;
import X.C21209117sU;
import X.C658270Pl8;
import X.InterfaceC1162204Zt;
import X.InterfaceC1487320ohL;
import X.InterfaceC1624280sGF;
import X.InterfaceC1624290sGG;
import X.InterfaceC1634610sWu;
import X.InterfaceC1635630sYY;
import X.InterfaceC20867216eR;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.anya.internal.MVIBindingImpl;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupComponentFacade;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupComponentScope;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupScope;
import com.bytedance.android.livesdk.gift.grouplive.component.service.GroupCardCreateService;
import com.bytedance.android.livesdk.gift.grouplive.component.view.GroupComponentView;
import com.bytedance.android.livesdk.gift.grouplive.component.viewmodel.GroupComponentViewModel;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GroupCardCreateService implements C07VH {
    public final GroupScope a;
    public final Context b;
    public final InterfaceC1487320ohL c;
    public MVIBindingImpl d;
    public GroupComponentScope e;
    public GroupComponentFacade f;
    public InterfaceC1635630sYY g;
    public int h;
    public CompositeDisposable i;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        CompositeDisposable compositeDisposable = this.i;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.i = null;
    }

    public static boolean LIZJ(int i) {
        if (((Boolean) C1646460sq1.LJIILIIL.getValue(null, C1646460sq1.LIZ[11])).booleanValue()) {
            if (i == 6 || i == 7) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v55, types: [X.0sjX] */
    public final void LIZ(C21209117sU showData, boolean z) {
        int iIntValue;
        int iIntValue2;
        C1624250sGC c1624250sGCLIZIZ;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtI11;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBD0;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBP;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtI112;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe;
        CompositeDisposable compositeDisposable;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBD02;
        Observable<Integer> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        CompositeDisposable compositeDisposable2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBP2;
        Observable<Integer> observableOnValueChanged3;
        Disposable disposableSubscribe3;
        CompositeDisposable compositeDisposable3;
        Intrinsics.checkNotNullParameter(showData, "showData");
        if (this.g == null) {
            final GroupComponentView groupComponentView = new GroupComponentView(this.b);
            InterfaceC1624280sGF interfaceC1624280sGF = (InterfaceC1624280sGF) C658270Pl8.LIZ(InterfaceC1624280sGF.class);
            DataCenter dataCenter = this.c.getDataCenter();
            int i = (int) showData.LIZIZ;
            Context context = this.b;
            ConstraintLayout constraintLayout = groupComponentView.LJIIIIZZ;
            int i2 = showData.LIZ;
            boolean zBooleanValue = ((Boolean) C1646460sq1.LJIILL.getValue(null, C1646460sq1.LIZ[13])).booleanValue();
            int iIntValue3 = 0;
            if (z) {
                c1624250sGCLIZIZ = new C1624250sGC(new C1624260sGD(C1621630sBy.LIZJ(12.0f), C1621630sBy.LIZJ(8.0f), C1621630sBy.LIZJ(12.0f), C1621630sBy.LIZJ(8.0f)), false, 1);
            } else if (!zBooleanValue) {
                c1624250sGCLIZIZ = new C1624250sGC(new C1624260sGD(C1621630sBy.LIZJ(12.0f), C1621630sBy.LIZJ(8.0f), C1621630sBy.LIZJ(12.0f), 0), false, 1);
            } else {
                GroupScope groupScope = this.a;
                ScopeManager.LIZ.getClass();
                InterfaceC1634610sWu interfaceC1634610sWu = (InterfaceC1634610sWu) ScopeManager.LJFF(groupScope, InterfaceC1634610sWu.class);
                if (interfaceC1634610sWu != null && (interfaceC1162204ZtBP = interfaceC1634610sWu.bP()) != null) {
                    iIntValue = interfaceC1162204ZtBP.getValue().intValue();
                } else {
                    iIntValue = 0;
                }
                InterfaceC1634610sWu interfaceC1634610sWu2 = (InterfaceC1634610sWu) ScopeManager.LJFF(this.a, InterfaceC1634610sWu.class);
                if (interfaceC1634610sWu2 != null && (interfaceC1162204ZtBD0 = interfaceC1634610sWu2.bD0()) != null) {
                    iIntValue2 = interfaceC1162204ZtBD0.getValue().intValue();
                } else {
                    iIntValue2 = 0;
                }
                InterfaceC1634610sWu interfaceC1634610sWu3 = (InterfaceC1634610sWu) ScopeManager.LJFF(this.a, InterfaceC1634610sWu.class);
                if (interfaceC1634610sWu3 != null && (interfaceC1162204ZtI11 = interfaceC1634610sWu3.i11()) != null) {
                    iIntValue3 = interfaceC1162204ZtI11.getValue().intValue();
                }
                c1624250sGCLIZIZ = LIZIZ(iIntValue, iIntValue2, iIntValue3, i2);
            }
            C1624240sGB c1624240sGBBM = interfaceC1624280sGF.BM(i, context, constraintLayout, c1624250sGCLIZIZ, dataCenter);
            this.g = c1624240sGBBM;
            if (c1624240sGBBM != 0) {
                c1624240sGBBM.LIZIZ(new InterfaceC1624290sGG() { // from class: X.0sjX
                    @Override // X.InterfaceC1624290sGG
                    public final void onCreate() {
                    }

                    @Override // X.InterfaceC1624290sGG
                    public final void onHide() {
                    }

                    @Override // X.InterfaceC1624290sGG
                    public final void onDestroy() {
                        GroupCardCreateService groupCardCreateService = this.LIZ;
                        groupCardCreateService.g = null;
                        MVIBindingImpl mVIBindingImpl = groupCardCreateService.d;
                        if (mVIBindingImpl != null) {
                            mVIBindingImpl.unbind();
                        }
                        GroupCardCreateService groupCardCreateService2 = this.LIZ;
                        GroupComponentScope groupComponentScope = groupCardCreateService2.e;
                        if (groupComponentScope != null && C21234017wV.LIZIZ(groupComponentScope)) {
                            C21234017wV.LIZJ(groupComponentScope);
                        }
                        groupCardCreateService2.e = null;
                    }

                    @Override // X.InterfaceC1624290sGG
                    public final void onShow() {
                        GroupComponentFacade groupComponentFacade;
                        GroupCardCreateService groupCardCreateService = this.LIZ;
                        GroupScope groupScope2 = groupCardCreateService.a;
                        MVIBindingImpl mVIBindingImplLIZIZ = null;
                        if (C21234017wV.LIZIZ(groupScope2) && groupScope2 != null) {
                            GroupComponentScope.__ScopeImpl __scopeimpl = new GroupComponentScope.__ScopeImpl(groupCardCreateService.a);
                            __scopeimpl.__buildScope();
                            C21234017wV.LIZ(__scopeimpl);
                            groupCardCreateService.e = __scopeimpl;
                        }
                        GroupCardCreateService groupCardCreateService2 = this.LIZ;
                        GroupComponentScope groupComponentScope = groupCardCreateService2.e;
                        if (groupComponentScope != null) {
                            ScopeManager.LIZ.getClass();
                            groupComponentFacade = (GroupComponentFacade) ScopeManager.LJFF(groupComponentScope, GroupComponentFacade.class);
                        } else {
                            groupComponentFacade = null;
                        }
                        groupCardCreateService2.f = groupComponentFacade;
                        GroupCardCreateService groupCardCreateService3 = this.LIZ;
                        GroupComponentFacade groupComponentFacade2 = groupCardCreateService3.f;
                        if (groupComponentFacade2 != null) {
                            mVIBindingImplLIZIZ = groupComponentFacade2.LIZIZ(groupComponentView, GroupComponentViewModel.class);
                        }
                        groupCardCreateService3.d = mVIBindingImplLIZIZ;
                        MVIBindingImpl mVIBindingImpl = this.LIZ.d;
                        if (mVIBindingImpl != null) {
                            mVIBindingImpl.LJFF();
                        }
                    }
                });
            }
            this.i = new CompositeDisposable();
            if (!z && !LIZJ(showData.LIZ)) {
                GroupScope groupScope2 = this.a;
                ScopeManager.LIZ.getClass();
                InterfaceC1634610sWu interfaceC1634610sWu4 = (InterfaceC1634610sWu) ScopeManager.LJFF(groupScope2, InterfaceC1634610sWu.class);
                if (interfaceC1634610sWu4 != null && (interfaceC1162204ZtBP2 = interfaceC1634610sWu4.bP()) != null && (observableOnValueChanged3 = interfaceC1162204ZtBP2.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, showData, 93), 185))) != null && (compositeDisposable3 = this.i) != null) {
                    compositeDisposable3.add(disposableSubscribe3);
                }
                InterfaceC1634610sWu interfaceC1634610sWu5 = (InterfaceC1634610sWu) ScopeManager.LJFF(this.a, InterfaceC1634610sWu.class);
                if (interfaceC1634610sWu5 != null && (interfaceC1162204ZtBD02 = interfaceC1634610sWu5.bD0()) != null && (observableOnValueChanged2 = interfaceC1162204ZtBD02.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, showData, 94), 185))) != null && (compositeDisposable2 = this.i) != null) {
                    compositeDisposable2.add(disposableSubscribe2);
                }
                InterfaceC1634610sWu interfaceC1634610sWu6 = (InterfaceC1634610sWu) ScopeManager.LJFF(this.a, InterfaceC1634610sWu.class);
                if (interfaceC1634610sWu6 != null && (interfaceC1162204ZtI112 = interfaceC1634610sWu6.i11()) != null && (observableOnValueChanged = interfaceC1162204ZtI112.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, showData, 95), 185))) != null && (compositeDisposable = this.i) != null) {
                    compositeDisposable.add(disposableSubscribe);
                }
            }
            InterfaceC1635630sYY interfaceC1635630sYY = this.g;
            if (interfaceC1635630sYY != null) {
                interfaceC1635630sYY.show();
            }
        }
    }

    public GroupCardCreateService(GroupScope scope, Context context, InterfaceC1487320ohL roomService) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        this.a = scope;
        this.b = context;
        this.c = roomService;
    }

    public final void LIZLLL(int i, int i2, int i3, int i4) {
        boolean z;
        InterfaceC1635630sYY interfaceC1635630sYY = this.g;
        if (interfaceC1635630sYY != null) {
            int i5 = i + i2 + i3;
            if (this.h <= 0 ? i5 > 0 : i5 == 0) {
                z = true;
            } else {
                z = false;
            }
            interfaceC1635630sYY.LIZ(LIZIZ(i, i2, i3, i4));
            if (z) {
                C1148580fsz c1148580fsz = new C1148580fsz();
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_group_playmode_widget_conflict", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
    }

    public final C1624250sGC LIZIZ(int i, int i2, int i3, int i4) {
        float fLJIIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Third Row Count:shortTouchCount(");
        sb.append(i);
        sb.append("),normalBannerCount(");
        sb.append(i2);
        sb.append("),activityBannerCount(");
        sb.append(i3);
        sb.append(')');
        ALogger.d("GroupCard", StringBuilderCache.release(sb));
        GroupScope groupScope = this.a;
        ScopeManager.LIZ.getClass();
        InterfaceC1634610sWu interfaceC1634610sWu = (InterfaceC1634610sWu) ScopeManager.LJFF(groupScope, InterfaceC1634610sWu.class);
        if (interfaceC1634610sWu != null && interfaceC1634610sWu.lk0() && i + i2 + i3 <= 0 && !LIZJ(i4)) {
            fLJIIL = 74.0f;
        } else {
            fLJIIL = 128.0f;
        }
        if (C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ()) {
            fLJIIL += UtilityKotlinExtentionsKt.LJIIL(C1503405np.LIZ(this.b));
        }
        this.h = i + i2 + i3;
        return new C1624250sGC(new C1624260sGD(C1621630sBy.LIZJ(12.0f), C1621630sBy.LIZJ(fLJIIL + 8.0f), C1621630sBy.LIZJ(12.0f), C1621630sBy.LIZJ(52.0f)), true, 1);
    }
}
