package X;

import O.O;
import android.app.Activity;
import android.app.Dialog;
import android.app.NotificationChannel;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.permission.boot.ISysPermissionPageCallback;
import com.bytedance.android.service.manager.permission.boot.LottieAnimatorModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.interfaze.RequestResultCallback;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushImpl;
import com.bytedance.push.third.PushChannelHelper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import com.ss.android.ugc.awemepushapi.settings.PushGuideFailedMigrateExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.15GI, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15GI {
    public static final C15GI LIZ = new C15GI();
    public static final ArrayList<NotificationChannel> LIZIZ = new ArrayList<>();
    public static LottieAnimatorModel LIZJ;

    public static void LJIIJ(int i) {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LJIIJJI(string);
    }

    public static boolean LIZIZ(IPushPermissionGuideData iPushPermissionGuideData) {
        Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
        Activity activity = null;
        if (!(topActivity instanceof AmeActivity)) {
            topActivity = null;
        }
        Activity topActivity2 = ActivityLifecycleObserver.getIns().getTopActivity();
        if (topActivity2 instanceof IActivityResult) {
            activity = topActivity2;
        }
        if (topActivity == null && activity == null) {
            return false;
        }
        if (iPushPermissionGuideData.LJJIIZ() != 1 && ABManager.getInstance().getIntValue(true, "system_notification_permission_switch", 31744, 0) != 2) {
            return false;
        }
        return true;
    }

    public static void LJIIJJI(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Runnable runnable = new Runnable() { // from class: X.03ha
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), text, null, null, 0, false, null, false, 236, null);
            }
        };
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            runnable.run();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PermissionDialogUtils_showToast");
        transmitHandler.postDelayed(runnable, 300L);
    }

    public static void LJIIIZ(String str) {
        String strLIZ;
        AnonymousClass0157 anonymousClass0157LIZ = AnonymousClass0156.LIZ();
        if (anonymousClass0157LIZ != null && anonymousClass0157LIZ.LIZIZ()) {
            try {
                AnonymousClass0157 anonymousClass0157LIZ2 = AnonymousClass0156.LIZ();
                LottieAnimatorModel lottieAnimatorModel = null;
                if (anonymousClass0157LIZ2 != null) {
                    strLIZ = anonymousClass0157LIZ2.LIZ();
                } else {
                    strLIZ = null;
                }
                if (!TextUtils.isEmpty(strLIZ)) {
                    AnonymousClass0157 anonymousClass0157LIZ3 = AnonymousClass0156.LIZ();
                    if (anonymousClass0157LIZ3 != null) {
                        str = anonymousClass0157LIZ3.LIZ();
                    } else {
                        str = null;
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    lottieAnimatorModel = (LottieAnimatorModel) GsonUtil.getGson().fromJson(str, LottieAnimatorModel.class);
                }
                LIZJ = lottieAnimatorModel;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.per18", "setNotificationAnimator", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("Push-PermissionDialog", O.C("parse animator config ", e.getMessage()));
            }
        }
    }

    public static void LJ(String scenes, IPushPermissionRequestCallback resultCallback) {
        final FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        CrashlyticsWrapper.log("Push-PermissionDialog", "open system notification settings");
        final C15I5 c15i5 = new C15I5();
        c15i5.c = resultCallback;
        c15i5.d = scenes;
        Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
        if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity, new Runnable() { // from class: X.15GU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.add(c15i5, "Push-PermissionDialog");
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                }
            });
        }
    }

    public static void LJIIIIZZ(IPushPermissionGuideData iPushPermissionGuideData, int i) throws JSONException {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(iPushPermissionGuideData.LJJLIIIJILLIZJL());
            jSONObject.put("target_landing_type", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.per18", "reportPushClickEvent", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        C15GE.LIZLLL(iPushPermissionGuideData, jSONObject);
    }

    public static boolean LIZ(FragmentManager manager, IPushPermissionGuideData iPushPermissionGuideData) {
        Dialog dialog;
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (iPushPermissionGuideData == null) {
            return false;
        }
        String enterFrom = iPushPermissionGuideData.getEnterFrom();
        if (manager.isStateSaved()) {
            LJII(enterFrom, iPushPermissionGuideData, "manager stated error");
            return false;
        }
        if (((Boolean) PushGuideFailedMigrateExperiment.LIZ.getValue()).booleanValue() || Intrinsics.areEqual(iPushPermissionGuideData.LJIIIIZZ(), "rec_push")) {
            return true;
        }
        Map<String, Object> extraData = iPushPermissionGuideData.getExtraData();
        if (extraData != null && extraData.get("subscribe_dialog_params") != null) {
            return true;
        }
        List<Fragment> fragments = manager.getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if ((fragment instanceof DialogFragment) && (dialog = ((DialogFragment) fragment).getDialog()) != null && dialog.isShowing()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("avoided_by_other_popup: ");
                sb.append(fragment.getClass().getSimpleName());
                LJII(enterFrom, iPushPermissionGuideData, StringBuilderCache.release(sb));
                return false;
            }
        }
        return true;
    }

    public static HashMap LIZJ(IPushPermissionGuideData pushGuideParams, C15GR c15gr) {
        String str;
        Map<String, Object> mapLIZLLL;
        Object obj;
        Intrinsics.checkNotNullParameter(pushGuideParams, "pushGuideParams");
        HashMap map = new HashMap();
        Map<String, Object> extraData = pushGuideParams.getExtraData();
        if (extraData != null && (obj = extraData.get("event_type")) != null) {
            map.put("show_reason", obj);
            obj.toString();
        }
        map.put("incentive_type", pushGuideParams.LJJLIIIJJI());
        map.put("group_id", Long.valueOf(pushGuideParams.getGroupId()));
        map.put("rule_id", Long.valueOf(pushGuideParams.LJFF()));
        map.put("trigger_mode", pushGuideParams.LJIIZILJ());
        if (TextUtils.isEmpty(pushGuideParams.LJIIIIZZ())) {
            str = "all";
        } else {
            str = "single";
        }
        map.put("setting_type", str);
        map.put("server_target_landing_type", Integer.valueOf(pushGuideParams.LJJIIZ()));
        map.put("target_landing_type", Integer.valueOf(pushGuideParams.LJJIIZ()));
        map.put("ttpush_event_extra", pushGuideParams.LJJLIIIJILLIZJL());
        Map<String, Object> extraData2 = pushGuideParams.getExtraData();
        if (extraData2 != null && extraData2.get("subscribe_dialog_params") != null) {
            map.put("is_from_subscription", 1);
        }
        if (c15gr != null && (mapLIZLLL = c15gr.LIZLLL()) != null) {
            for (Map.Entry<String, Object> entry : mapLIZLLL.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        map.put("selection_type", "default");
        return map;
    }

    public static void LJII(String enterFrom, IPushPermissionGuideData pushPermissionGuideData, String reason) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(pushPermissionGuideData, "pushPermissionGuideData");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C15GE.LIZIZ(enterFrom, reason, LIZJ(pushPermissionGuideData, null));
    }

    @Deprecated(message = "仅UG内部同学使用，外部建议使用openSystemNotificationSettings方法")
    public static void LIZLLL(final int i, final Fragment fragment, String scenes) {
        String packageName;
        Intent intent;
        boolean zOpenSysPushSettingsPage;
        String packageName2;
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (Build.VERSION.SDK_INT >= 26) {
            intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
            Context context = fragment.getContext();
            if (context != null) {
                packageName2 = context.getPackageName();
            } else {
                packageName2 = null;
            }
            Intrinsics.checkNotNull(intent.putExtra("android.provider.extra.APP_PACKAGE", packageName2));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("package:");
            Context context2 = fragment.getContext();
            if (context2 != null) {
                packageName = context2.getPackageName();
            } else {
                packageName = null;
            }
            sb.append(packageName);
            intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse(StringBuilderCache.release(sb)));
        }
        if (fragment.isAdded()) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            PushImpl pushImpl = C447300HZd.LIZ;
            pushImpl.getClass();
            if (PushServiceManager.get().getIPermissionBootExternalService().shouldOpenSysPushSettingsByPushSdk(applicationContext)) {
                ISysPermissionPageCallback iSysPermissionPageCallback = new ISysPermissionPageCallback() { // from class: com.ss.android.ugc.push.permission_dialog.PermissionDialogUtils$openNotificationSettings$callback$1
                    @Override // com.bytedance.android.service.manager.permission.boot.ISysPermissionPageCallback
                    public void onUserDenied() {
                        fragment.onActivityResult(i, 0, null);
                    }

                    @Override // com.bytedance.android.service.manager.permission.boot.ISysPermissionPageCallback
                    public void onUserGranted() {
                        fragment.onActivityResult(i, 0, null);
                    }
                };
                AnonymousClass0157 anonymousClass0157LIZ = AnonymousClass0156.LIZ();
                if (anonymousClass0157LIZ != null && anonymousClass0157LIZ.LIZIZ()) {
                    LottieAnimatorModel lottieAnimatorModel = LIZJ;
                    if (lottieAnimatorModel == null) {
                        lottieAnimatorModel = new LottieAnimatorModel();
                        lottieAnimatorModel.url = "https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/gif_push_permission_hand_lottie.json";
                        lottieAnimatorModel.virtualWidth = 360;
                        lottieAnimatorModel.width = 60;
                        lottieAnimatorModel.height = 60;
                    }
                    LIZJ = null;
                    FragmentActivity activity = fragment.getActivity();
                    pushImpl.getClass();
                    zOpenSysPushSettingsPage = PushServiceManager.get().getIPermissionBootExternalService().openSysPushSettingsPage(scenes, activity, lottieAnimatorModel, iSysPermissionPageCallback);
                } else {
                    FragmentActivity activity2 = fragment.getActivity();
                    pushImpl.getClass();
                    zOpenSysPushSettingsPage = PushServiceManager.get().getIPermissionBootExternalService().openSysPushSettingsPage(scenes, activity2, iSysPermissionPageCallback);
                }
                if (zOpenSysPushSettingsPage) {
                    return;
                }
            }
            fragment.startActivityForResult(intent, i);
        }
    }

    public final void LJIILIIL(IPushPermissionRequestCallback iPushPermissionRequestCallback, final String showReason, final HashMap map) {
        IActivityResult iActivityResult;
        AmeActivity ameActivity;
        int i;
        Intrinsics.checkNotNullParameter(showReason, "showReason");
        if (map == null) {
            map = new HashMap();
        }
        map.put("show_reason", showReason);
        final C15GM c15gm = new C15GM(iPushPermissionRequestCallback, showReason, map);
        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("54236930", MapsKt__MapsKt.hashMapOf(TuplesKt.to("show_reason", showReason)), ActivityStack.getValidTopActivity(), (Map<String, ? extends Object>) null);
        Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
        if (!(topActivity instanceof AmeActivity)) {
            topActivity = null;
        }
        Activity topActivity2 = ActivityLifecycleObserver.getIns().getTopActivity();
        if (!(topActivity2 instanceof IActivityResult)) {
            topActivity2 = null;
        }
        if ((topActivity == null && topActivity2 == null) || (ABManager.getInstance().getIntValue(true, "system_notification_permission_switch", 31744, 0) != 2 && (ABManager.getInstance().getIntValue(true, "system_notification_permission_switch", 31744, 0) == 0 || (!DeviceUtils.isHuawei() ? !DeviceUtils.isVivo() || (i = Build.VERSION.SDK_INT) < 30 || i >= 33 : System.currentTimeMillis() - C0I1O.LIZ().getLong("last_show_time_huawei", 0L) <= 172800000)))) {
            LJ(showReason, c15gm);
            getClass();
            LJFF(0, showReason, "direct", "default", map);
            return;
        }
        CrashlyticsWrapper.log("Push-PermissionDialog", "try show system dialog");
        Activity topActivity3 = ActivityLifecycleObserver.getIns().getTopActivity();
        if ((topActivity3 instanceof AmeActivity) && (ameActivity = (AmeActivity) topActivity3) != null) {
            ameActivity.putAmeActivityResultListener("callback_system_notification", new AmeSSActivity.IOnActivityResultListener() { // from class: X.15GP
                @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity.IOnActivityResultListener
                public final void onActivityResult(int i2, int i3, Intent intent) {
                    C447300HZd.LIZ.LJ(i2, i3, intent);
                }
            });
        } else {
            ComponentCallbacks2 topActivity4 = ActivityLifecycleObserver.getIns().getTopActivity();
            if ((topActivity4 instanceof IActivityResult) && (iActivityResult = (IActivityResult) topActivity4) != null) {
                iActivityResult.setActivityResultListener(new ActivityResultListener() { // from class: X.15GQ
                    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
                    public final boolean onActivityResult(int i2, int i3, Intent intent) {
                        C447300HZd.LIZ.LJ(i2, i3, intent);
                        return false;
                    }
                });
            }
        }
        PushImpl pushImpl = C447300HZd.LIZ;
        RequestResultCallback requestResultCallback = new RequestResultCallback() { // from class: X.15GK
            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
            public final void onUserReject() {
                c15gm.onPermissionDenied();
            }

            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
            public final void onUserAgree(boolean z) {
                c15gm.onPermissionGranted();
            }

            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
            public final void onRequestResult(boolean z, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("try show system dialog result is ");
                sb.append(z);
                CrashlyticsWrapper.log("Push-PermissionDialog", StringBuilderCache.release(sb));
                if (z) {
                    C0I1O.LIZ().storeLong("last_show_time_huawei", System.currentTimeMillis());
                    C15GI c15gi = C15GI.LIZ;
                    String str2 = showReason;
                    HashMap<String, Object> map2 = map;
                    c15gi.getClass();
                    C15GI.LJFF(1, str2, "direct", "default", map2);
                    return;
                }
                C15GI c15gi2 = C15GI.LIZ;
                C15GI.LJ(showReason, c15gm);
                String str3 = showReason;
                HashMap<String, Object> map3 = map;
                c15gi2.getClass();
                C15GI.LJFF(0, str3, "direct", "default", map3);
            }
        };
        pushImpl.getClass();
        PushChannelHelper.LJIIJJI(C0HAY.LIZ).LJIIL(showReason, null, true, requestResultCallback);
    }

    public static void LJFF(int i, String str, String str2, String str3, HashMap map) {
        if (map != null) {
            map.put("target_landing_type", Integer.valueOf(i));
        }
        C15GE.LIZ(str, str2, "click", str3, map);
    }

    public static void LJIIL(final IPushPermissionGuideData pushGuideParams, String str, String str2, HashMap map, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
        IActivityResult iActivityResult;
        AmeActivity ameActivity;
        String str3 = str2;
        String str4 = str;
        Intrinsics.checkNotNullParameter(pushGuideParams, "pushGuideParams");
        if (str4 == null) {
            str4 = "modal_view";
        }
        if (str3 == null) {
            str3 = "default";
        }
        final HashMap mapLIZJ = LIZJ(pushGuideParams, null);
        if (map != null) {
            mapLIZJ.putAll(map);
        }
        LJIIIZ(pushGuideParams.LJJIJL());
        final C15GL c15gl = new C15GL(pushGuideParams, str4, str3, mapLIZJ, iPushPermissionRequestCallback);
        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("54236930", MapsKt__MapsKt.hashMapOf(TuplesKt.to("show_reason", pushGuideParams.LJJJIL())), ActivityStack.getValidTopActivity(), (Map<String, ? extends Object>) null);
        if (LIZIZ(pushGuideParams)) {
            CrashlyticsWrapper.log("Push-PermissionDialog", "try show system dialog");
            Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
            if ((topActivity instanceof AmeActivity) && (ameActivity = (AmeActivity) topActivity) != null) {
                ameActivity.putAmeActivityResultListener("callback_system_notification", new AmeSSActivity.IOnActivityResultListener() { // from class: X.15GN
                    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity.IOnActivityResultListener
                    public final void onActivityResult(int i, int i2, Intent intent) {
                        C447300HZd.LIZ.LJ(i, i2, intent);
                    }
                });
            } else {
                ComponentCallbacks2 topActivity2 = ActivityLifecycleObserver.getIns().getTopActivity();
                if ((topActivity2 instanceof IActivityResult) && (iActivityResult = (IActivityResult) topActivity2) != null) {
                    iActivityResult.setActivityResultListener(new ActivityResultListener() { // from class: X.15GO
                        @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
                        public final boolean onActivityResult(int i, int i2, Intent intent) {
                            C447300HZd.LIZ.LJ(i, i2, intent);
                            return false;
                        }
                    });
                }
            }
            PushImpl pushImpl = C447300HZd.LIZ;
            String enterFrom = pushGuideParams.getEnterFrom();
            final String str5 = str4;
            final String str6 = str3;
            RequestResultCallback requestResultCallback = new RequestResultCallback() { // from class: X.15GJ
                @Override // com.bytedance.common.push.interfaze.RequestResultCallback
                public final void onUserReject() {
                    c15gl.onPermissionDenied();
                }

                @Override // com.bytedance.common.push.interfaze.RequestResultCallback
                public final void onUserAgree(boolean z) {
                    c15gl.onPermissionGranted();
                }

                @Override // com.bytedance.common.push.interfaze.RequestResultCallback
                public final void onRequestResult(boolean z, String str7) throws JSONException {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("try show system dialog result is ");
                    sb.append(z);
                    CrashlyticsWrapper.log("Push-PermissionDialog", StringBuilderCache.release(sb));
                    if (z) {
                        C0I1O.LIZ().storeLong("last_show_time_huawei", System.currentTimeMillis());
                        C15GI.LJFF(1, pushGuideParams.getEnterFrom(), str5, str6, mapLIZJ);
                        C15GI.LJIIIIZZ(pushGuideParams, 1);
                        return;
                    }
                    C15GI.LJ(pushGuideParams.getEnterFrom(), c15gl);
                    C15GI.LJFF(0, pushGuideParams.getEnterFrom(), str5, str6, mapLIZJ);
                    C15GI.LJIIIIZZ(pushGuideParams, 0);
                }
            };
            pushImpl.getClass();
            PushChannelHelper.LJIIJJI(C0HAY.LIZ).LJIIL(enterFrom, null, true, requestResultCallback);
            return;
        }
        LJ(pushGuideParams.getEnterFrom(), c15gl);
        LJFF(0, pushGuideParams.getEnterFrom(), str4, str3, mapLIZJ);
        LJIIIIZZ(pushGuideParams, 0);
    }
}
