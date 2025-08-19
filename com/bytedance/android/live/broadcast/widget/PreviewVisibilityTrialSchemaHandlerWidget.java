package com.bytedance.android.live.broadcast.widget;

import X.C0BVD;
import X.RunnableC1440860nUP;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewVisibilityTrialSchemaHandlerWidget extends AbsPreviewWidget {
    public final String p = "PreviewVisibilityTrialSchemaHandlerWidget";
    public final TransmitHandler q;
    public boolean r;
    public Activity s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5701t;
    public final Lazy u;
    public LiveLoadingDialog v;
    public final Function0<Unit> w;
    public final Function0<Unit> x;

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        if (this.f5701t) {
            QmiHandler.removeCallbacks2(this.q, new RunnableC1440860nUP(this.x));
            QmiHandler.removeCallbacks2(this.q, new RunnableC1440860nUP(this.w));
        }
    }

    public PreviewVisibilityTrialSchemaHandlerWidget() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PreviewVisibilityTrialSchemaHandlerWidget_<init>_mHandler");
        this.q = transmitHandler;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 320));
        this.w = new ALambdaS861S0100000_30(this, 319);
        this.x = new ALambdaS861S0100000_30(this, 321);
    }

    public final void zh() {
        LiveLoadingDialog liveLoadingDialog = this.v;
        if (liveLoadingDialog != null) {
            liveLoadingDialog.dismiss();
        }
        Activity activity = this.s;
        if (activity != null && !activity.isFinishing()) {
            C0BVD.LIZ().getClass();
            LiveDialog.Builder builder = new LiveDialog.Builder(activity, 4);
            builder.LJFF(R.string.__res_0x7f11abb6);
            builder.LJ(8.0f);
            builder.LIZIZ(0, R.string.__res_0x7f11abb7, new DialogInterface.OnClickListener() { // from class: X.0nUS
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder.LJII();
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Activity activity;
        super.onCreate();
        Context context = this.context;
        if (context instanceof Activity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            activity = (Activity) context;
        } else {
            activity = null;
        }
        this.s = activity;
        Boolean value = new SettingKey<Boolean>() { // from class: X.0817
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        boolean zBooleanValue = value.booleanValue();
        this.f5701t = zBooleanValue;
        if (!zBooleanValue) {
            ToastUtil.centerToast(R.string.__res_0x7f11ab5f);
            return;
        }
        if (activity != null && !activity.isFinishing()) {
            LiveLoadingDialog liveLoadingDialog = new LiveLoadingDialog(activity);
            liveLoadingDialog.setCancelable(false);
            liveLoadingDialog.setCanceledOnTouchOutside(false);
            liveLoadingDialog.setLoadingText("加载中");
            this.v = liveLoadingDialog;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveLoadingDialog);
            Jg().bl1(new ALambdaS914S0100000_30(this, 476));
            this.q.postDelayed(new Runnable() { // from class: X.0nUR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                }
            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
    }
}
