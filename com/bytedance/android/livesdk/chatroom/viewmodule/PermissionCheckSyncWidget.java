package com.bytedance.android.livesdk.chatroom.viewmodule;

import X.C04YG;
import X.C06W9;
import X.C1461740o25;
import X.C1579260r5d;
import X.C1633706Lc;
import Y.AConsumerS91S0100000_3;
import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;

/* loaded from: classes34.dex */
public final class PermissionCheckSyncWidget extends RoomRecyclableWidget {
    public final CompositeDisposable a = new CompositeDisposable();
    public final CompositeDisposable b = new CompositeDisposable();
    public final WeakHandler c;
    public int d;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1633706Lc.LIZLLL(this);
        QmiHandler.removeCallbacksAndMessages2(this.c, null);
        this.a.clear();
        this.b.clear();
    }

    public PermissionCheckSyncWidget() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new WeakHandler.IHandler() { // from class: X.06WA
            @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
            public final void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "PermissionCheckSyncWidget_<init>_handler");
        this.c = weakHandler;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C1633706Lc.LIZJ(this);
        RoomContext dataContext = getDataContext();
        if (dataContext == null && (dataContext = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null) {
            return;
        }
        C06W9 c06w9 = (C06W9) C1579260r5d.LIZ(C1461740o25.LJFF(dataContext.getRoom().getValue().getRoomId(), dataContext), AFLambdaS299S0000000_3.get$arr$(198));
        this.a.add(((WRDSSettingItem) c06w9.c.LIZ(c06w9, C06W9.d[0])).LIZIZ().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 547), 354)));
    }
}
