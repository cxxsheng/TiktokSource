package X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Looper;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutAlertDialog;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutInterceptDialog;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.DialogStyle;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.RuleExtraData;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0idq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1254510idq {
    public boolean LIZ(List<C1253680icV> list, C1253680icV c1253680icV) {
        return true;
    }

    public abstract void LIZIZ(C1254490ido c1254490ido, String str, C1254140idF c1254140idF);

    public boolean LJ(Intent[] intentArr) {
        return false;
    }

    public boolean LJFF(Intent intent) {
        return false;
    }

    public List<String> LIZLLL() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public String LIZJ() {
        Activity activityLIZJ = C1253670icU.LIZJ();
        if (activityLIZJ != null) {
            return activityLIZJ.getClass().getName();
        }
        return "";
    }

    public static void LJII(final Context context, final ControlRule controlRule) {
        final String toastText;
        if (C1250900iY1.LIZ().LJIIZILJ()) {
            TransmitHandler transmitHandler = C305600Brf.LIZ;
            Runnable runnable = new Runnable() { // from class: X.0idw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Context context2 = context;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("流量海关：跳出行为被拦截，鉴权 id = ");
                    sb.append(controlRule.getCertId());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context2, StringBuilderCache.release(sb), 0));
                }
            };
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                runnable.run();
                return;
            } else {
                C305600Brf.LIZ.post(runnable);
                return;
            }
        }
        RuleExtraData extraData = controlRule.getExtraData();
        if (extraData == null || (toastText = extraData.getToastText()) == null || toastText.length() == 0) {
            return;
        }
        TransmitHandler transmitHandler2 = C305600Brf.LIZ;
        Runnable runnable2 = new Runnable() { // from class: X.0WB8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, toastText, 0));
            }
        };
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            runnable2.run();
        } else {
            C305600Brf.LIZ.post(runnable2);
        }
    }

    public void LJI(Activity activity, final ControlRule controlRule, final InterfaceC1254620ie1 interfaceC1254620ie1) {
        DialogStyle dialogStyle;
        if (activity == null) {
            interfaceC1254620ie1.LIZ(controlRule);
            return;
        }
        RouteOutInterceptDialog routeOutInterceptDialog = new RouteOutInterceptDialog(activity);
        RuleExtraData extraData = controlRule.getExtraData();
        if (extraData == null || (dialogStyle = extraData.getDialogStyle()) == null) {
            DialogStyle.Companion.getClass();
            dialogStyle = DialogStyle.defaultInterceptDialogStyle;
        }
        routeOutInterceptDialog.dialogViewTitle(dialogStyle.getTitle());
        routeOutInterceptDialog.dialogContent(dialogStyle.getText());
        routeOutInterceptDialog.countdownMs(dialogStyle.getDialogDismissMs());
        routeOutInterceptDialog.positiveText(dialogStyle.getPositiveText());
        routeOutInterceptDialog.negativeText(dialogStyle.getNegativeText());
        routeOutInterceptDialog.setAlertEventListener(new InterfaceC1433805cb() { // from class: X.0idx
            @Override // X.InterfaceC1433805cb
            public final void LIZ(RouteOutInterceptDialog routeOutInterceptDialog2) {
                interfaceC1254620ie1.LIZJ(controlRule);
                routeOutInterceptDialog2.dismiss();
            }

            @Override // X.InterfaceC1433805cb
            public final void LIZIZ(RouteOutInterceptDialog routeOutInterceptDialog2) {
                interfaceC1254620ie1.LIZIZ(controlRule);
                routeOutInterceptDialog2.dismiss();
            }
        });
        routeOutInterceptDialog.onShowListener(new DialogInterface.OnShowListener() { // from class: X.0idz
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                interfaceC1254620ie1.LJ(controlRule);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(routeOutInterceptDialog);
    }

    public void LJIIIIZZ(Activity activity, final ControlRule controlRule, final InterfaceC1254620ie1 interfaceC1254620ie1) {
        DialogStyle dialogStyle;
        if (activity == null) {
            interfaceC1254620ie1.LIZ(controlRule);
            return;
        }
        RouteOutAlertDialog routeOutAlertDialog = new RouteOutAlertDialog(activity);
        RuleExtraData extraData = controlRule.getExtraData();
        if (extraData == null || (dialogStyle = extraData.getDialogStyle()) == null) {
            DialogStyle.Companion.getClass();
            dialogStyle = DialogStyle.defaultAlertDialogStyle;
        }
        routeOutAlertDialog.dialogViewTitle(dialogStyle.getTitle());
        routeOutAlertDialog.dialogContent(dialogStyle.getText());
        routeOutAlertDialog.positiveText(dialogStyle.getPositiveText());
        routeOutAlertDialog.negativeText(dialogStyle.getNegativeText());
        routeOutAlertDialog.setAlertEventListener(new InterfaceC1433705ca() { // from class: X.0idy
            @Override // X.InterfaceC1433705ca
            public final void LIZ(RouteOutAlertDialog routeOutAlertDialog2) {
                interfaceC1254620ie1.LIZJ(controlRule);
                routeOutAlertDialog2.dismiss();
            }

            @Override // X.InterfaceC1433705ca
            public final void LIZIZ(RouteOutAlertDialog routeOutAlertDialog2) {
                interfaceC1254620ie1.LIZIZ(controlRule);
                routeOutAlertDialog2.dismiss();
            }
        });
        routeOutAlertDialog.onShowListener(new DialogInterface.OnShowListener() { // from class: X.0ie0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                interfaceC1254620ie1.LJ(controlRule);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(routeOutAlertDialog);
    }
}
