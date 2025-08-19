package com.bytedance.android.livesdk.interactivity.barrage.widget;

import X.C1594250rTo;
import X.C1599320rbz;
import X.C1599340rc1;
import X.InterfaceC1599330rc0;
import X.InterfaceC1602710rhS;
import X.InterfaceC2359281HGx;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CarnivalManagerServiceWidget extends MiddlewareRoomRecyclableWidget implements InterfaceC2359281HGx {
    public InterfaceC1599330rc0 a;
    public Disposable b;
    public Disposable d;
    public boolean f;
    public final Boolean c = C1594250rTo.LIZ.getValue();
    public final C1599320rbz e = new InterfaceC1602710rhS<C1599340rc1>() { // from class: X.0rbz
        @Override // X.InterfaceC1602710rhS
        public final void LIZ(InterfaceC1591640rPb interfaceC1591640rPb) {
            C1599340rc1 newConfig = (C1599340rc1) interfaceC1591640rPb;
            Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            this.LIZ.getClass();
            if (newConfig.LIZ) {
                ALogger.i("DanmakuCarnivalManager", "degrade cancel to init");
                InterfaceC1599330rc0 interfaceC1599330rc0 = this.LIZ.a;
                if (interfaceC1599330rc0 != null) {
                    interfaceC1599330rc0.init();
                    return;
                }
                return;
            }
            ALogger.i("DanmakuCarnivalManager", "degrade to reset");
            InterfaceC1599330rc0 interfaceC1599330rc02 = this.LIZ.a;
            if (interfaceC1599330rc02 == null) {
                return;
            }
            interfaceC1599330rc02.reset();
        }
    };

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1599330rc0 interfaceC1599330rc0 = this.a;
        if (interfaceC1599330rc0 != null) {
            interfaceC1599330rc0.reset();
        }
        this.a = null;
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = null;
        Disposable disposable2 = this.d;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.d = null;
        if (this.f) {
            MiddlewareLiveLogger.inst().removeSendLogFilter(CarnivalManagerServiceWidget.class);
            this.f = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00f1  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r8) {
        /*
            r7 = this;
            X.0sLS r1 = r7.dataContext
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r7.dataCenter
            com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext r2 = X.C1598590rao.LIZ(r0, r1)
            if (r2 != 0) goto L12
            java.lang.String r1 = "DanmakuCarnivalManager"
            java.lang.String r0 = "barrageContext is null, init failed"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            return
        L12:
            X.06ep r0 = r2.uw0()
            java.lang.Object r6 = r0.getValue()
            X.0rc0 r6 = (X.InterfaceC1599330rc0) r6
            if (r6 != 0) goto L31
            com.bytedance.android.livesdk.interactivity.barrage.carnival.DanmakuCarnivalManager r6 = new com.bytedance.android.livesdk.interactivity.barrage.carnival.DanmakuCarnivalManager
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r7.dataCenter
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r6.<init>(r1)
            X.06ep r0 = r2.uw0()
            r0.LIZLLL(r6)
        L31:
            r7.a = r6
            boolean r0 = r7.isScreenPortrait()
            java.lang.String r3 = "getValue(...)"
            r4 = 0
            if (r0 == 0) goto Lf1
            X.0rOD r0 = X.C1590780rOD.LIZ
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            X.0rOE r0 = (X.C1590790rOE) r0
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto Lf1
            X.0sLS r2 = r7.getRoomContext()
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r7.dataCenter
            kotlin.jvm.internal.ALambdaS916S0100000_32 r5 = new kotlin.jvm.internal.ALambdaS916S0100000_32
            r0 = 527(0x20f, float:7.38E-43)
            r5.<init>(r6, r0)
            X.0rCJ r0 = X.C1674706aM.LIZ(r1, r2)
            if (r0 == 0) goto Lca
            X.04Zy r0 = r0.oG()
            if (r0 == 0) goto Lca
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto Lca
            r5.invoke(r0)
        L6f:
            r0 = r4
        L70:
            r7.b = r0
        L72:
            java.lang.Boolean r0 = r7.c
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lad
            boolean r0 = r7.isScreenPortrait()
            if (r0 == 0) goto Lad
            io.reactivex.disposables.Disposable r0 = r7.d
            if (r0 == 0) goto L87
            r0.dispose()
        L87:
            X.0sLS r1 = r7.dataContext
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r7.dataCenter
            X.0rCJ r0 = X.C1674706aM.LIZ(r0, r1)
            if (r0 == 0) goto Lab
            X.06ep r0 = r0.jk1()
            if (r0 == 0) goto Lab
            java.lang.Object r0 = r0.getValue()
            X.0rhQ r0 = (X.InterfaceC1602690rhQ) r0
            if (r0 == 0) goto Lab
            X.0rhT r1 = r0.LJIIIIZZ()
            if (r1 == 0) goto Lab
            X.0rbz r0 = r7.e
            io.reactivex.disposables.Disposable r4 = X.C1602680rhP.LIZ(r1, r0)
        Lab:
            r7.d = r4
        Lad:
            X.0mo0 r0 = X.C1414570mo0.LIZ
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r7.f = r0
            if (r0 == 0) goto Lc9
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r1 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            java.lang.Class<com.bytedance.android.livesdk.interactivity.barrage.widget.CarnivalManagerServiceWidget> r0 = com.bytedance.android.livesdk.interactivity.barrage.widget.CarnivalManagerServiceWidget.class
            r1.addSendLogFilter(r0, r7)
        Lc9:
            return
        Lca:
            X.0rCJ r0 = X.C1674706aM.LIZ(r1, r2)
            if (r0 == 0) goto L6f
            X.04Zy r0 = r0.oG()
            if (r0 == 0) goto L6f
            io.reactivex.Observable r1 = com.bytedance.android.live.core.utils.DataContextExtensionsKt.getOnValuePresent(r0)
            if (r1 == 0) goto L6f
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r2 = r1.observeOn(r0)
            if (r2 == 0) goto L6f
            Y.AConsumerS119S0100000_32 r1 = new Y.AConsumerS119S0100000_32
            r0 = 2
            r1.<init>(r5, r0)
            io.reactivex.disposables.Disposable r0 = r2.subscribe(r1)
            goto L70
        Lf1:
            r6.init()
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.barrage.widget.CarnivalManagerServiceWidget.onLoad(java.lang.Object[]):void");
    }

    @Override // X.InterfaceC2359281HGx
    public final void f9(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC1599330rc0 interfaceC1599330rc0 = this.a;
        if (interfaceC1599330rc0 == null) {
            return;
        }
        if (Intrinsics.areEqual(eventName, "livesdk_performance_monitor_base_new") || Intrinsics.areEqual(eventName, "livesdk_audience_live_message")) {
            if (interfaceC1599330rc0.LJ()) {
                params.put("comment_activity", "comment_carnival");
            } else {
                if (!interfaceC1599330rc0.LIZ()) {
                    return;
                }
                params.put("comment_activity", "general_carnival");
            }
        }
    }
}
