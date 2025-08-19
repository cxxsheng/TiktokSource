package com.bytedance.android.livesdk.chatroom.progressbar;

import X.AnonymousClass0701;
import X.C06DN;
import X.C06XK;
import X.C06YQ;
import X.C06Z6;
import X.C07GC;
import X.C07GL;
import X.C07JV;
import X.C1528505rs;
import X.C1550005vL;
import X.C1621630sBy;
import X.C1628506Jc;
import X.C1628706Je;
import X.C1637306Mm;
import X.C1699506eM;
import X.C1718006hL;
import X.C1873007Fd;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1631406Kf;
import X.InterfaceC1668106Yi;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.progressbar.widget.VSPlayerControlWidget;
import com.bytedance.android.livesdk.chatroom.progressbar.widget.VsPlayerProgressBarWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.chatroom.widget.PlayerControlWidget;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PlayAreaTetris extends LiveTetris implements InterfaceC1631406Kf {
    public final CompositeDisposable A = new CompositeDisposable();
    public final HashSet<WidgetElement> B = new HashSet<>();
    public final List<Disposable> C = new ArrayList();
    public ViewGroup o;
    public ViewGroup p;
    public ViewGroup q;
    public ViewGroup r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f6277t;
    public ViewGroup u;
    public ViewGroup v;
    public ViewGroup w;
    public ViewGroup x;
    public View y;
    public C1718006hL z;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsJVMKt.listOf(C1550005vL.class);
    }

    public final boolean LJJJJI() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        C1718006hL c1718006hL = this.z;
        if (c1718006hL == null || (interfaceC1162204ZtQl1 = c1718006hL.ql1()) == null || !interfaceC1162204ZtQl1.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
        this.A.clear();
        Iterator<Disposable> it = this.C.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        ((ArrayList) this.C).clear();
    }

    public final void LJJJJIZL() {
        IVSPlayerService iVSPlayerService;
        C06XK c06xkProvideVSPlayerViewControlService;
        ViewGroup viewGroup = this.v;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("firstShowHintContainer");
            viewGroup = null;
        }
        LJJIL(viewGroup, C1637306Mm.class, true, false, null);
        if ((!PadConfigUtils.LIZJ() || C1628506Jc.LIZJ((MiddlewareBaseLayerContext) LJJIJIIJI())) && (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) != null) {
            PlayerViewControl.KEY key = PlayerViewControl.KEY.FirstShowHint;
            PlayerViewControl.Type type = PlayerViewControl.Type.TOP;
            PlayerViewControl.Style style = PlayerViewControl.Style.HIDE;
            ViewGroup viewGroup2 = this.v;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstShowHintContainer");
                viewGroup2 = null;
            }
            c06xkProvideVSPlayerViewControlService.LIZLLL(0.0f, viewGroup2, null, key, style, type, false, false, false);
        }
    }

    public final void LJJJJJ() {
        Disposable disposableLJII;
        Disposable disposableLJII2;
        Disposable disposableLJII3;
        Disposable disposableLJII4;
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        if (dataCenter != null) {
            C07GC.B2.getClass();
            Property<C1873007Fd> propertyDB = C07GL.LIZ(dataCenter).dB("room_auth_pc_play");
            if (propertyDB != null && (disposableLJII4 = RxUtilKt.LJII(propertyDB, AFLambdaS355S0000000_3.get$arr$(165))) != null) {
                ((ArrayList) this.C).add(disposableLJII4);
            }
        }
        DataCenter dataCenter2 = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        if (dataCenter2 != null) {
            C07GC.B2.getClass();
            Property<C1873007Fd> propertyDB2 = C07GL.LIZ(dataCenter2).dB("room_auth_pad_play");
            if (propertyDB2 != null && (disposableLJII3 = RxUtilKt.LJII(propertyDB2, AFLambdaS355S0000000_3.get$arr$(166))) != null) {
                ((ArrayList) this.C).add(disposableLJII3);
            }
        }
        DataCenter dataCenter3 = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        if (dataCenter3 != null) {
            C07GC.B2.getClass();
            Property<C1873007Fd> propertyDB3 = C07GL.LIZ(dataCenter3).dB("room_auth_cast_screen_explicit");
            if (propertyDB3 != null && (disposableLJII2 = RxUtilKt.LJII(propertyDB3, AFLambdaS355S0000000_3.get$arr$(167))) != null) {
                ((ArrayList) this.C).add(disposableLJII2);
            }
        }
        DataCenter dataCenter4 = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        if (dataCenter4 != null) {
            C07GC.B2.getClass();
            Property<C1873007Fd> propertyDB4 = C07GL.LIZ(dataCenter4).dB("room_auth_landscape");
            if (propertyDB4 != null && (disposableLJII = RxUtilKt.LJII(propertyDB4, AFLambdaS355S0000000_3.get$arr$(168))) != null) {
                ((ArrayList) this.C).add(disposableLJII);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:274:0x0508, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:231:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x044a  */
    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ() {
        /*
            Method dump skipped, instructions count: 1297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.progressbar.PlayAreaTetris.LJJIJLIJ():void");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d4199);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.o2z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.o = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.th0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.p = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.th6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.q = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.u2j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.r = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.jn1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.s = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id._0hw_res_0x7f0aaca4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f6277t = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.onp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.x = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.tjg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.u = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.isi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.v = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.b82);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.w = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.y = viewLIZJ;
        return viewLIZJ;
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        DataCenter dataCenter;
        float f;
        C06XK c06xkProvideVSPlayerViewControlService;
        C06XK c06xkProvideVSPlayerViewControlService2;
        Intrinsics.checkNotNullParameter(event, "event");
        ViewGroup viewGroup = null;
        if (event instanceof C1550005vL) {
            if (PadConfigUtils.LIZJ() && (dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter()) != null && DataCenterExtensionsKt.LIZLLL(dataCenter, true) && !C1628506Jc.LIZJ((MiddlewareBaseLayerContext) LJJIJIIJI())) {
                boolean zLJIIL = OrientationUtils.LJIIL();
                ViewGroup viewGroup2 = this.q;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playControlContainer");
                    viewGroup2 = null;
                }
                UIUtils.updateLayoutMargin(viewGroup2, C1621630sBy.LIZJ(12.0f), -3, -3, -3);
                ViewGroup viewGroup3 = this.p;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playBottomArea");
                    viewGroup3 = null;
                }
                if (PadConfigUtils.LIZJ() && OrientationUtils.LJIIL()) {
                    f = 68.0f;
                } else {
                    f = 7.0f;
                }
                viewGroup3.setPadding(0, 0, 0, C1621630sBy.LIZJ(f));
                ViewGroup viewGroup4 = this.o;
                if (viewGroup4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("castScreenContainer");
                } else {
                    viewGroup = viewGroup4;
                }
                UtilityKotlinExtentionsKt.LJJII(viewGroup, !zLJIIL);
                if (zLJIIL && (c06xkProvideVSPlayerViewControlService = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerViewControlService(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) != null && !c06xkProvideVSPlayerViewControlService.getVisibilityStatus() && (c06xkProvideVSPlayerViewControlService2 = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerViewControlService(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) != null) {
                    c06xkProvideVSPlayerViewControlService2.setVisibilityStatus(true);
                    return;
                }
                return;
            }
            return;
        }
        if (event instanceof C1628706Je) {
            ViewGroup viewGroup5 = this.o;
            if (viewGroup5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("castScreenContainer");
            } else {
                viewGroup = viewGroup5;
            }
            event.getClass();
            UtilityKotlinExtentionsKt.LJJII(viewGroup, false);
        }
    }

    public final void LJJJJL(boolean z, boolean z2) {
        if (z && !z2) {
            View view = this.y;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
                return;
            }
            return;
        }
        View view2 = this.y;
        if (view2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(view2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJIL(PlayerViewControl.KEY key, Widget widget) {
        InterfaceC1668106Yi interfaceC1668106Yi;
        PlayerViewControl.Type type;
        C06XK c06xkProvideVSPlayerViewControlService;
        ViewGroup viewGroup = widget.containerView;
        if (viewGroup != null) {
            if (widget instanceof InterfaceC1668106Yi) {
                interfaceC1668106Yi = (InterfaceC1668106Yi) widget;
            } else {
                interfaceC1668106Yi = null;
            }
            if (C1628506Jc.LIZJ((MiddlewareBaseLayerContext) LJJIJIIJI())) {
                type = PlayerViewControl.Type.ALPHA;
            } else {
                type = PlayerViewControl.Type.BOTTOM;
            }
            C06YQ c06yq = new C06YQ(0.0f, viewGroup, interfaceC1668106Yi, key, PlayerViewControl.Style.HIDE, type, true, false, false);
            IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
            if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) != null) {
                c06xkProvideVSPlayerViewControlService.LJ(key);
                c06xkProvideVSPlayerViewControlService.LIZIZ(c06yq);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJJJL(boolean z, boolean z2) {
        WidgetElement next;
        WidgetElement next2;
        Widget widget;
        Widget widget2;
        C06XK c06xkProvideVSPlayerViewControlService;
        PlayerViewControl playerViewControl;
        ViewGroup viewGroup;
        InterfaceC1668106Yi interfaceC1668106Yi;
        PadOrientation value;
        C06XK c06xkProvideVSPlayerViewControlService2;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyLJII;
        ViewGroup viewGroup2 = null;
        if (z) {
            ViewGroup viewGroup3 = this.r;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressAreaContainer");
                viewGroup3 = null;
            }
            UtilityKotlinExtentionsKt.LJIL(viewGroup3);
            ViewGroup viewGroup4 = this.r;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressAreaContainer");
                viewGroup4 = null;
            }
            Object[] objArr = new Object[1];
            ViewGroup viewGroup5 = this.p;
            if (viewGroup5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playBottomArea");
                viewGroup5 = null;
            }
            objArr[0] = viewGroup5;
            LJJJJ(this, VsPlayerProgressBarWidget.class, viewGroup4, true, objArr, 16);
            if (C06DN.LIZJ((MiddlewareBaseLayerContext) LJJIJIIJI())) {
                ViewGroup viewGroup6 = this.q;
                if (viewGroup6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playControlContainer");
                    viewGroup6 = null;
                }
                UtilityKotlinExtentionsKt.LJIL(viewGroup6);
                ViewGroup viewGroup7 = this.q;
                if (viewGroup7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playControlContainer");
                    viewGroup7 = null;
                }
                LJJJJ(this, VSPlayerControlWidget.class, viewGroup7, false, null, 24);
            } else {
                ViewGroup viewGroup8 = this.q;
                if (viewGroup8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playControlContainer");
                    viewGroup8 = null;
                }
                UtilityKotlinExtentionsKt.LJIJI(viewGroup8);
            }
            if (PadConfigUtils.LIZJ()) {
                C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), null);
                if (c07jvLJIJI != null && (interfaceC1162704ZyLJII = c07jvLJIJI.LJII()) != null) {
                    value = interfaceC1162704ZyLJII.getValue();
                } else {
                    value = null;
                }
                if (value == PadOrientation.LANDSCAPE && (c06xkProvideVSPlayerViewControlService2 = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerViewControlService(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) != null) {
                    c06xkProvideVSPlayerViewControlService2.setVisibilityStatus(true);
                }
            }
            ViewGroup viewGroup9 = this.f6277t;
            if (viewGroup9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thumbProcessContainer");
                viewGroup9 = null;
            }
            LJJJJ(this, C06Z6.class, viewGroup9, false, null, 28);
            if (z2) {
                IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                if (iVSPlayerService != null) {
                    c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
                } else {
                    c06xkProvideVSPlayerViewControlService = null;
                }
                Iterator<WidgetElement> it = this.B.iterator();
                while (it.hasNext()) {
                    Widget widget3 = (Widget) it.next().LJFF(Widget.class);
                    if (widget3 != 0 && (playerViewControl = (PlayerViewControl) widget3.getClass().getAnnotation(PlayerViewControl.class)) != null && (viewGroup = widget3.containerView) != null) {
                        PlayerViewControl.KEY key = playerViewControl.key();
                        if (widget3 instanceof InterfaceC1668106Yi) {
                            interfaceC1668106Yi = (InterfaceC1668106Yi) widget3;
                        } else {
                            interfaceC1668106Yi = null;
                        }
                        C06YQ c06yq = new C06YQ(playerViewControl.attachMarginDp(), viewGroup, interfaceC1668106Yi, key, playerViewControl.style(), playerViewControl.type(), playerViewControl.needDynamicControl(), playerViewControl.ignoreLock(), playerViewControl.reverse());
                        if (c06xkProvideVSPlayerViewControlService != null) {
                            c06xkProvideVSPlayerViewControlService.LIZIZ(c06yq);
                        }
                    }
                }
            }
            if (!PadConfigUtils.LIZJ()) {
                Iterator<WidgetElement> it2 = this.B.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (next.LJFF(Widget.class) instanceof VsPlayerProgressBarWidget) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                WidgetElement widgetElement = next;
                if (widgetElement != null && (widget2 = (Widget) widgetElement.LJFF(Widget.class)) != null) {
                    LJJJIL(PlayerViewControl.KEY.ProgressBar, widget2);
                }
                Iterator<WidgetElement> it3 = this.B.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next2 = it3.next();
                        if (next2.LJFF(Widget.class) instanceof PlayerControlWidget) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                WidgetElement widgetElement2 = next2;
                if (widgetElement2 != null && (widget = (Widget) widgetElement2.LJFF(Widget.class)) != null) {
                    LJJJIL(PlayerViewControl.KEY.LivePlayControl, widget);
                    return;
                }
                return;
            }
            return;
        }
        Iterator<WidgetElement> it4 = this.B.iterator();
        while (it4.hasNext()) {
            LJJIIZI(it4.next());
        }
        this.B.clear();
        ViewGroup viewGroup10 = this.r;
        if (viewGroup10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressAreaContainer");
            viewGroup10 = null;
        }
        UtilityKotlinExtentionsKt.LJIJI(viewGroup10);
        ViewGroup viewGroup11 = this.q;
        if (viewGroup11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playControlContainer");
        } else {
            viewGroup2 = viewGroup11;
        }
        UtilityKotlinExtentionsKt.LJIJI(viewGroup2);
    }

    public static void LJJJJ(PlayAreaTetris playAreaTetris, Class cls, ViewGroup viewGroup, boolean z, Object[] objArr, int i) {
        Object[] objArr2 = objArr;
        boolean z2 = z;
        if ((i & 4) != 0) {
            z2 = true;
        }
        if ((i & 8) != 0) {
            objArr2 = null;
        }
        playAreaTetris.B.add(playAreaTetris.LJJIL(viewGroup, cls, z2, false, objArr2));
    }
}
