package X;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.gift.platform.business.GiftPluginType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVIPanelView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnDialogFullyShowed;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftPanelViewModel;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftPanelMonitorService;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642420sjV extends AbstractC1642430sjW<GiftPanelState> {
    public final GiftPanelScope d;
    public FrameLayout e;
    public View f;
    public final Map<C1642230sjC<?>, C1642400sjT> g = new LinkedHashMap();
    public int h;

    @Override // X.AbstractC1642430sjW, X.AbstractC1639740sfB, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1642430sjW
    public final Class<? extends BaseMVIViewModel<GiftPanelState, GiftAction>> Jg() {
        return GiftPanelViewModel.class;
    }

    @Override // X.AbstractC1642430sjW
    public final GiftMVIPanelView Ig() {
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        View view = this.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        return new GiftMVIPanelView(context, (ViewGroup) view, dataCenter);
    }

    public final void Kg() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        if (C1646770sqW.LIZIZ() && C1646770sqW.LIZ() >= 1 && this.h <= 0) {
            this.h = (int) (C1641050shI.LIZ(110) * C1646770sqW.LIZ());
            View view = this.contentView;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j1q)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                layoutParams.height += this.h;
            }
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        boolean zAreEqual;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            Boolean bool = Boolean.TRUE;
            zAreEqual = Intrinsics.areEqual(dataCenter.get("data_is_portrait", (String) bool), bool);
        } else {
            zAreEqual = false;
        }
        if (!PadConfigUtils.LIZJ() && !C1648180ssn.LIZ()) {
            if (C1646760sqV.LIZLLL()) {
                if (C1646760sqV.LIZ()) {
                    if (zAreEqual) {
                        return R.layout.__res_0x7f0d3ada;
                    }
                    return R.layout.__res_0x7f0d3adb;
                }
                if (zAreEqual) {
                    return R.layout.__res_0x7f0d3ad9;
                }
                return R.layout.__res_0x7f0d3adc;
            }
            if (C1646760sqV.LIZ()) {
                if (zAreEqual) {
                    return R.layout.__res_0x7f0d3ad7;
                }
                return R.layout.__res_0x7f0d3ad8;
            }
            if (zAreEqual) {
                return R.layout.__res_0x7f0d3adf;
            }
            return R.layout.__res_0x7f0d3ae0;
        }
        if (C1646760sqV.LIZLLL()) {
            if (C1646760sqV.LIZ()) {
                return R.layout.__res_0x7f0d3ade;
            }
            return R.layout.__res_0x7f0d3add;
        }
        return R.layout.__res_0x7f0d3ae1;
    }

    @Override // X.AbstractC1642430sjW, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1642410sjU interfaceC1642410sjU;
        InterfaceC1642410sjU interfaceC1642410sjU2;
        super.onUnload();
        C1644670sn8.LJ(this);
        Map<C1642230sjC<?>, C1642400sjT> map = this.g;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getValue());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C1642400sjT c1642400sjT = (C1642400sjT) it2.next();
            c1642400sjT.LIZ.dispose();
            C1642380sjR c1642380sjR = c1642400sjT.LIZIZ;
            if (c1642380sjR != null && (interfaceC1642410sjU2 = c1642380sjR.LIZJ) != null) {
                interfaceC1642410sjU2.LIZIZ();
            }
            C1642380sjR c1642380sjR2 = c1642400sjT.LIZIZ;
            if (c1642380sjR2 != null && (interfaceC1642410sjU = c1642380sjR2.LIZJ) != null) {
                interfaceC1642410sjU.LIZJ();
            }
            c1642400sjT.LIZIZ = null;
        }
        ((LinkedHashMap) this.g).clear();
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
    }

    public C1642420sjV(GiftPanelScope giftPanelScope) {
        this.d = giftPanelScope;
    }

    @Override // X.AbstractC1642430sjW, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.f = findViewById(R.id.xpc);
        this.e = (FrameLayout) findViewById(R.id.v8x);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration configuration) {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        super.onConfigurationChanged(configuration);
        if (FoldScreenUtils.LJFF() && C1646450sq0.LJIILL().LIZIZ()) {
            if (FoldScreenUtils.LIZ() == 0) {
                Kg();
                return;
            }
            if (this.h <= 0 || (view = this.contentView) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j1q)) == null || (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) == null) {
                return;
            }
            layoutParams.height -= this.h;
            this.h = 0;
        }
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.0sjS] */
    @Override // X.AbstractC1642430sjW, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1641350shm interfaceC1641350shmLIZJ;
        Map<GiftPluginType, InterfaceC1642450sjY> mapLIZJ;
        Collection<InterfaceC1642450sjY> collectionValues;
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onLoad(objArr);
        if (!C1646760sqV.LIZLLL() && ((!C1646760sqV.LIZ() || !C1641980sin.LJIIJ()) && (interfaceC1641350shmLIZJ = C1644670sn8.LIZJ(false)) != null && (mapLIZJ = interfaceC1641350shmLIZJ.LIZJ()) != null && (collectionValues = mapLIZJ.values()) != null)) {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                C1642230sjC<?> c1642230sjCLJIIJJI = ((InterfaceC1642450sjY) it.next()).LJIIJJI();
                if (c1642230sjCLJIIJJI != null && !this.g.containsKey(c1642230sjCLJIIJJI)) {
                    EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
                    final C1642400sjT c1642400sjT = new C1642400sjT(emptyDisposable);
                    Disposable disposableLIZ = c1642230sjCLJIIJJI.LIZ(new InterfaceC1642120sj1() { // from class: X.0sjS
                        @Override // X.InterfaceC1642120sj1
                        public final boolean isAdded() {
                            if (c1642400sjT.LIZIZ != null) {
                                return true;
                            }
                            return false;
                        }

                        @Override // X.InterfaceC1642120sj1
                        public final void remove() {
                            InterfaceC1616790s4A<Boolean> interfaceC1616790s4AKl1;
                            C1642380sjR c1642380sjR = c1642400sjT.LIZIZ;
                            if (c1642380sjR == null) {
                                return;
                            }
                            FrameLayout frameLayout = this.LIZ.e;
                            if (frameLayout != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, c1642380sjR.LIZ);
                            }
                            c1642400sjT.LIZIZ = null;
                            InterfaceC1642410sjU interfaceC1642410sjU = c1642380sjR.LIZJ;
                            if (interfaceC1642410sjU != null) {
                                interfaceC1642410sjU.LIZIZ();
                            }
                            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                            if (giftContextLIZIZ != null && (interfaceC1616790s4AKl1 = giftContextLIZIZ.kl1()) != null) {
                                interfaceC1616790s4AKl1.LIZ(Boolean.FALSE);
                            }
                        }

                        @Override // X.InterfaceC1642120sj1
                        public final void LIZ(C1642380sjR topView) {
                            InterfaceC1616790s4A<Boolean> interfaceC1616790s4AKl1;
                            ViewGroup viewGroup;
                            Intrinsics.checkNotNullParameter(topView, "topView");
                            FrameLayout frameLayout = this.LIZ.e;
                            if (!isAdded() && frameLayout != null) {
                                View view = topView.LIZ;
                                if (!Intrinsics.areEqual(view.getParent(), frameLayout)) {
                                    ViewParent parent = view.getParent();
                                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                                    }
                                    frameLayout.addView(view, topView.LIZIZ);
                                }
                                c1642400sjT.LIZIZ = topView;
                                InterfaceC1642410sjU interfaceC1642410sjU = topView.LIZJ;
                                if (interfaceC1642410sjU != null) {
                                    interfaceC1642410sjU.LIZ();
                                }
                                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                                if (giftContextLIZIZ != null && (interfaceC1616790s4AKl1 = giftContextLIZIZ.kl1()) != null) {
                                    interfaceC1616790s4AKl1.LIZ(Boolean.TRUE);
                                }
                            }
                        }
                    });
                    Intrinsics.checkNotNullParameter(disposableLIZ, "<set-?>");
                    c1642400sjT.LIZ = disposableLIZ;
                    this.g.put(c1642230sjCLJIIJJI, c1642400sjT);
                }
            }
        }
        Kg();
        GiftPanelScope giftPanelScope = this.d;
        if (giftPanelScope != null) {
            ScopeManager.LIZ.getClass();
            C1647590srq c1647590srq = (C1647590srq) ScopeManager.LJFF(giftPanelScope, C1647590srq.class);
            if (c1647590srq != null) {
                c1647590srq.e.LIZ(new OnDialogFullyShowed(c1647590srq.a.getLocateGiftInfo()));
            }
        }
        GiftPanelScope giftPanelScope2 = this.d;
        if (giftPanelScope2 != null) {
            ScopeManager.LIZ.getClass();
            GiftPanelMonitorService giftPanelMonitorService = (GiftPanelMonitorService) ScopeManager.LJFF(giftPanelScope2, GiftPanelMonitorService.class);
            if (giftPanelMonitorService != null) {
                giftPanelMonitorService.LIZLLL(jCurrentTimeMillis);
            }
        }
    }
}
