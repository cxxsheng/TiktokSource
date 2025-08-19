package com.bytedance.android.live.broadcast.preview.container;

import X.AbstractC1419370mvk;
import X.C1440740nUD;
import X.C1454900nr3;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C785640Ul5;
import X.InterfaceC1162204Zt;
import X.InterfaceC1419010mvA;
import X.InterfaceC1440780nUH;
import X.InterfaceC1445080nbD;
import X.InterfaceC1485280oe3;
import Y.AConsumerS117S0100000_30;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS39S0200100_30;
import kotlin.jvm.internal.ALambdaS56S0100100_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class PreviewVisibilityServiceWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] y;
    public InterfaceC1440780nUH r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5622t;
    public boolean u;
    public boolean v;
    public View w;
    public TextView x;
    public final Lazy p = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 170));
    public boolean s = true;

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final StartLiveViewModel Ah() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.p, this, y[0]);
    }

    public final StartLiveVisibilityContext Bh() {
        return (StartLiveVisibilityContext) this.q.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewVisibilityServiceWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        y = new KProperty[]{propertyReference1Impl};
    }

    public final boolean Ch() {
        if (Ah().Fl1().getValue().intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewVisibilityServiceWidget[");
        sb.append(hashCode());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public PreviewVisibilityServiceWidget() {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        boolean z = false;
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null && currentUser.getSecret() == 1) {
            z = true;
        }
        this.f5622t = z;
        this.u = true;
    }

    public final String zh() {
        Integer numIsChatGroupLive;
        String groupLiveIdList;
        C1440740nUD value;
        PreviewSourceParam value2 = Ah().Vl1().getValue();
        if (value2 != null && (numIsChatGroupLive = value2.isChatGroupLive()) != null && numIsChatGroupLive.intValue() == 1) {
            PreviewSourceParam value3 = Ah().Vl1().getValue();
            String str = null;
            if (value3 != null) {
                groupLiveIdList = value3.getGroupLiveIdList();
            } else {
                groupLiveIdList = null;
            }
            InterfaceC1162204Zt<C1440740nUD> interfaceC1162204ZtDl1 = Ah().dl1();
            if (interfaceC1162204ZtDl1 != null && (value = interfaceC1162204ZtDl1.getValue()) != null) {
                str = value.LIZIZ;
            }
            if (Intrinsics.areEqual(groupLiveIdList, str)) {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ab92);
                Intrinsics.checkNotNull(strLJJIII);
                return strLJJIII;
            }
        }
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11ab93);
        Intrinsics.checkNotNull(strLJJIII2);
        return strLJJIII2;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() throws Throwable {
        final View viewLIZLLL;
        InterfaceC1445080nbD interfaceC1445080nbD;
        final FrameLayout frameLayout;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
        Disposable disposableLIZ;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        Observable<Unit> observableRegisterExternalMethodFactory;
        Disposable disposableSubscribe2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onCreate();
        Bh();
        BroadcastService.Companion.getClass();
        this.r = ((C1454900nr3) BroadcastService.diComponent).LIZJ().LIZ.LJIILIIL.get();
        this.v = false;
        View view = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.context), R.layout.__res_0x7f0d3ea6, null, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            this.x = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a6__res_0x7f0a0bcb);
            if (Jg().gl1().getValue() == LiveMode.MEDIA && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.divider)) != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        this.w = view;
        th(Jg().gl1().getValue());
        Jg().bl1(new ALambdaS914S0100000_30(this, 194));
        Disposable disposableSubscribe3 = Ah().Rl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 195), 117));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe3);
        if (Intrinsics.areEqual(C785640Ul5.LIZ.getValue().LIZ(), Boolean.TRUE)) {
            IBrowserService iBrowserService = (IBrowserService) ServiceManager.getService(IBrowserService.class);
            if (iBrowserService != null && (observableRegisterExternalMethodFactory = iBrowserService.registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: X.0PLq
                @Override // X.AbstractC1419370mvk
                public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
                    Intrinsics.checkNotNullParameter(manager, "manager");
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("live.openRoomMemberLimitExemptionDialog", new BaseStatefulMethod.Provider() { // from class: X.0PLr
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C0PMI();
                        }
                    }));
                }
            })) != null && (disposableSubscribe2 = observableRegisterExternalMethodFactory.subscribe()) != null) {
                IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe2);
            }
            PreviewWidgetContext previewWidgetContextJg = Jg();
            if (previewWidgetContextJg != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) previewWidgetContextJg.F.LIZ(previewWidgetContextJg, PreviewWidgetContext.I[29])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 196), 117))) != null) {
                IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
            }
            PreviewWidgetContext previewWidgetContextJg2 = Jg();
            if (previewWidgetContextJg2 != null && (interfaceC1162204ZtLl1 = previewWidgetContextJg2.ll1()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(interfaceC1162204ZtLl1, new ALambdaS914S0100000_30(this, 197))) != null) {
                IPreviewWidget.DefaultImpls.LIZ(this, disposableLIZ);
            }
        }
        Disposable disposableSubscribe4 = Ah().Fl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS890S0100000_6(this, 30), 117));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe4, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe4);
        InterfaceC1440780nUH interfaceC1440780nUH = this.r;
        if (interfaceC1440780nUH != null && (viewLIZLLL = interfaceC1440780nUH.LIZLLL()) != null && (interfaceC1445080nbD = this.f) != null && (frameLayout = (FrameLayout) interfaceC1445080nbD.findViewById(R.id.a69)) != null) {
            UtilityKotlinExtentionsKt.LJIL(frameLayout);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            frameLayout.addView(viewLIZLLL);
            TimonTransmit.android_view_View_postDelayed(viewLIZLLL, new Runnable() { // from class: X.0WlP
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v17, types: [X.0WlO, android.view.TouchDelegate] */
                /* JADX WARN: Type inference failed for: r2v1, types: [X.0WlO, android.view.TouchDelegate] */
                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    int i2;
                    int i3;
                    View view2 = viewLIZLLL;
                    ViewGroup viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(frameLayout);
                    int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(5);
                    int iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(5);
                    int iLJIIJ3 = UtilityKotlinExtentionsKt.LJIIJ(10);
                    int iLJIIJ4 = UtilityKotlinExtentionsKt.LJIIJ(10);
                    Intrinsics.checkNotNullParameter(view2, "<this>");
                    if (viewGroupLJIILLIIL != 0) {
                        View view3 = view2;
                        while (true) {
                            Object parent = view3.getParent();
                            int i4 = 0;
                            if (parent == viewGroupLJIILLIIL) {
                                int[] locationInAncestor = UIUtils.getLocationInAncestor(view2, viewGroupLJIILLIIL);
                                if (locationInAncestor != null) {
                                    Rect rect = new Rect();
                                    if (locationInAncestor.length > 0) {
                                        i = locationInAncestor[0];
                                    } else {
                                        i = 0;
                                    }
                                    rect.left = i - iLJIIJ;
                                    if (1 < locationInAncestor.length) {
                                        i2 = locationInAncestor[1];
                                    } else {
                                        i2 = 0;
                                    }
                                    rect.top = i2 - iLJIIJ2;
                                    if (locationInAncestor.length > 0) {
                                        i3 = locationInAncestor[0];
                                    } else {
                                        i3 = 0;
                                    }
                                    rect.right = i3 + view2.getWidth() + iLJIIJ3;
                                    if (1 < locationInAncestor.length) {
                                        i4 = locationInAncestor[1];
                                    }
                                    rect.bottom = i4 + view2.getHeight() + iLJIIJ4;
                                    TouchDelegate touchDelegate = new TouchDelegate(rect, view2);
                                    Rect rect2 = new Rect();
                                    TouchDelegate touchDelegate2 = viewGroupLJIILLIIL.getTouchDelegate();
                                    if (touchDelegate2 instanceof C836790WlO) {
                                        TouchDelegate touchDelegate3 = viewGroupLJIILLIIL.getTouchDelegate();
                                        Intrinsics.checkNotNull(touchDelegate3, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.preview.PreviewTouchDelegateComposite");
                                        ((C836790WlO) touchDelegate3).LIZ(touchDelegate);
                                        return;
                                    } else {
                                        if (touchDelegate2 != null) {
                                            ?? r2 = new TouchDelegate(rect2, viewGroupLJIILLIIL) { // from class: X.0WlO
                                                public static final /* synthetic */ int LIZIZ = 0;
                                                public final List<TouchDelegate> LIZ;

                                                public final void LIZ(TouchDelegate delegate) {
                                                    Intrinsics.checkNotNullParameter(delegate, "delegate");
                                                    ((ArrayList) this.LIZ).add(delegate);
                                                }

                                                @Override // android.view.TouchDelegate
                                                public final boolean onTouchEvent(MotionEvent event) {
                                                    Intrinsics.checkNotNullParameter(event, "event");
                                                    float x = event.getX();
                                                    float y2 = event.getY();
                                                    Iterator it = ((ArrayList) this.LIZ).iterator();
                                                    while (true) {
                                                        boolean z = false;
                                                        while (it.hasNext()) {
                                                            TouchDelegate touchDelegate4 = (TouchDelegate) it.next();
                                                            event.setLocation(x, y2);
                                                            if (touchDelegate4.onTouchEvent(event) || z) {
                                                                z = true;
                                                            }
                                                        }
                                                        return z;
                                                    }
                                                }

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(rect2, viewGroupLJIILLIIL);
                                                    Intrinsics.checkNotNullParameter(rect2, "bounds");
                                                    Intrinsics.checkNotNullParameter(viewGroupLJIILLIIL, "delegateView");
                                                    this.LIZ = new ArrayList();
                                                }
                                            };
                                            TouchDelegate touchDelegate4 = viewGroupLJIILLIIL.getTouchDelegate();
                                            Intrinsics.checkNotNullExpressionValue(touchDelegate4, "getTouchDelegate(...)");
                                            r2.LIZ(touchDelegate4);
                                            r2.LIZ(touchDelegate);
                                            viewGroupLJIILLIIL.setTouchDelegate(r2);
                                            return;
                                        }
                                        ?? r0 = new TouchDelegate(rect2, viewGroupLJIILLIIL) { // from class: X.0WlO
                                            public static final /* synthetic */ int LIZIZ = 0;
                                            public final List<TouchDelegate> LIZ;

                                            public final void LIZ(TouchDelegate delegate) {
                                                Intrinsics.checkNotNullParameter(delegate, "delegate");
                                                ((ArrayList) this.LIZ).add(delegate);
                                            }

                                            @Override // android.view.TouchDelegate
                                            public final boolean onTouchEvent(MotionEvent event) {
                                                Intrinsics.checkNotNullParameter(event, "event");
                                                float x = event.getX();
                                                float y2 = event.getY();
                                                Iterator it = ((ArrayList) this.LIZ).iterator();
                                                while (true) {
                                                    boolean z = false;
                                                    while (it.hasNext()) {
                                                        TouchDelegate touchDelegate42 = (TouchDelegate) it.next();
                                                        event.setLocation(x, y2);
                                                        if (touchDelegate42.onTouchEvent(event) || z) {
                                                            z = true;
                                                        }
                                                    }
                                                    return z;
                                                }
                                            }

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(rect2, viewGroupLJIILLIIL);
                                                Intrinsics.checkNotNullParameter(rect2, "bounds");
                                                Intrinsics.checkNotNullParameter(viewGroupLJIILLIIL, "delegateView");
                                                this.LIZ = new ArrayList();
                                            }
                                        };
                                        r0.LIZ(touchDelegate);
                                        viewGroupLJIILLIIL.setTouchDelegate(r0);
                                        return;
                                    }
                                }
                                return;
                            }
                            if (!(parent instanceof View)) {
                                return;
                            } else {
                                view3 = (View) parent;
                            }
                        }
                    }
                }
            }, 2000L);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void Ig(int i) {
        View view = this.w;
        if (view != null) {
            view.setVisibility(i);
        }
    }

    public final void Dh(Function0<Unit> function0) {
        IUser currentUser;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        } else {
            currentUser = null;
        }
        if (currentUser instanceof User) {
            ((InterfaceC1419010mvA) ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().queryUserWithIdExt(((User) currentUser).getIdStr()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS39S0200100_30(this, (PreviewVisibilityServiceWidget) function0, (Function0<Unit>) jCurrentTimeMillis, 3L), 117), new AConsumerS117S0100000_30((Function1) new ALambdaS56S0100100_30(this, jCurrentTimeMillis, 5), 117));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void th(com.bytedance.android.livesdkapi.depend.model.live.LiveMode r6) {
        /*
            r5 = this;
            X.0nYC r0 = r5.d
            if (r0 != 0) goto L5
            return
        L5:
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r5.Jg()
            X.04Zt r0 = r0.gl1()
            java.lang.Object r1 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.MEDIA
            if (r1 != r0) goto L16
            return
        L16:
            boolean r0 = com.bytedance.android.livesdk.config.setting.StartPageAbConfig.LIZLLL()
            if (r0 == 0) goto L94
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r5.Jg()
            X.04Zy r0 = r0.jl1()
            java.lang.Object r3 = r0.getValue()
            X.0nXg r3 = (X.InterfaceC1442890nXg) r3
        L2a:
            if (r3 == 0) goto L82
            com.bytedance.android.live.broadcast.api.model.component.TopAreaComponent r0 = r3.LJFF()
            r4 = 0
            if (r0 == 0) goto L92
            com.bytedance.android.live.broadcast.api.model.component.LocationSubComponent r0 = r0.locationSubComponent
            if (r0 == 0) goto L92
            com.bytedance.android.live.broadcast.api.model.component.BaseComponentModel r0 = r0.base
            if (r0 == 0) goto L92
            java.lang.String r2 = r0.key
        L3d:
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r5.Jg()
            X.04Zt r0 = r0.gl1()
            java.lang.Object r1 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r1 = (com.bytedance.android.livesdkapi.depend.model.live.LiveMode) r1
            java.util.Map r0 = r3.getComponentConfig()
            com.bytedance.android.live.broadcast.api.model.component.ComponentDescription r0 = X.C1442840nXb.LIZ(r2, r1, r0)
            if (r0 == 0) goto L90
            java.lang.Integer r0 = r0.needHide
            if (r0 == 0) goto L90
            int r0 = r0.intValue()
            r3 = 1
            if (r0 != r3) goto L90
        L60:
            android.view.View r1 = r5.w
            if (r1 == 0) goto L8e
            r0 = 2131370910(0x7f0a239e, float:1.836184E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
        L6b:
            android.view.View r1 = r5.w
            if (r1 == 0) goto L76
            r0 = 2131394676(0x7f0a8074, float:1.8410043E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
        L76:
            if (r3 == 0) goto L83
            if (r2 == 0) goto L7d
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r2)
        L7d:
            if (r4 == 0) goto L82
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r4)
        L82:
            return
        L83:
            if (r2 == 0) goto L88
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r2)
        L88:
            if (r4 == 0) goto L82
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r4)
            return
        L8e:
            r2 = r4
            goto L6b
        L90:
            r3 = 0
            goto L60
        L92:
            r2 = r4
            goto L3d
        L94:
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r5.Jg()
            X.04Zy r0 = r0.kl1()
            java.lang.Object r3 = r0.getValue()
            X.0nXg r3 = (X.InterfaceC1442890nXg) r3
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityServiceWidget.th(com.bytedance.android.livesdkapi.depend.model.live.LiveMode):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Eh(android.widget.TextView r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityServiceWidget.Eh(android.widget.TextView, boolean):void");
    }
}
