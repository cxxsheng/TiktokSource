package com.bytedance.android.format.live.rips.interaction.nocleanscreen;

import X.C0P9F;
import X.C1708080uRP;
import X.C2277361DyF;
import X.C2277931DzA;
import X.C2278441Dzz;
import X.C2278481E0d;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1728110uxi;
import X.InterfaceC2278411Dzw;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.message.LiveMsgCustomConfigChangeReq;
import com.bytedance.android.format.live.message.LiveMsgType;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.FormatLiveBgmSwitchUI;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveMessageServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes46.dex */
public final class FormatLiveBgmSwitchUI extends RipsUI<NothingLogic, C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C2278481E0d Companion;
    public int bgmStatus;
    public CompositeDisposable cd;
    public final Lazy formatRoomContext$delegate;
    public boolean isRequest;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;
    public final ReadOnlyProperty messageServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d122c;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final FormatLiveMessageServiceLogic getMessageServiceLogic() {
        return (FormatLiveMessageServiceLogic) this.messageServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final C2277931DzA getFormatRoomContext() {
        return (C2277931DzA) this.formatRoomContext$delegate.getValue();
    }

    public final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        CompositeDisposable compositeDisposable = this.cd;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.cd = null;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1E0d] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveBgmSwitchUI.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveBgmSwitchUI.class, "messageServiceLogic", "getMessageServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveMessageServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLiveBgmSwitchUI.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        Companion = new Object() { // from class: X.1E0d
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveBgmSwitchUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.liveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.formatRoomContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 47));
        this.messageServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveMessageServiceLogic.class, null);
        this.logServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
    }

    public final void sendBgmStatusChangeMsg(final boolean z) {
        FormatLiveMessageServiceLogic messageServiceLogic = getMessageServiceLogic();
        if (messageServiceLogic != null) {
            LiveMsgCustomConfigChangeReq liveMsgCustomConfigChangeReq = new LiveMsgCustomConfigChangeReq();
            liveMsgCustomConfigChangeReq.LIZ(LiveMsgCustomConfigChangeReq.CustomConfigType.CustomConfigType_BGM.getType());
            liveMsgCustomConfigChangeReq.LIZIZ(z);
            String payload = FormatExtensionKtKt.toJSONString(liveMsgCustomConfigChangeReq);
            C0P9F c0p9f = new C0P9F() { // from class: X.1DzC
                @Override // X.C0P9F
                public final void onSuccess(long j) {
                    String str;
                    InterfaceC1162204Zt<String> interfaceC1162204ZtEl1;
                    String value;
                    FormatLiveRoom.CustomConfig customConfig;
                    InterfaceC1162204Zt<Integer> interfaceC1162204ZtOl1;
                    int i;
                    C2277931DzA formatRoomContext = this.LIZ.getFormatRoomContext();
                    if (formatRoomContext != null && (interfaceC1162204ZtOl1 = formatRoomContext.Ol1()) != null) {
                        if (z) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                        interfaceC1162204ZtOl1.setValue(Integer.valueOf(i));
                    }
                    C2277931DzA formatRoomContext2 = this.LIZ.getFormatRoomContext();
                    if (formatRoomContext2 != null && (interfaceC1162204ZtEl1 = formatRoomContext2.el1()) != null && (value = interfaceC1162204ZtEl1.getValue()) != null) {
                        boolean z2 = z;
                        FormatLiveRoom formatLiveRoomLJI = C2278361Dzr.LJI(value);
                        if (formatLiveRoomLJI != null && (customConfig = formatLiveRoomLJI.getCustomConfig()) != null) {
                            customConfig.setEnableBgm(z2);
                        }
                    }
                    FormatLiveBgmSwitchUI formatLiveBgmSwitchUI = this.LIZ;
                    formatLiveBgmSwitchUI.isRequest = false;
                    FormatLiveLogServiceLogic logServiceLogic = formatLiveBgmSwitchUI.getLogServiceLogic();
                    if (logServiceLogic != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (z) {
                            str = "open";
                        } else {
                            str = "close";
                        }
                        linkedHashMap.put("to_status", str);
                        logServiceLogic.LJIIZILJ("avatar_live_avatar_music_status_switch", linkedHashMap);
                    }
                }

                @Override // X.C0P9F
                public final void LIZ(int i, long j, String str) {
                    this.LIZ.isRequest = false;
                }
            };
            Intrinsics.checkNotNullParameter(payload, "payload");
            C2278441Dzz c2278441Dzz = new C2278441Dzz(LiveMsgType.LiveMsgType_CustomConfigChangeReq.getType(), payload, messageServiceLogic.LJIJI(), null, System.currentTimeMillis());
            InterfaceC2278411Dzw interfaceC2278411DzwLJIIZILJ = messageServiceLogic.LJIIZILJ();
            if (interfaceC2278411DzwLJIIZILJ != null) {
                interfaceC2278411DzwLJIIZILJ.sendMessage(FormatExtensionKtKt.toJSONString(c2278441Dzz), c0p9f);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("send custom config change message ");
            sb.append(FormatExtensionKtKt.toJSONString(c2278441Dzz));
            ALogger.i("FormatLiveMessageServiceLogic", StringBuilderCache.release(sb));
            FormatUtil.LJIIZILJ("发送配置变更指令");
        }
    }

    public final void setStatus(int i) {
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && C2277361DyF.LIZLLL(formatRoomContext)) {
            this.bgmStatus = i;
        } else {
            this.bgmStatus = 0;
        }
        if (i != 1) {
            if (i == 2) {
                getMyView().setBackground(ContextCompat.getDrawable((Context) getInjectionAware().get(Context.class, null), R.drawable.__res_0x7f082041));
                return;
            }
            return;
        }
        getMyView().setBackground(ContextCompat.getDrawable((Context) getInjectionAware().get(Context.class, null), R.drawable.__res_0x7f082040));
    }

    public final void setVisibility(boolean z) {
        boolean z2;
        C2277931DzA formatRoomContext;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C2277931DzA formatRoomContext2 = getFormatRoomContext();
        int i = 0;
        if (formatRoomContext2 != null && C2277361DyF.LIZLLL(formatRoomContext2)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 || this.bgmStatus == 0 || ((formatRoomContext = getFormatRoomContext()) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) formatRoomContext.L.LIZ(formatRoomContext, C2277931DzA.L1[36])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue())) {
            getMyView().setVisibility(8);
            return;
        }
        View myView = getMyView();
        if (!z) {
            i = 8;
        }
        myView.setVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        int iIntValue;
        C2277931DzA c2277931DzA;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        C2277931DzA c2277931DzA2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtOl1;
        Observable<Integer> observableOnValueChanged3;
        Disposable disposableSubscribe3;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtOl12;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.cd = new CompositeDisposable();
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1162204ZtOl12 = formatRoomContext.Ol1()) != null) {
            iIntValue = interfaceC1162204ZtOl12.getValue().intValue();
        } else {
            iIntValue = 0;
        }
        setStatus(iIntValue);
        C2277931DzA formatRoomContext2 = getFormatRoomContext();
        if (formatRoomContext2 != null && (interfaceC1162204ZtOl1 = formatRoomContext2.Ol1()) != null && (observableOnValueChanged3 = interfaceC1162204ZtOl1.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 53), 24))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.cd);
        }
        FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
        if (liveServiceLogic != null && (c2277931DzA2 = liveServiceLogic.c) != null && (interfaceC1162204ZtDl1 = c2277931DzA2.dl1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtDl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 54), 24))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.cd);
        }
        FormatLiveServiceLogic liveServiceLogic2 = getLiveServiceLogic();
        if (liveServiceLogic2 != null && (c2277931DzA = liveServiceLogic2.c) != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) c2277931DzA.L.LIZ(c2277931DzA, C2277931DzA.L1[36])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 55), 24))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myView, new ACListenerS40S0100000_2(this, 65));
    }
}
