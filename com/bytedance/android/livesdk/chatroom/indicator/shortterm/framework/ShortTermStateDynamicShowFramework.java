package com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework;

import X.C03U7;
import X.C1594080rTX;
import X.C1628020sMH;
import X.InterfaceC1628030sMI;
import X.InterfaceC1702406ep;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.MiddlewareChatChannelUtilsKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.sti.framework.IShortTermStateDynamicShowFramework;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS208S1100000_32;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ShortTermStateDynamicShowFramework implements IShortTermStateDynamicShowFramework {
    public final MiddlewareRoomContext LIZ;
    public final DataCenter LIZIZ;
    public final PropertyOwner<C1594080rTX> LIZJ;
    public final CompositeDisposable LIZLLL;
    public InterfaceC1628030sMI LJ;
    public final TransmitHandler LJFF;

    @Override // com.bytedance.android.livesdkapi.sti.framework.IShortTermStateDynamicShowFramework
    public final void onDestory() {
        IShortTermStateDynamicShowFramework.DefaultImpls.onDestory(this);
        this.LIZLLL.dispose();
        this.LIZLLL.clear();
    }

    public final void LIZ(Object obj, String str) {
        if (obj == null) {
            return;
        }
        boolean zBooleanValue = false;
        if (obj instanceof Integer) {
            zBooleanValue = !Intrinsics.areEqual(obj, (Object) 0);
        } else if (obj instanceof Boolean) {
            zBooleanValue = ((Boolean) obj).booleanValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key = ");
        sb.append(str);
        sb.append(" value = ");
        sb.append(zBooleanValue);
        ALogger.d("ShortTermStateDynamic", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS208S1100000_32(this, str, 0));
            if (Intrinsics.areEqual(str, "short_touch_tempstate_redpack_interest") || Intrinsics.areEqual(str, "short_touch_tempstate_redpack_behavior")) {
                InterfaceC1628030sMI interfaceC1628030sMI = this.LJ;
                if (interfaceC1628030sMI != null) {
                    interfaceC1628030sMI.LIZ();
                }
                DataCenter dataCenter = this.LIZIZ;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("data_redpack_interest_count", 0L);
                }
            }
        }
    }

    public ShortTermStateDynamicShowFramework(Context context, MiddlewareRoomContext roomContext, DataCenter dataCenter) {
        PropertyOwner<C1594080rTX> propertyOwnerZK0;
        PropertyOwner<C1594080rTX> propertyOwnerZK02;
        PropertyOwner<C1594080rTX> propertyOwnerZK03;
        PropertyOwner<C1594080rTX> propertyOwnerZK04;
        PropertyOwner<C1594080rTX> propertyOwnerZK05;
        PropertyOwner<C1594080rTX> propertyOwnerZK06;
        Disposable disposableLIZ;
        Disposable disposableLIZ2;
        Disposable disposableLIZ3;
        Disposable disposableLIZ4;
        Disposable disposableLIZ5;
        Disposable disposableLIZ6;
        Disposable disposableLIZ7;
        IDynamicStrategyContext value;
        IDynamicStrategyContext value2;
        IDynamicStrategyContext value3;
        IDynamicStrategyContext value4;
        IDynamicStrategyContext value5;
        IDynamicStrategyContext value6;
        IDynamicStrategyContext value7;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = roomContext;
        this.LIZIZ = dataCenter;
        PropertyOwner<C1594080rTX> propertyOwnerZK07 = null;
        InterfaceC1702406ep<IDynamicStrategyContext> interfaceC1702406epCl1 = roomContext.Cl1();
        if (interfaceC1702406epCl1 != null && (value7 = interfaceC1702406epCl1.getValue()) != null) {
            propertyOwnerZK0 = value7.ZK0("short_touch_tempstate_lottery_activity");
        } else {
            propertyOwnerZK0 = null;
        }
        InterfaceC1702406ep<IDynamicStrategyContext> interfaceC1702406epCl12 = roomContext.Cl1();
        if (interfaceC1702406epCl12 != null && (value6 = interfaceC1702406epCl12.getValue()) != null) {
            propertyOwnerZK02 = value6.ZK0("short_touch_tempstate_lottery_interest");
        } else {
            propertyOwnerZK02 = null;
        }
        InterfaceC1702406ep<IDynamicStrategyContext> interfaceC1702406epCl13 = roomContext.Cl1();
        if (interfaceC1702406epCl13 != null && (value5 = interfaceC1702406epCl13.getValue()) != null) {
            propertyOwnerZK03 = value5.ZK0("short_touch_tempstate_redpack_interest");
        } else {
            propertyOwnerZK03 = null;
        }
        InterfaceC1702406ep<IDynamicStrategyContext> interfaceC1702406epCl14 = roomContext.Cl1();
        if (interfaceC1702406epCl14 != null && (value4 = interfaceC1702406epCl14.getValue()) != null) {
            propertyOwnerZK04 = value4.ZK0("short_touch_tempstate_redpack_behavior");
        } else {
            propertyOwnerZK04 = null;
        }
        this.LIZJ = propertyOwnerZK04;
        InterfaceC1702406ep<IDynamicStrategyContext> interfaceC1702406epCl15 = roomContext.Cl1();
        if (interfaceC1702406epCl15 != null && (value3 = interfaceC1702406epCl15.getValue()) != null) {
            propertyOwnerZK05 = value3.ZK0("short_touch_tempstate_redpack_entry_type");
        } else {
            propertyOwnerZK05 = null;
        }
        InterfaceC1702406ep<IDynamicStrategyContext> interfaceC1702406epCl16 = roomContext.Cl1();
        if (interfaceC1702406epCl16 != null && (value2 = interfaceC1702406epCl16.getValue()) != null) {
            propertyOwnerZK06 = value2.ZK0("short_touch_tempstate_redpack_match_amunt");
        } else {
            propertyOwnerZK06 = null;
        }
        InterfaceC1702406ep<IDynamicStrategyContext> interfaceC1702406epCl17 = roomContext.Cl1();
        if (interfaceC1702406epCl17 != null && (value = interfaceC1702406epCl17.getValue()) != null) {
            propertyOwnerZK07 = value.ZK0("short_touch_tempstate_redpack_user_wish_tobuy");
        }
        Boolean value8 = new SSettingKey<Boolean>() { // from class: X.0OkZ
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LIZLLL = compositeDisposable;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ShortTermStateDynamicShowFramework_<init>_mHandler");
        this.LJFF = transmitHandler;
        if (propertyOwnerZK0 != null && (disposableLIZ7 = MiddlewareChatChannelUtilsKt.LIZ(propertyOwnerZK0, new ALambdaS916S0100000_32(this, 164))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ7, compositeDisposable);
        }
        if (propertyOwnerZK02 != null && (disposableLIZ6 = MiddlewareChatChannelUtilsKt.LIZ(propertyOwnerZK02, new ALambdaS916S0100000_32(this, 165))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ6, compositeDisposable);
        }
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C1628020sMH.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 171), 116));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
        if (propertyOwnerZK03 != null && (disposableLIZ5 = MiddlewareChatChannelUtilsKt.LIZ(propertyOwnerZK03, new ALambdaS916S0100000_32(this, 166))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ5, compositeDisposable);
        }
        if (propertyOwnerZK04 != null && (disposableLIZ4 = MiddlewareChatChannelUtilsKt.LIZ(propertyOwnerZK04, new ALambdaS916S0100000_32(this, 167))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ4, compositeDisposable);
        }
        if (value8.booleanValue()) {
            if (propertyOwnerZK05 != null && (disposableLIZ3 = MiddlewareChatChannelUtilsKt.LIZ(propertyOwnerZK05, new ALambdaS916S0100000_32(this, 168))) != null) {
                RxUtilKt.LIZIZ(disposableLIZ3, compositeDisposable);
            }
            if (propertyOwnerZK06 != null && (disposableLIZ2 = MiddlewareChatChannelUtilsKt.LIZ(propertyOwnerZK06, new ALambdaS916S0100000_32(this, 169))) != null) {
                RxUtilKt.LIZIZ(disposableLIZ2, compositeDisposable);
            }
            if (propertyOwnerZK07 != null && (disposableLIZ = MiddlewareChatChannelUtilsKt.LIZ(propertyOwnerZK07, new ALambdaS916S0100000_32(this, 170))) != null) {
                RxUtilKt.LIZIZ(disposableLIZ, compositeDisposable);
            }
        }
        Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(C03U7.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS886S0100000_2(this, 70), 116));
        if (disposableSubscribe2 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, compositeDisposable);
        }
    }
}
