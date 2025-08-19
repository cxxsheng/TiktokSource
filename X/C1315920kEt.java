package X;

import X.C1315920kEt;
import Y.AConsumerS115S0100000_28;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeGuideDialogUtils$observeHomeActivityDestroyed$1;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ContentStruct;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.PopupWindowStruct;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.WindowVisualStyleType;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS156S1200000_28;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kEt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315920kEt {
    public static final C1315920kEt LIZ = new C1315920kEt();
    public static boolean LIZIZ;
    public static Dialog LIZJ;
    public static int LIZLLL;
    public static int LJ;

    static {
        AppMonitor.INSTANCE.getActivityDestoryedOb().subscribe(new AConsumerS115S0100000_28((TeenModeGuideDialogUtils$observeHomeActivityDestroyed$1) new Function1<Activity, Unit>() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeGuideDialogUtils$observeHomeActivityDestroyed$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Activity activity) {
                if (activity instanceof AppMonitor.IHomeActivity) {
                    C1315920kEt.LIZIZ = false;
                }
                return Unit.INSTANCE;
            }
        }, 31));
    }

    public static void LIZ() {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        TeenDialogController.LIZ.getClass();
        eventMapBuilder.appendParam("user_type", TeenDialogController.LIZJ);
        eventMapBuilder.appendParam("UI_ID", TeenDialogController.LJIIIIZZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_mode_alert_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeGuideDialogUtils", "com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeGuideDialogUtils", "reportTeenModeAlertClick", "()V", "0");
    }

    public static void LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        LIZLLL = (int) (jCurrentTimeMillis % 100);
        LJ = (int) (jCurrentTimeMillis / 86400000);
        Platform.LIZ.getClass();
        ((Handler) Platform.LIZIZ.getValue()).postDelayed(new Runnable() { // from class: X.0kEv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TeenModeSpHelper.LIZ().storeInt("teen_mode_guide_show_time", (C1315920kEt.LJ * 100) + C1315920kEt.LIZLLL);
            }
        }, 5000L);
    }

    public static int LIZLLL(Calendar calendar) {
        return (calendar.get(11) * 10000) + (calendar.get(12) * 100) + calendar.get(13);
    }

    public static void LIZJ(Context context, String str, DialogInterface.OnDismissListener onDismissListener) {
        Integer numValueOf;
        ContentStruct content;
        List<ContentStruct> contentList;
        WindowVisualStyleType style;
        String enterText;
        String exitText;
        String uiid;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(context, "context");
        ALog.i("TeenModeGuideDialogUtils", "showTeenModeGuideDialog");
        C1IMO c1imo = C818910Vxe.LIZ;
        c1imo.LJIILL().LIZLLL(Integer.valueOf(c1imo.LJIILL().getCache().intValue() + 1), false);
        if (c1imo.LJJIFFI == null) {
            c1imo.LJJIFFI = new SharePrefCacheItem<>("teens_mode_dialog_last_shown_time", 0L);
        }
        c1imo.LJJIFFI.LIZLLL(Long.valueOf(System.currentTimeMillis()), false);
        LIZIZ = true;
        TeenDialogController.LIZ.getClass();
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        PopupWindowStruct popupWindowStructLIZLLL = ComplianceManager.LIZLLL();
        TeenDialogController.LIZIZ = popupWindowStructLIZLLL;
        if (popupWindowStructLIZLLL != null) {
            numValueOf = Integer.valueOf(popupWindowStructLIZLLL.getTarget());
        } else {
            numValueOf = null;
        }
        TeenDialogController.LIZJ = numValueOf;
        PopupWindowStruct popupWindowStruct = TeenDialogController.LIZIZ;
        if (popupWindowStruct != null) {
            popupWindowStruct.getImageInfo();
        }
        PopupWindowStruct popupWindowStruct2 = TeenDialogController.LIZIZ;
        if (popupWindowStruct2 != null) {
            popupWindowStruct2.getWindowType();
        }
        PopupWindowStruct popupWindowStruct3 = TeenDialogController.LIZIZ;
        if (popupWindowStruct3 != null) {
            content = popupWindowStruct3.getContent();
        } else {
            content = null;
        }
        TeenDialogController.LIZLLL = content;
        PopupWindowStruct popupWindowStruct4 = TeenDialogController.LIZIZ;
        if (popupWindowStruct4 != null) {
            contentList = popupWindowStruct4.getContentList();
        } else {
            contentList = null;
        }
        TeenDialogController.LJ = contentList;
        PopupWindowStruct popupWindowStruct5 = TeenDialogController.LIZIZ;
        if (popupWindowStruct5 != null) {
            popupWindowStruct5.getTitleImageUrl();
        }
        PopupWindowStruct popupWindowStruct6 = TeenDialogController.LIZIZ;
        if (popupWindowStruct6 != null) {
            popupWindowStruct6.getContentPosition();
        }
        PopupWindowStruct popupWindowStruct7 = TeenDialogController.LIZIZ;
        if (popupWindowStruct7 != null) {
            style = popupWindowStruct7.getStyle();
        } else {
            style = null;
        }
        TeenDialogController.LJFF = style;
        PopupWindowStruct popupWindowStruct8 = TeenDialogController.LIZIZ;
        if (popupWindowStruct8 != null) {
            enterText = popupWindowStruct8.getEnterText();
        } else {
            enterText = null;
        }
        TeenDialogController.LJI = enterText;
        PopupWindowStruct popupWindowStruct9 = TeenDialogController.LIZIZ;
        if (popupWindowStruct9 != null) {
            exitText = popupWindowStruct9.getExitText();
        } else {
            exitText = null;
        }
        TeenDialogController.LJII = exitText;
        PopupWindowStruct popupWindowStruct10 = TeenDialogController.LIZIZ;
        if (popupWindowStruct10 != null) {
            popupWindowStruct10.getListColor();
        }
        PopupWindowStruct popupWindowStruct11 = TeenDialogController.LIZIZ;
        if (popupWindowStruct11 != null) {
            uiid = popupWindowStruct11.getUiid();
        } else {
            uiid = null;
        }
        TeenDialogController.LJIIIIZZ = uiid;
        PopupWindowStruct popupWindowStruct12 = TeenDialogController.LIZIZ;
        if (popupWindowStruct12 != null) {
            popupWindowStruct12.getOptWindowConfigs();
        }
        final ALambdaS156S1200000_28 aLambdaS156S1200000_28 = new ALambdaS156S1200000_28(context, str, onDismissListener, 5);
        if (NunkiOptAB.LIZ()) {
            Function0<Object> function0 = new Function0<Object>() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController$mayDelayShowDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    if (ABManager.getInstance().getBooleanValue(true, "teen_dialog_controller_delay_enable", 31744, false)) {
                        Task<Void> taskDelay = Task.delay(ABManager.getInstance().getLongValue(true, "teen_dialog_controller_delay_time", 31744, 0L));
                        final Function0<Unit> function02 = aLambdaS156S1200000_28;
                        return taskDelay.continueWith(new Continuation() { // from class: X.02dm
                            @Override // bolts.Continuation
                            public final Object then(Task task) {
                                function02.invoke();
                                return Unit.INSTANCE;
                            }
                        }, Task.UI_THREAD_EXECUTOR);
                    }
                    aLambdaS156S1200000_28.invoke();
                    return Unit.INSTANCE;
                }
            };
            Nunki nunki = C818850VxY.LIZ;
            if (nunki.LJIIIIZZ && nunki.LJII) {
                if (!C800620VMb.LIZ()) {
                    function0.invoke();
                } else {
                    C1277010jE8.LIZLLL(function0, new ALambdaS209S1100000_33("enable_teen_dialog_degrade", function0, 5));
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nunki is not working!!!hasInit:");
                sb.append(nunki.LJII);
                NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                function0.invoke();
            }
        } else {
            Function0<Unit> function02 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController$mayDelayShowDialog$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    if (ABManager.getInstance().getBooleanValue(true, "teen_dialog_controller_delay_enable", 31744, false)) {
                        Task<Void> taskDelay = Task.delay(ABManager.getInstance().getLongValue(true, "teen_dialog_controller_delay_time", 31744, 0L));
                        final Function0<Unit> function03 = aLambdaS156S1200000_28;
                        taskDelay.continueWith(new Continuation() { // from class: X.02dr
                            @Override // bolts.Continuation
                            public final Object then(Task task) {
                                function03.invoke();
                                return Unit.INSTANCE;
                            }
                        }, Task.UI_THREAD_EXECUTOR);
                    } else {
                        aLambdaS156S1200000_28.invoke();
                    }
                    return Unit.INSTANCE;
                }
            };
            long jLIZ = C2065907wM.LIZ("enable_teen_dialog_degrade");
            if (jLIZ > 0) {
                BizDegradeStrategy.LIZIZ(jLIZ, "enable_teen_dialog_degrade", function02);
            } else {
                BizDegradeStrategy.LIZJ("enable_teen_dialog_degrade", function02);
            }
        }
        LIZ.getClass();
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("user_type", TeenDialogController.LIZJ);
        eventMapBuilder.appendParam("UI_ID", TeenDialogController.LJIIIIZZ);
        String str4 = "on";
        if (TimeLockRuler.isTeenModeON()) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        eventMapBuilder.appendParam("teen_mode_status", str2);
        C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
        if (C819790Vz4.LIZIZ() == IParentalPlatformService.Role.CHILD || C819790Vz4.LIZIZ() == IParentalPlatformService.Role.PARENT) {
            str3 = "on";
        } else {
            str3 = "off";
        }
        eventMapBuilder.appendParam("kid_platform_status", str3);
        if (!TimeLockRuler.isTimeLockOn()) {
            str4 = "off";
        }
        eventMapBuilder.appendParam("time_lock_status", str4);
        eventMapBuilder.appendParam((Map<? extends String, ? extends String>) null);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_mode_alert", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeGuideDialogUtils", "com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeGuideDialogUtils", "reportTeenModeAlert", "(Ljava/util/Map;)V", "0");
        ComplianceManager.LIZLLL.LIZ(ComplianceManager.LJII());
    }
}
