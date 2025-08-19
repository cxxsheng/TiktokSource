package X;

import android.app.Activity;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.example.ug.explore.api.widget.utils.RomStatusUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f3k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116810f3k {
    public static void LIZJ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        AppWidgetUtils.LIZ.getRomStatus().getClass();
        eventMapBuilderNewBuilder.appendParam("sys_version", RomStatusUtil.LIZIZ());
        eventMapBuilderNewBuilder.appendParam("product_model", Build.MODEL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("quick_add_widget_strategy_mob", eventMapBuilderNewBuilder.builder(), "com.example.ug.explore.api.widget.guide.xiaomi.MiOrVivoSysGuideStrategy", "com.example.ug.explore.api.widget.guide.xiaomi.MiOrVivoSysGuideStrategy$Companion", "sendMob", "()V", "0");
    }

    public static void LIZIZ(final Context context, final C1116390f34 c1116390f34) {
        int i = C1116690f3Y.LIZLLL;
        if (i >= 13) {
            return;
        }
        C1116690f3Y.LIZLLL = i + 1;
        AppWidgetUtils.LIZ.getClass();
        InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey = c1116390f34.LIZ;
        installStatusUtilLIZIZ.getClass();
        if (InstallStatusUtil.LJIIIIZZ(appWidgetKey)) {
            LIZLLL(context, c1116390f34, false);
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MiOrVivoSysGuideStrategy$Companion_pollingCheckAddResult");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0f3r
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1116810f3k.LIZIZ(context, c1116390f34);
            }
        }, 800L);
    }

    public static void LJ(Context context, AppWidgetKey key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intent intent = new Intent();
        intent.setAction("com.ss.android.ugc.aweme.widget.APPWIDGET_INSTALLED");
        int i = Build.VERSION.SDK_INT;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZLLL().getClass();
        Class clsLIZIZ = AppWidgetMappingsUtil.LIZIZ(key);
        if (clsLIZIZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get ");
            sb.append(key.getValue());
            sb.append(" widget provider failed. provider not registered.");
            CrashlyticsWrapper.log(4, "SysGuideStrategy", StringBuilderCache.release(sb));
        }
        if (i >= 26) {
            try {
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
                Intrinsics.checkNotNull(clsLIZIZ);
                appWidgetManager.requestPinAppWidget(new ComponentName(context, (Class<?>) clsLIZIZ), null, broadcast);
            } catch (Throwable th) {
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
    }

    public static void LIZLLL(final Context context, C1116390f34 c1116390f34, boolean z) {
        AppWidgetUtils.LIZ.getClass();
        InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey = c1116390f34.LIZ;
        installStatusUtilLIZIZ.getClass();
        if (InstallStatusUtil.LJIIIIZZ(appWidgetKey)) {
            final String str = c1116390f34.LIZIZ;
            if (str.length() == 0) {
                str = "小组件已添加至桌面";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showResultToast Success, toast is ");
            sb.append(str);
            ALog.i("SysGuideStrategy", StringBuilderCache.release(sb));
            if (!str.equals("empty")) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "MiOrVivoSysGuideStrategy$Companion_showResultToast");
                transmitHandler.post(new Runnable() { // from class: X.0KkO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Activity validTopActivity = ActivityStack.getValidTopActivity();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("showResultToast Success, activity is ");
                        sb2.append(validTopActivity);
                        ALog.i("SysGuideStrategy", StringBuilderCache.release(sb2));
                        DmtToast.makeNeutralToast(validTopActivity, str, 1).show();
                    }
                });
                return;
            }
            return;
        }
        if (z) {
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "MiOrVivoSysGuideStrategy$Companion_showResultToast");
            transmitHandler2.post(new Runnable() { // from class: X.0LOz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ActivityStack.getValidTopActivity();
                    DmtToast.makeNeutralToast(context, "添加失败，去设置开快捷方式权限").show();
                }
            });
        }
    }

    public static void LIZ(final Context context, final C1116390f34 c1116390f34, Function0 function0, final Function0 function02) {
        AppWidgetUtils.LIZ.getRomStatus().getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        C439870H6o.LIZ.getClass();
        int iLIZ = C439870H6o.LIZ(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkMiPermissionAddWidget is ");
        sb.append(iLIZ);
        ALog.e("SysGuideStrategy", StringBuilderCache.release(sb));
        if (iLIZ != -1) {
            if (iLIZ != 0) {
                if (iLIZ != 1) {
                    LJ(context, c1116390f34.LIZ);
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "MiOrVivoSysGuideStrategy$Companion_checkMiPermissionAddWidget");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0f3j
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AppWidgetUtils.LIZ.getClass();
                            InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
                            AppWidgetKey appWidgetKey = c1116390f34.LIZ;
                            installStatusUtilLIZIZ.getClass();
                            if (InstallStatusUtil.LJIIIIZZ(appWidgetKey)) {
                                C1116810f3k.LIZLLL(context, c1116390f34, false);
                            } else {
                                function02.invoke();
                            }
                        }
                    }, 500L);
                    return;
                }
                LJ(context, c1116390f34.LIZ);
                TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler2, "MiOrVivoSysGuideStrategy$Companion_checkMiPermissionAddWidget");
                transmitHandler2.postDelayed(new Runnable() { // from class: X.0f3q
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1116810f3k.LIZLLL(context, c1116390f34, true);
                    }
                }, 500L);
                return;
            }
            function02.invoke();
            return;
        }
        if (function0 != null) {
            function0.invoke();
        }
        LJ(context, c1116390f34.LIZ);
        C1116690f3Y.LIZLLL = 0;
        LIZIZ(context, c1116390f34);
    }
}
