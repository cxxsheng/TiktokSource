package com.bytedance.android.format.live.rips.interaction.nocleanscreen;

import X.AnonymousClass1812;
import X.C1708080uRP;
import X.C2277931DzA;
import X.InterfaceC1162704Zy;
import X.InterfaceC1728110uxi;
import Y.AConsumerS135S0100000_48;
import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.api.IFormatLiveMiniPlayApi;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes46.dex */
public final class FormatLiveMiniPlayUI extends RipsUI<NothingLogic, C1708080uRP> implements IFormatLiveMiniPlayApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final AnonymousClass1812 Companion;
    public static boolean showEducationOnce;
    public static boolean showRedDotOnce;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public final Handler mainHandler;
    public boolean shownRedDot;
    public int state;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d123d;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveMiniPlayUI.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new AnonymousClass1812();
        showRedDotOnce = true;
        showEducationOnce = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveMiniPlayUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.liveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FormatLiveMiniPlayUI_<init>_mainHandler");
        this.mainHandler = transmitHandler;
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveMiniPlayApi
    public void showMiniPlayIcon(boolean z) {
        C2277931DzA c2277931DzA;
        if (!z) {
            this.state = 2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.button).setVisibility(8);
            return;
        }
        if (this.state != 0) {
            return;
        }
        this.state = 1;
        FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
        if (liveServiceLogic != null && (c2277931DzA = liveServiceLogic.c) != null) {
            InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1 = c2277931DzA.ol1();
            FormatLivePlayInfo value = interfaceC1162704ZyOl1.getValue();
            if (value != null) {
                onData(c2277931DzA, value);
            } else {
                interfaceC1162704ZyOl1.onValueChanged().subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS521S0200000_49(this, c2277931DzA, 8), 2));
            }
        }
    }

    private final StringBuilder key(StringBuilder sb, String str) {
        sb.append('&');
        sb.append(str);
        sb.append('=');
        return sb;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onData(final X.C2277931DzA r25, final com.bytedance.android.format.model.FormatLivePlayInfo r26) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.live.rips.interaction.nocleanscreen.FormatLiveMiniPlayUI.onData(X.1DzA, com.bytedance.android.format.model.FormatLivePlayInfo):void");
    }
}
