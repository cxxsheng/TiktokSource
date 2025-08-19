package com.bytedance.android.live.broadcast.widget;

import X.C1441490nVQ;
import X.C1441520nVT;
import X.C1441540nVV;
import X.C1443220nYD;
import X.C2359291HGy;
import X.C289910BHu;
import X.C638160Otn;
import X.C910530Zh2;
import X.InterfaceC1162704Zy;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.engine.MediaEngineFactory;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

@ToolAreaItem(key = "NETWORK_DIAGNOSTICS")
/* loaded from: classes25.dex */
public final class LiveSettingBetterCdnWidget extends AbsRecyclablePreviewWidget {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f5673t;
    public final Function0<Unit> o;
    public final Lazy p;
    public final Lazy q;
    public BetterCdnDialogFragment r;
    public View s;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "LiveSettingBetterCdnWidget";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        C1441520nVT.LIZIZ();
        return R.layout.__res_0x7f0d3ea7;
    }

    public final StartLiveViewModel uh() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.q, this, f5673t[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LiveSettingBetterCdnWidget.class, "startLiveEventViewModel", "getStartLiveEventViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveEventViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(LiveSettingBetterCdnWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        f5673t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Unit unit;
        try {
            BetterCdnDialogFragment betterCdnDialogFragment = this.r;
            if (betterCdnDialogFragment != null) {
                betterCdnDialogFragment.dismissAllowingStateLoss();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.w.liv470", "ounl", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.r = null;
    }

    public final void vh() {
        if (C638160Otn.LIZLLL(uh().rl1().getValue())) {
            ToastUtil.centerToast(R.string.__res_0x7f11ab63);
            return;
        }
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_PREVIEW_CHOOSE_BETTER_CDN_DOT_SHOW;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, 2);
        if (C910530Zh2.LIZ()) {
            View view = this.s;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
            }
        } else {
            View view2 = this.s;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(view2);
            }
        }
        C1441490nVQ c1441490nVQ = this.j;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIILL(C910530Zh2.LIZ(), true);
        }
        this.o.invoke();
        MediaEngineFactory.getVersion();
        if (Ig().pl1().getValue().booleanValue()) {
            C1443220nYD c1443220nYD = BetterCdnDialogFragment.Companion;
            DataCenter dataCenter = this.dataCenter;
            StartLiveEventViewModel eventModel = (StartLiveEventViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.p, this, f5673t[0]);
            StartLiveViewModel startLiveViewModel = uh();
            c1443220nYD.getClass();
            Intrinsics.checkNotNullParameter(eventModel, "eventModel");
            Intrinsics.checkNotNullParameter(startLiveViewModel, "startLiveViewModel");
            BetterCdnDialogFragment betterCdnDialogFragment = new BetterCdnDialogFragment();
            betterCdnDialogFragment.mDataCenter = dataCenter;
            betterCdnDialogFragment.mEventModel = eventModel;
            betterCdnDialogFragment.mStartLiveViewModel = startLiveViewModel;
            this.r = betterCdnDialogFragment;
            Context context = this.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            betterCdnDialogFragment.show(supportFragmentManager, "BetterCdnDialogFragment");
        } else {
            C1443220nYD c1443220nYD2 = BetterCdnDialogFragment.Companion;
            DataCenter dataCenter2 = this.dataCenter;
            StartLiveEventViewModel eventModel2 = (StartLiveEventViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.p, this, f5673t[0]);
            StartLiveViewModel startLiveViewModel2 = uh();
            c1443220nYD2.getClass();
            Intrinsics.checkNotNullParameter(eventModel2, "eventModel");
            Intrinsics.checkNotNullParameter(startLiveViewModel2, "startLiveViewModel");
            BetterCdnDialogFragment betterCdnDialogFragment2 = new BetterCdnDialogFragment();
            betterCdnDialogFragment2.mDataCenter = dataCenter2;
            betterCdnDialogFragment2.mEventModel = eventModel2;
            betterCdnDialogFragment2.mStartLiveViewModel = startLiveViewModel2;
            Context context2 = this.context;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager2 = ((FragmentActivity) context2).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
            betterCdnDialogFragment2.show(supportFragmentManager2, "BetterCdnDialogFragment");
        }
        if (C1441540nVV.LIZ().booleanValue()) {
            Map<String, String> extra = C1441520nVT.LJFF(this.i, "live_take_page", Ig().gl1().getValue());
            Intrinsics.checkNotNullParameter(extra, "extra");
            extra.putAll(C910530Zh2.LIZIZ());
            C2359291HGy.LIZLLL().sendLog("live_take_nettest_button_click", extra, new Object[0]);
        }
    }

    public LiveSettingBetterCdnWidget(Function0<Unit> onShowPicker) {
        Intrinsics.checkNotNullParameter(onShowPicker, "onShowPicker");
        this.o = onShowPicker;
        this.p = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveEventViewModel.class);
        this.q = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onInit(objArr);
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.bv__res_0x7f0a1066);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1441520nVT.LIZIZ();
        this.i = "setting_panel";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Pair<Integer, Integer> value;
        InterfaceC1162704Zy<Pair<Integer, Integer>> interfaceC1162704ZyRl1;
        super.onLoad(objArr);
        if (!C1441540nVV.LIZIZ()) {
            StartLiveViewModel startLiveViewModelUh = uh();
            if (startLiveViewModelUh != null && (interfaceC1162704ZyRl1 = startLiveViewModelUh.rl1()) != null) {
                value = interfaceC1162704ZyRl1.getValue();
            } else {
                value = null;
            }
            if ((!C638160Otn.LIZLLL(value)) && C910530Zh2.LIZJ(Ig().gl1().getValue())) {
                th();
            } else {
                dc();
            }
        }
        if (C910530Zh2.LIZ()) {
            View view = this.s;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
            }
        } else {
            View view2 = this.s;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(view2);
            }
        }
        this.h = new ALambdaS914S0100000_30(this, 339);
        IPreviewWidget.DefaultImpls.LJ(this, new ALambdaS861S0100000_30(this, 256));
        this.k = new ALambdaS861S0100000_30(this, 257);
    }
}
