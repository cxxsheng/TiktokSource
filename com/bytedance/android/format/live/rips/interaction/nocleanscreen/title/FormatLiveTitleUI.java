package com.bytedance.android.format.live.rips.interaction.nocleanscreen.title;

import X.AbstractC1443570nYm;
import X.C1621630sBy;
import X.C2277121Dxr;
import X.C2277361DyF;
import X.C2277931DzA;
import X.C777160UTv;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1728110uxi;
import Y.AConsumerS136S0100000_49;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes46.dex */
public final class FormatLiveTitleUI extends RipsUI<FormatLiveTitleLogic, C777160UTv> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public CompositeDisposable cd;
    public View clInfoContainer;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public TextView titleText;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d3b8e;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C777160UTv initialState() {
        return new C777160UTv(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public FormatLiveTitleLogic provideLogic() {
        return new FormatLiveTitleLogic(getInjectionAware());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveTitleUI.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        CompositeDisposable compositeDisposable = this.cd;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.cd = null;
        EventBusWrapper.unregister(this);
    }

    private final void updateTitleContent(String str) {
        TextView textView = this.titleText;
        if (textView != null) {
            if (str.length() == 0) {
                str = "AI互动空间";
            }
            textView.setText(str);
        }
    }

    public final void handleTitle(FormatLivePlayInfo formatLivePlayInfo) {
        if (formatLivePlayInfo != null) {
            updateTitleContent(FormatUtil.LJIIIZ(formatLivePlayInfo));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        this.clInfoContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.dpr);
        this.titleText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.v02);
        return viewOnCreateView;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2277121Dxr event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String sliceName = event.LIZ.getSliceName();
        if (sliceName == null) {
            sliceName = "";
        }
        updateTitleContent(sliceName);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveTitleUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.liveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        String str;
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1;
        Observable<AbstractC1443570nYm<FormatLivePlayInfo>> observableOnValueChanged;
        Disposable disposableSubscribe;
        C2277931DzA c2277931DzA2;
        C2277931DzA c2277931DzA3;
        InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl12;
        C2277931DzA c2277931DzA4;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C2277931DzA c2277931DzA5;
        TextView textView;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        CompositeDisposable compositeDisposable = this.cd;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.cd = new CompositeDisposable();
        int iLJJI = C1621630sBy.LJJI();
        if (iLJJI > 0) {
            TextView textView2 = this.titleText;
            if (textView2 != null) {
                textView2.setMaxWidth(iLJJI - C1621630sBy.LIZJ(172.0f));
            }
            FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
            if (liveServiceLogic != null && (c2277931DzA5 = liveServiceLogic.c) != null && C2277361DyF.LIZIZ(c2277931DzA5) && (textView = this.titleText) != null) {
                textView.setMaxWidth(iLJJI - C1621630sBy.LIZJ(196.0f));
            }
        }
        FormatLiveServiceLogic liveServiceLogic2 = getLiveServiceLogic();
        if (liveServiceLogic2 == null || (c2277931DzA4 = liveServiceLogic2.c) == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c2277931DzA4.D.LIZ(c2277931DzA4, C2277931DzA.L1[28])) == null || (str = (String) interfaceC1162304Zu.getValue()) == null) {
            str = "";
        }
        updateTitleContent(str);
        FormatLiveServiceLogic liveServiceLogic3 = getLiveServiceLogic();
        FormatLivePlayInfo value = null;
        if (liveServiceLogic3 != null && (c2277931DzA2 = liveServiceLogic3.c) != null && c2277931DzA2.ol1() != null) {
            FormatLiveServiceLogic liveServiceLogic4 = getLiveServiceLogic();
            if (liveServiceLogic4 != null && (c2277931DzA3 = liveServiceLogic4.c) != null && (interfaceC1162704ZyOl12 = c2277931DzA3.ol1()) != null) {
                value = interfaceC1162704ZyOl12.getValue();
            }
            handleTitle(value);
        }
        FormatLiveServiceLogic liveServiceLogic5 = getLiveServiceLogic();
        if (liveServiceLogic5 != null && (c2277931DzA = liveServiceLogic5.c) != null && (interfaceC1162704ZyOl1 = c2277931DzA.ol1()) != null && (observableOnValueChanged = interfaceC1162704ZyOl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 66), 26))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
        }
        EventBusWrapper.register(this);
    }
}
