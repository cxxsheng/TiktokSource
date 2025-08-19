package X;

import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLayoutAbility;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility;
import com.bytedance.android.livesdkapi.service.vs.IPaidInRoomFloatWindowAbilityCenter;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Vr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1916007Vr implements InterfaceC1916207Vt, C07VH {
    public final IPaidScope a;
    public final String b;
    public C1910207Tl c;

    @Override // X.InterfaceC1916207Vt
    public final void A7() {
        C1910207Tl c1910207Tl = this.c;
        if (c1910207Tl != null) {
            c1910207Tl.LIZIZ();
        }
    }

    @Override // X.InterfaceC1916207Vt
    public final void h3() {
        C1910207Tl c1910207Tl = this.c;
        if (c1910207Tl != null) {
            c1910207Tl.LIZJ();
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        IPaidInRoomFloatWindowAbilityCenter iPaidInRoomFloatWindowAbilityCenter = (IPaidInRoomFloatWindowAbilityCenter) ServiceManager.getService(IPaidInRoomFloatWindowAbilityCenter.class);
        if (iPaidInRoomFloatWindowAbilityCenter != null) {
            iPaidInRoomFloatWindowAbilityCenter.registerWindowLayoutAbility(null);
        }
        IPaidInRoomFloatWindowAbilityCenter iPaidInRoomFloatWindowAbilityCenter2 = (IPaidInRoomFloatWindowAbilityCenter) ServiceManager.getService(IPaidInRoomFloatWindowAbilityCenter.class);
        if (iPaidInRoomFloatWindowAbilityCenter2 != null) {
            iPaidInRoomFloatWindowAbilityCenter2.registerWindowWidgetAbility(null);
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        Observable<C18485075s> observableRegisterJsEventSubscriber;
        Observable<C18485075s> observableObserveOn;
        InterfaceC918970Zue interfaceC918970Zue;
        ALogger.i(this.b, "onStart WTFFFFFFF");
        IPaidInRoomFloatWindowAbilityCenter iPaidInRoomFloatWindowAbilityCenter = (IPaidInRoomFloatWindowAbilityCenter) ServiceManager.getService(IPaidInRoomFloatWindowAbilityCenter.class);
        if (iPaidInRoomFloatWindowAbilityCenter != null) {
            final IPaidScope iPaidScope = this.a;
            iPaidInRoomFloatWindowAbilityCenter.registerWindowLayoutAbility(new AbsLiveBizWindowLayoutAbility(iPaidScope) { // from class: X.07Vs
                public final IPaidScope LIZIZ;

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
                public final String getBizTag() {
                    return "paid_inroom_small_window";
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
                public final boolean enable() {
                    return this.LIZIZ.getPaidSceneViewEntry().isInRoom();
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLayoutAbility
                public final FrameLayout.LayoutParams getCloseBtnLayoutParams(FrameLayout.LayoutParams layoutParams) {
                    if (layoutParams == null) {
                        return null;
                    }
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
                    layoutParams2.gravity = 8388659;
                    return layoutParams2;
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLayoutAbility
                public final FrameLayout.LayoutParams getMuteBtnLayoutParams(FrameLayout.LayoutParams layoutParams) {
                    if (layoutParams == null) {
                        return null;
                    }
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
                    layoutParams2.gravity = 8388661;
                    return layoutParams2;
                }

                {
                    Intrinsics.checkNotNullParameter(iPaidScope, "paidScope");
                    this.LIZIZ = iPaidScope;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PaidLiveInRoomFloatWindowLayoutAbility[");
                    sb.append(hashCode());
                    sb.append("][");
                    sb.append(iPaidScope.getPaidSceneViewEntry());
                    sb.append(']');
                    StringBuilderCache.release(sb);
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLayoutAbility
                public final RelativeLayout.LayoutParams getBizWindowLayoutParams(int i, int i2, RelativeLayout.LayoutParams layoutParams) {
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(layoutParams);
                    if (i > i2) {
                        layoutParams2.width = UtilityKotlinExtentionsKt.LJIIJ(175);
                        layoutParams2.height = UtilityKotlinExtentionsKt.LJIIJ(99);
                        layoutParams2.bottomMargin = (ScreenUtils.getScreenHeight() - UtilityKotlinExtentionsKt.LJIIJ(99)) / 2;
                        return layoutParams2;
                    }
                    layoutParams2.width = UtilityKotlinExtentionsKt.LJIIJ(99);
                    layoutParams2.height = UtilityKotlinExtentionsKt.LJIIJ(175);
                    layoutParams2.bottomMargin = (ScreenUtils.getScreenHeight() - UtilityKotlinExtentionsKt.LJIIJ(175)) / 2;
                    return layoutParams2;
                }
            });
        }
        IPaidInRoomFloatWindowAbilityCenter iPaidInRoomFloatWindowAbilityCenter2 = (IPaidInRoomFloatWindowAbilityCenter) ServiceManager.getService(IPaidInRoomFloatWindowAbilityCenter.class);
        if (iPaidInRoomFloatWindowAbilityCenter2 != null) {
            final IPaidScope iPaidScope2 = this.a;
            iPaidInRoomFloatWindowAbilityCenter2.registerWindowWidgetAbility(new AbsLiveBizWindowWidgetAbility(iPaidScope2) { // from class: X.07Vq
                public final IPaidScope LIZIZ;

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
                public final String getBizTag() {
                    return "paid_inroom_small_window";
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
                public final boolean enable() {
                    return this.LIZIZ.getPaidSceneViewEntry().isInRoom();
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility
                public final void onAttach() {
                    IPaidScope iPaidScope3 = this.LIZIZ;
                    ScopeManager.LIZ.getClass();
                    InterfaceC1916207Vt interfaceC1916207Vt = (InterfaceC1916207Vt) ScopeManager.LJFF(iPaidScope3, InterfaceC1916207Vt.class);
                    if (interfaceC1916207Vt != null) {
                        interfaceC1916207Vt.A7();
                    }
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility
                public final void onDetach() {
                    IPaidScope iPaidScope3 = this.LIZIZ;
                    ScopeManager.LIZ.getClass();
                    InterfaceC1916207Vt interfaceC1916207Vt = (InterfaceC1916207Vt) ScopeManager.LJFF(iPaidScope3, InterfaceC1916207Vt.class);
                    if (interfaceC1916207Vt != null) {
                        interfaceC1916207Vt.h3();
                    }
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility
                public final void onBizInteractViewClick() {
                    C07PH c07phRg = C07NN.LIZIZ(this.LIZIZ).Rg();
                    if (c07phRg != null) {
                        c07phRg.Tb(false);
                    }
                    C07OB roomContext = this.LIZIZ.getPaidScopeDataProvider().getRoomContext();
                    if (roomContext != null) {
                        roomContext.AE0().setValue(Boolean.FALSE);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(iPaidScope2, "paidScope");
                    this.LIZIZ = iPaidScope2;
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility
                public final View getBizInteractView(Context context, int i, int i2) {
                    IPaidScope iPaidScope3 = this.LIZIZ;
                    ScopeManager.LIZ.getClass();
                    InterfaceC1916207Vt interfaceC1916207Vt = (InterfaceC1916207Vt) ScopeManager.LJFF(iPaidScope3, InterfaceC1916207Vt.class);
                    if (interfaceC1916207Vt != null) {
                        return interfaceC1916207Vt.m2(context);
                    }
                    return null;
                }
            });
        }
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService != null && (observableRegisterJsEventSubscriber = iBaseBrowserService.registerJsEventSubscriber("livePanelHandler")) != null && (observableObserveOn = observableRegisterJsEventSubscriber.observeOn(AndroidSchedulers.mainThread())) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableObserveOn.as(C1634230sWI.LJFF(this.a.getPaidScopeDataProvider().LIZ()))) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3(this, 597));
        }
    }

    public final void LIZ(String str) {
        ALogger.i(this.b, str);
    }

    @Override // X.InterfaceC1916207Vt
    public final C1910207Tl m2(Context context) {
        if (context == null) {
            return null;
        }
        if (this.c == null) {
            this.c = new C1910207Tl(this.a, context);
        }
        return this.c;
    }

    public C1916007Vr(IPaidScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidRoomInRoomFloatWindowAbility[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(scope.getPaidSceneViewEntry());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
    }
}
