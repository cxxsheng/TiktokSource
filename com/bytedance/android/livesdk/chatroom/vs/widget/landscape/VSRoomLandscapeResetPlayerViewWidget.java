package com.bytedance.android.livesdk.chatroom.vs.widget.landscape;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager;
import com.bytedance.android.livesdk.chatroom.vs.gesture.VSGestureViewManagerHelper;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

@PlayerViewControl(key = PlayerViewControl.KEY.LandscapeResetPlayerView, type = PlayerViewControl.Type.BOTTOM)
/* loaded from: classes34.dex */
public final class VSRoomLandscapeResetPlayerViewWidget extends LiveWidget implements Observer<KVData> {
    public Disposable a;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d43b4;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        VSGestureViewManagerHelper.LIZJ(null);
        this.dataCenter.removeObserver(this);
        Disposable disposable2 = this.a;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.a) != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c5  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r5 = this;
            super.onCreate()
            android.view.View r1 = r5.contentView
            r0 = 8
            r1.setVisibility(r0)
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r5.dataCenter
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r0 = com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt.LIZ(r1)
            boolean r0 = r0.isReplay()
            r2 = 0
            if (r0 == 0) goto Lad
            android.view.View r0 = r5.contentView
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            r0 = 1105199104(0x41e00000, float:28.0)
            int r0 = X.C1621630sBy.LIZJ(r0)
            r1.height = r0
            X.06Yx r1 = X.C1704906fE.LJ()
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
            X.06YM r0 = r1.provideVSPlayerViewControlService(r0)
            if (r0 == 0) goto Lc5
            X.06YB r4 = r0.provideContext()
        L3a:
            android.view.ViewGroup r0 = r5.containerView
            if (r0 == 0) goto Lab
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
        L42:
            boolean r0 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r0 == 0) goto L4d
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r1 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r1
            if (r1 == 0) goto L4d
            r0 = 0
            r1.horizontalBias = r0
        L4d:
            if (r4 == 0) goto L6d
            X.04Zt r0 = r4.bl1()
            if (r0 == 0) goto L6d
            io.reactivex.Observable r3 = r0.onValueChanged()
            if (r3 == 0) goto L6d
            kotlin.jvm.internal.ALambdaS887S0100000_3 r2 = new kotlin.jvm.internal.ALambdaS887S0100000_3
            r0 = 662(0x296, float:9.28E-43)
            r2.<init>(r5, r0)
            Y.AConsumerS91S0100000_3 r1 = new Y.AConsumerS91S0100000_3
            r0 = 442(0x1ba, float:6.2E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r2 = r3.subscribe(r1)
        L6d:
            r5.a = r2
            X.06gt r1 = X.AnonymousClass0701.LIZIZ()
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
            X.04Zt r0 = r1.castScreenMode(r0)
            if (r0 == 0) goto L92
            io.reactivex.Observable r3 = r0.onValueChanged()
            if (r3 == 0) goto L92
            kotlin.jvm.internal.ALambdaS476S0200000_3 r2 = new kotlin.jvm.internal.ALambdaS476S0200000_3
            r0 = 89
            r2.<init>(r5, r4, r0)
            Y.AConsumerS91S0100000_3 r1 = new Y.AConsumerS91S0100000_3
            r0 = 442(0x1ba, float:6.2E-43)
            r1.<init>(r2, r0)
            r3.subscribe(r1)
        L92:
            android.view.View r1 = r5.contentView
            X.06Xw r0 = new android.view.View.OnClickListener() { // from class: X.06Xw
                static {
                    /*
                        X.06Xw r0 = new X.06Xw
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.06Xw) X.06Xw.a X.06Xw
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1666906Xw.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1666906Xw.<init>():void");
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View r2) {
                    /*
                        r1 = this;
                        com.ss.android.ugc.route_monitor.impl.ViewEventTracker.onViewClick(r2)
                        android.app.Application r0 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
                        boolean r0 = com.ss.android.ugc.aweme.preinstall.PreinstallUtils.LIZIZ(r0)
                        if (r0 == 0) goto L11
                        LIZ(r1, r2)
                        return
                    L11:
                        java.lang.Class<X.06Xw> r0 = X.ViewOnClickListenerC1666906Xw.class
                        java.lang.String r0 = r0.getName()
                        com.ss.android.ugc.aweme.juggle.log.OperateMonitor.onClick(r2, r0)
                        LIZ(r1, r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1666906Xw.onClick(android.view.View):void");
                }

                public static void LIZ(X.ViewOnClickListenerC1666906Xw r5, android.view.View r6) {
                    /*
                        r5.getClass()
                        com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager r1 = com.bytedance.android.livesdk.chatroom.vs.gesture.VSGestureViewManagerHelper.LIZ
                        r4 = 0
                        if (r1 == 0) goto L20
                        r0 = 1
                        boolean r0 = com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager.DefaultImpls.resetPlayerView$default(r1, r4, r0, r4)
                        java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                    L11:
                        java.lang.Boolean r0 = java.lang.Boolean.TRUE
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L22
                        r0 = 2131866404(0x7f11b324, float:1.9366821E38)
                        com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
                        goto L22
                    L20:
                        r1 = r4
                        goto L11
                    L22:
                        X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L6e
                        boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L6e
                        if (r0 == 0) goto L7a
                        X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L6e
                        boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L6e
                        if (r0 == 0) goto L7a
                        java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L6e
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6e
                        r2.<init>()     // Catch: java.lang.Exception -> L6e
                        long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L6e
                        r2.append(r0)     // Catch: java.lang.Exception -> L6e
                        java.lang.String r0 = ",2,"
                        r2.append(r0)     // Catch: java.lang.Exception -> L6e
                        java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> L6e
                        r2.append(r0)     // Catch: java.lang.Exception -> L6e
                        r1 = 44
                        r2.append(r1)     // Catch: java.lang.Exception -> L6e
                        if (r6 == 0) goto L5b
                        java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> L6e
                        java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> L6e
                    L5b:
                        r2.append(r4)     // Catch: java.lang.Exception -> L6e
                        r2.append(r1)     // Catch: java.lang.Exception -> L6e
                        r2.append(r3)     // Catch: java.lang.Exception -> L6e
                        java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L6e
                        X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L6e
                        r0.LIZ(r1)     // Catch: java.lang.Exception -> L6e
                        return
                    L6e:
                        r4 = move-exception
                        java.lang.String r3 = "c.b.a.li.ch.vs.w.lan.VSRoomLandscapeResetPlayerViewWidget$onCreate$3"
                        java.lang.String r2 = "com_bytedance_android_livesdk_chatroom_vs_widget_landscape_VSRoomLandscapeResetPlayerViewWidget$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    L7a:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1666906Xw.LIZ(X.06Xw, android.view.View):void");
                }
            }
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r0)
            kotlin.jvm.internal.ALambdaS834S0100000_3 r1 = new kotlin.jvm.internal.ALambdaS834S0100000_3
            r0 = 311(0x137, float:4.36E-43)
            r1.<init>(r5, r0)
            com.bytedance.android.livesdk.chatroom.vs.gesture.VSGestureViewManagerHelper.LIZJ(r1)
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r5.dataCenter
            java.lang.String r0 = "data_has_change_screen_orientation"
            r1.observe(r0, r5)
            return
        Lab:
            r1 = r2
            goto L42
        Lad:
            java.lang.Class<com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService> r0 = com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService r1 = (com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService) r1
            if (r1 == 0) goto Lc5
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
            X.06XK r0 = r1.provideVSPlayerViewControlService(r0)
            if (r0 == 0) goto Lc5
            X.06YB r4 = r0.provideContext()
            goto L3a
        Lc5:
            r4 = r2
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.vs.widget.landscape.VSRoomLandscapeResetPlayerViewWidget.onCreate():void");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && Intrinsics.areEqual(kVData.getKey(), "data_has_change_screen_orientation")) {
            MatchRoomLandScapeAnimUtil.LIZ.cancelAnimatorAndRestPlayerView();
            IGestureViewManager iGestureViewManager = VSGestureViewManagerHelper.LIZ;
            if (iGestureViewManager != null) {
                iGestureViewManager.resetPlayerView("rotate_to_portrait");
            }
        }
    }
}
