package com.bytedance.android.live.liveinteract.floatwindow.dialog;

import X.C0CIL;
import X.C289910BHu;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class BaseLinkmicFloatWindowRetainDialog extends AppCompatDialog {
    public CompositeDisposable compositeDisposable;
    public final IRoom room;
    public final Runnable runnable;

    public String getHeaderImage() {
        return null;
    }

    public int getMessageText() {
        return 0;
    }

    public int getTitle() {
        return 0;
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final IRoom getRoom() {
        return this.room;
    }

    public final Runnable getRunnable() {
        return this.runnable;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.compositeDisposable.dispose();
    }

    private final void loadHeaderImage() {
        ImageLoader.LJIIJ((HSImageView) findViewById(R.id.kjk), getHeaderImage());
    }

    private final void bindAction() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.vff), new ACListenerS40S0100000_2(this, 366));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cancel_btn), new ACListenerS40S0100000_2(this, 367));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.c_b), new ACListenerS40S0100000_2(this, 368));
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.059C
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C0CIL.LJ();
            }
        });
    }

    private final void loadDisplayContent() {
        if (getTitle() != 0) {
            ((TextView) findViewById(R.id.title)).setText(getTitle());
        }
        if (getMessageText() != 0) {
            ((TextView) findViewById(R.id.nir)).setText(getMessageText());
        }
    }

    public void onCancelClick() {
        updateSettingState(((CompoundButton) findViewById(R.id.qp7)).isChecked(), false);
        boolean z = C0CIL.LIZ;
        C0CIL.LIZ("refuse", ((CompoundButton) findViewById(R.id.qp7)).isChecked());
        C0CIL.LJ();
    }

    public void onConfirmClick() {
        updateSettingState(((CompoundButton) findViewById(R.id.qp7)).isChecked(), true);
        boolean z = C0CIL.LIZ;
        C0CIL.LIZ("open", ((CompoundButton) findViewById(R.id.qp7)).isChecked());
        logOnConfirm();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void logOnConfirm() {
        /*
            r6 = this;
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r0 = 2131390177(0x7f0a6ee1, float:1.8400918E38)
            android.view.View r0 = r6.findViewById(r0)
            android.widget.CompoundButton r0 = (android.widget.CompoundButton) r0
            boolean r0 = r0.isChecked()
            if (r0 == 0) goto L6d
            java.lang.String r1 = "on"
        L16:
            java.lang.String r0 = "auto_open"
            r3.put(r0, r1)
            boolean r0 = X.C0CIL.LIZ
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            boolean r0 = X.C0CIL.LIZ
            if (r0 == 0) goto L6a
            java.lang.String r1 = "1"
        L28:
            java.lang.String r0 = "is_song_order"
            r5.put(r0, r1)
            X.0C7H r0 = X.C0C7H.LJIIJ()
            T r1 = r0.LIZIZ
            java.lang.Integer r1 = (java.lang.Integer) r1
            r4 = 1
            r2 = 2
            if (r1 == 0) goto L67
            int r0 = r1.intValue()
            if (r0 != r2) goto L5e
            java.lang.String r1 = "link"
        L41:
            java.lang.String r0 = "link_status"
            r5.put(r0, r1)
            r5.putAll(r3)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r1 = 0
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r2[r1] = r0
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r2[r4] = r0
            java.lang.String r0 = "livesdk_audience_apply_reserve_open"
            r3.sendLog(r0, r5, r2)
            return
        L5e:
            int r0 = r1.intValue()
            if (r0 != r4) goto L67
            java.lang.String r1 = "apply"
            goto L41
        L67:
            java.lang.String r1 = "other"
            goto L41
        L6a:
            java.lang.String r1 = "0"
            goto L28
        L6d:
            java.lang.String r1 = "off"
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.floatwindow.dialog.BaseLinkmicFloatWindowRetainDialog.logOnConfirm():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onRadioClick() {
        /*
            r6 = this;
            r2 = 2131390177(0x7f0a6ee1, float:1.8400918E38)
            android.view.View r1 = r6.findViewById(r2)
            android.widget.CompoundButton r1 = (android.widget.CompoundButton) r1
            android.view.View r0 = r6.findViewById(r2)
            android.widget.CompoundButton r0 = (android.widget.CompoundButton) r0
            boolean r0 = r0.isChecked()
            r5 = 1
            r0 = r0 ^ 1
            r1.setChecked(r0)
            boolean r0 = X.C0CIL.LIZ
            android.view.View r0 = r6.findViewById(r2)
            android.widget.CompoundButton r0 = (android.widget.CompoundButton) r0
            boolean r0 = r0.isChecked()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            if (r0 == 0) goto L6c
            java.lang.String r1 = "on"
        L2e:
            java.lang.String r0 = "switch_status"
            r4.put(r0, r1)
            X.0C7H r0 = X.C0C7H.LJIIJ()
            T r1 = r0.LIZIZ
            java.lang.Integer r1 = (java.lang.Integer) r1
            r2 = 2
            if (r1 == 0) goto L69
            int r0 = r1.intValue()
            if (r0 != r2) goto L60
            java.lang.String r1 = "link"
        L46:
            java.lang.String r0 = "link_status"
            r4.put(r0, r1)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r1 = 0
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r2[r1] = r0
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r2[r5] = r0
            java.lang.String r0 = "livesdk_audience_apply_reserve_autoopen_click"
            r3.sendLog(r0, r4, r2)
            return
        L60:
            int r0 = r1.intValue()
            if (r0 != r5) goto L69
            java.lang.String r1 = "apply"
            goto L46
        L69:
            java.lang.String r1 = "other"
            goto L46
        L6c:
            java.lang.String r1 = "off"
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.floatwindow.dialog.BaseLinkmicFloatWindowRetainDialog.onRadioClick():void");
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.compositeDisposable = compositeDisposable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009d  */
    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r8) {
        /*
            r7 = this;
            super.onCreate(r8)
            r0 = 2131573244(0x7f0d39fc, float:1.8772222E38)
            r7.setContentView(r0)
            android.view.Window r1 = r7.getWindow()
            if (r1 == 0) goto L13
            r0 = -2
            r1.setLayout(r0, r0)
        L13:
            android.view.Window r1 = r7.getWindow()
            if (r1 == 0) goto L1e
            r0 = 17
            r1.setGravity(r0)
        L1e:
            android.view.Window r1 = r7.getWindow()
            r5 = 0
            if (r1 == 0) goto L2d
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r0.<init>(r5)
            r1.setBackgroundDrawable(r0)
        L2d:
            r7.bindAction()
            r7.loadDisplayContent()
            r7.loadHeaderImage()
            boolean r0 = X.C0CIL.LIZ
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.String r1 = "trigger_scene"
            java.lang.String r0 = "connection"
            r3.put(r1, r0)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r2 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r6 = 2
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r1[r5] = r0
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r4 = 1
            r1[r4] = r0
            java.lang.String r0 = "livesdk_mini_window_popup_show"
            r2.sendLog(r0, r3, r1)
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            boolean r0 = X.C0CIL.LIZ
            if (r0 == 0) goto La0
            java.lang.String r1 = "1"
        L64:
            java.lang.String r0 = "is_song_order"
            r3.put(r0, r1)
            X.0C7H r0 = X.C0C7H.LJIIJ()
            T r1 = r0.LIZIZ
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L9d
            int r0 = r1.intValue()
            if (r0 != r6) goto L94
            java.lang.String r1 = "link"
        L7b:
            java.lang.String r0 = "link_status"
            r3.put(r0, r1)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r2 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r1[r5] = r0
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r1[r4] = r0
            java.lang.String r0 = "livesdk_audience_apply_reserve_popup_show"
            r2.sendLog(r0, r3, r1)
            return
        L94:
            int r0 = r1.intValue()
            if (r0 != r4) goto L9d
            java.lang.String r1 = "apply"
            goto L7b
        L9d:
            java.lang.String r1 = "other"
            goto L7b
        La0:
            java.lang.String r1 = "0"
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.floatwindow.dialog.BaseLinkmicFloatWindowRetainDialog.onCreate(android.os.Bundle):void");
    }

    private final void updateSettingState(boolean z, boolean z2) {
        if (z) {
            PluginProperty<Integer> pluginProperty = LiveInfraPluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_OPEN_STATE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, 1);
        } else if (z2) {
            PluginProperty<Integer> pluginProperty2 = LiveInfraPluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_RETAIN_DIALOG_REFUSE_COUNT;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, 0);
        } else {
            PluginProperty<Integer> pluginProperty3 = LiveInfraPluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_RETAIN_DIALOG_REFUSE_COUNT;
            C289910BHu.LJ(pluginProperty3, Integer.valueOf(pluginProperty3.LIZ().intValue() + 1));
            PluginProperty<Integer> pluginProperty4 = LiveInfraPluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_OPEN_STATE;
            pluginProperty4.getClass();
            C289910BHu.LJ(pluginProperty4, 2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLinkmicFloatWindowRetainDialog(Context context, IRoom room, Runnable runnable) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        this.room = room;
        this.runnable = runnable;
        this.compositeDisposable = new CompositeDisposable();
    }
}
