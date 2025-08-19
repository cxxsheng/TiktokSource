package com.bytedance.android.livesdk.interactivity;

import X.C0ZPQ;
import X.C1580620r7p;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import Y.AConsumerS119S0100000_32;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.IInteractionInfoMessage;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.LikeIconInfo;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class InteractivityResourceServiceWidget extends MiddlewareRoomRecyclableWidget implements OnMessageListener {
    public InteractivityPlatformContext a;
    public IMessageManager b;
    public Disposable c;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        IMessageManager iMessageManager = this.b;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage msg) {
        IInteractionInfoMessage iInteractionInfoMessage;
        List<Integer> updateInfoType;
        LikeIconInfo likeIconInfo;
        InteractivityPlatformContext interactivityPlatformContext;
        InterfaceC1162204Zt<LikeIconInfo> likeIconInfo2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if ((msg instanceof IInteractionInfoMessage) && (updateInfoType = (iInteractionInfoMessage = (IInteractionInfoMessage) msg).getUpdateInfoType()) != null) {
            Iterator<Integer> it = updateInfoType.iterator();
            while (it.hasNext()) {
                if (it.next().intValue() == 1 && (likeIconInfo = iInteractionInfoMessage.getLikeIconInfo()) != null && (interactivityPlatformContext = this.a) != null && (likeIconInfo2 = interactivityPlatformContext.getLikeIconInfo()) != null) {
                    likeIconInfo2.setValue(likeIconInfo);
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InteractivityPlatformContext interactivityPlatformContext;
        InterfaceC1702406ep<C1580620r7p> interfaceC1702406epPk;
        Disposable disposableSubscribe;
        WRDSSettingItem wRDSSettingItem;
        Observable<T> observable;
        this.a = C0ZPQ.LIZ(this.dataCenter);
        Object value = PublicScreenABHelper.LJIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        IMessageManager iMessageManager = null;
        if (((Boolean) value).booleanValue() && (interactivityPlatformContext = this.a) != null && (interfaceC1702406epPk = interactivityPlatformContext.Pk()) != null) {
            C1580620r7p value2 = interfaceC1702406epPk.getValue();
            if (value2 != null && (wRDSSettingItem = (WRDSSettingItem) value2.c.LIZ(value2, C1580620r7p.d[0])) != null && (observable = wRDSSettingItem.LJ) != 0) {
                disposableSubscribe = observable.subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(232), 255));
            } else {
                disposableSubscribe = null;
            }
            this.c = disposableSubscribe;
        }
        IMessageManager iMessageManager2 = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener("WebcastInteractionInfoMessage", this);
            iMessageManager = iMessageManager2;
        }
        this.b = iMessageManager;
    }
}
