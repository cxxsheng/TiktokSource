package com.android.ttcjpaysdk.base.ktextension;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Looper;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class CJPayKotlinExtensionsKt {
    public static final void finishSafely(Activity activity) {
        if (activity != null && (!activity.isFinishing())) {
            activity.finish();
        }
    }

    public static final boolean isAlive(Context context) {
        if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
            return true;
        }
        return false;
    }

    public static final boolean isVisible(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public static final void dismissSafely(Dialog dialog) {
        if (dialog != null) {
            try {
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
            } catch (Exception e) {
                ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
                if (aLogService != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Dialog.dismissSafely ");
                    sb.append(e.getMessage());
                    aLogService.e("CJPayKotlinExtensions", StringBuilderCache.release(sb));
                }
            }
        }
    }

    public static final void safeFinish(final Activity activity) {
        Runnable runnable = new Runnable() { // from class: com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt.safeFinish.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity activity2 = activity;
                if (activity2 != null && (!activity2.isFinishing())) {
                    activity2.finish();
                }
            }
        };
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            runnable.run();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CJPayKotlinExtensionsKt_safeFinish");
        transmitHandler.post(runnable);
    }

    public static final int dp2px(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static final void executeSafely(ExecutorService executorService, final Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (executorService != null && !executorService.isShutdown()) {
            executorService.execute(new Runnable(runnable) { // from class: com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt$sam$java_lang_Runnable$0
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(runnable, "function");
                    this.a = runnable;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
    }

    public static final int px2dp(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return (int) ((i * 1.0f) / context.getApplicationContext().getResources().getDisplayMetrics().scaledDensity);
    }

    public static final void showSafely(Dialog dialog, Activity activity) {
        if (dialog != null && activity != null) {
            try {
                if (!activity.isFinishing()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
                }
            } catch (Exception e) {
                ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
                if (aLogService != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Dialog.showSafely ");
                    sb.append(e.getMessage());
                    aLogService.e("CJPayKotlinExtensions", StringBuilderCache.release(sb));
                }
            }
        }
    }

    public static final void finishSelfDelay(final Activity activity, View view, long j) {
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt.finishSelfDelay.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CJPayKotlinExtensionsKt.finishSafely(activity);
                }
            }, j);
        }
    }

    public static final void postDelaySafely(final View view, final Function0<Unit> unit, long j) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt.postDelaySafely.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity activity;
                    Context context = view.getContext();
                    if ((context instanceof Activity) && (activity = (Activity) context) != null && (!activity.isFinishing())) {
                        unit.invoke();
                    }
                }
            }, j);
        }
    }

    public static final void finishSafelyDelay(final Activity activity, long j, final Function0<Unit> function0) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CJPayKotlinExtensionsKt_finishSafelyDelay");
        transmitHandler.postDelayed(new Runnable() { // from class: com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt.finishSafelyDelay.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CJPayKotlinExtensionsKt.finishSafely(activity);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        }, j);
    }

    public static final void postDelaySafely(final Context context, final Function0<Unit> unit, long j) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CJPayKotlinExtensionsKt_postDelaySafely");
        transmitHandler.postDelayed(new Runnable() { // from class: com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt.postDelaySafely.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                if ((context2 instanceof Activity) && context2 != null && (!((Activity) context2).isFinishing())) {
                    unit.invoke();
                }
            }
        }, j);
    }
}
