package X;

import android.app.Activity;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.widget.dialog.abs.BaseDialog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiment.FakeIconExperimentV2;
import com.ss.android.ugc.aweme.feed.fakeicon.ActionType;
import com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation;
import com.ss.android.ugc.aweme.feed.fakeicon.AppWidgetGuideHelper;
import com.ss.android.ugc.aweme.feed.fakeicon.FakeIconStatusSore;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I7A, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I7A {
    public static final C0I7A LIZ = new C0I7A();
    public static final TransmitHandler LIZIZ;
    public static WeakReference<C1510805p1> LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FakeIconDialogManager_<clinit>_handler");
        LIZIZ = transmitHandler;
    }

    public static void LIZ() {
        C1510805p1 c1510805p1;
        WeakReference<C1510805p1> weakReference = LIZJ;
        if (weakReference != null && (c1510805p1 = weakReference.get()) != null) {
            if (c1510805p1.isShowing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1510805p1);
            }
            WeakReference<C1510805p1> weakReference2 = LIZJ;
            if (weakReference2 != null) {
                weakReference2.clear();
            }
        }
    }

    public static boolean LIZIZ() {
        if (FakeIconStatusSore.LIZIZ() < ((Number) FakeIconExperimentV2.LJFF.getValue()).intValue() && !FakeIconStatusSore.LIZJ) {
            if (Intrinsics.areEqual(FakeIconStatusSore.LIZ(), FakeIconStatusSore.LIZLLL().getString("dialog_show_times_date", ""))) {
                FakeIconStatusSore.LIZJ = true;
            } else {
                return false;
            }
        }
        return true;
    }

    public final synchronized void LIZJ(final Context context, final ActionType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LIZIZ() && (context instanceof Activity)) {
            FakeIconStatusSore.LIZLLL = FakeIconStatusSore.LIZIZ() + 1;
            FakeIconStatusSore.LIZLLL().storeInt("dialog_show_times", FakeIconStatusSore.LIZLLL);
            FakeIconStatusSore.LIZJ = true;
            FakeIconStatusSore.LIZLLL().storeString("dialog_show_times_date", FakeIconStatusSore.LIZ());
            LIZIZ.post(new Runnable() { // from class: X.0I76
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                    if (!((Activity) context).isFinishing() && !((Activity) context).isDestroyed()) {
                        C1510805p1 c1510805p1 = new C1510805p1(type, (Activity) context);
                        C0I7A c0i7a = C0I7A.LIZ;
                        C0I7A.LIZJ = new WeakReference<>(c1510805p1);
                        Window window = c1510805p1.LIZ.getWindow();
                        if (window != null) {
                            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c1510805p1, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 48, 0, 0);
                        final ActionType actionType = type;
                        Context context2 = context;
                        final WeakReference weakReference = new WeakReference(context2);
                        InterfaceC438410H0y interfaceC438410H0y = AppWidgetGuideHelper.LIZ;
                        InterfaceC438410H0y interfaceC438410H0y2 = new InterfaceC438410H0y() { // from class: X.0I77
                            /* JADX WARN: Type inference failed for: r0v8, types: [X.0WOd, X.0WOf] */
                            @Override // X.InterfaceC438410H0y
                            public final void onSuccess(final int i) {
                                if (i == 11) {
                                    C0I7A c0i7a2 = C0I7A.LIZ;
                                    C0I7A.LIZ();
                                    final Activity activity = weakReference.get();
                                    if (activity != null) {
                                        final ?? r0 = new BaseDialog(i, activity) { // from class: X.0WOf
                                            public final int g;

                                            @Override // X.AbstractDialogInterfaceC826640WOd
                                            public final void LIZLLL() {
                                            }

                                            @Override // X.AbstractDialogInterfaceC826640WOd
                                            public final void LIZIZ() {
                                                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.h60);
                                                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.e, R.id.h61);
                                                if (this.g == 11) {
                                                    imageView.setImageResource(R.drawable.__res_0x7f0813c1);
                                                    textView.setText("添加成功");
                                                } else {
                                                    imageView.setImageResource(R.drawable.__res_0x7f0813c2);
                                                    textView.setText("添加失败");
                                                }
                                            }

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(activity);
                                                Intrinsics.checkNotNullParameter(activity, "activity");
                                                this.g = i;
                                                this.b = true;
                                                BaseDialog.CustomBackPressedDialog customBackPressedDialog = this.d;
                                                if (customBackPressedDialog != null) {
                                                    customBackPressedDialog.setCancelable(true);
                                                }
                                                BaseDialog.CustomBackPressedDialog customBackPressedDialog2 = this.d;
                                                if (customBackPressedDialog2 != null) {
                                                    customBackPressedDialog2.setCanceledOnTouchOutside(true);
                                                    this.c = true;
                                                }
                                            }

                                            @Override // X.AbstractDialogInterfaceC826640WOd
                                            public final View LIZJ(Activity activity2, FrameLayout frameLayout) throws Throwable {
                                                Intrinsics.checkNotNullParameter(activity2, "activity");
                                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(activity2.getLayoutInflater(), R.layout.__res_0x7f0d0865, frameLayout, false);
                                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                                                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                                            }
                                        };
                                        r0.LJ();
                                        C0I7A.LIZIZ.postDelayed(new Runnable() { // from class: X.0I79
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                dismiss();
                                            }
                                        }, 2000L);
                                    }
                                    Task.callInBackground(new Callable() { // from class: X.0I78
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() {
                                            FakeIconStatusSore.LIZLLL().storeBoolean("icon_added", true);
                                            FakeIconStatusSore.LJ = Boolean.TRUE;
                                            return Unit.INSTANCE;
                                        }
                                    });
                                    AppIconLocation appIconLocation = C0I7J.LIZ;
                                    ActionType type2 = actionType;
                                    Intrinsics.checkNotNullParameter(type2, "type");
                                    Map mutableMap = MapsKt__MapsKt.toMutableMap(C0I7J.LIZ(type2));
                                    mutableMap.put("result_type", "success");
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("shortcut_guide_result", (Map<String, String>) mutableMap, "com.ss.android.ugc.aweme.feed.fakeicon.FakeIconLoggerHelper", "com.ss.android.ugc.aweme.feed.fakeicon.FakeIconLoggerHelper", "logDialogAddResult", "(Lcom/ss/android/ugc/aweme/feed/fakeicon/ActionType;Z)V", "0");
                                }
                            }
                        };
                        Intrinsics.checkNotNullParameter(context2, "context");
                        new AppWidgetProvider() { // from class: X.0I1m
                            public AsyncContext _async_context;

                            /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlin.Unit] */
                            @Override // android.appwidget.AppWidgetProvider
                            public final void onUpdate(Context context3, AppWidgetManager appWidgetManager, int[] iArr) {
                                CallScope callScope = new CallScope();
                                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                CallResult callResult = callScope.getCallResult();
                                C454820Hll.LIZ.LIZJ();
                                ?? r1 = Unit.INSTANCE;
                                callResult.value = r1;
                                callScope.setHasMatched(true);
                                if (!callScope.getHasMatched()) {
                                    callScope.getCallResult().value = r1;
                                }
                                callScope.getCallResult();
                            }
                        };
                        if (Build.VERSION.SDK_INT >= 26) {
                            AppWidgetManager appWidgetManager = (AppWidgetManager) context2.getSystemService(AppWidgetManager.class);
                            if (appWidgetManager.isRequestPinAppWidgetSupported()) {
                                IntentFilter intentFilter = new IntentFilter();
                                intentFilter.addAction("widget_callback_receiver");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context2, new BroadcastReceiver() { // from class: X.0H0w
                                    public AsyncContext _async_context;

                                    @Override // android.content.BroadcastReceiver
                                    public final void onReceive(Context context3, Intent intent) {
                                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                        try {
                                            LIZ(context3, intent);
                                        } finally {
                                            CallbackContextCarrier.restore(zReplay);
                                        }
                                    }

                                    public final void LIZ(Context context3, Intent intent) {
                                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                            PlayerJatoHelper.onReceiverReceive();
                                        }
                                        Intrinsics.checkNotNullParameter(context3, "context");
                                        Intrinsics.checkNotNullParameter(intent, "intent");
                                        InterfaceC438410H0y interfaceC438410H0y3 = AppWidgetGuideHelper.LIZ;
                                        if (interfaceC438410H0y3 != null) {
                                            interfaceC438410H0y3.onSuccess(11);
                                        }
                                        AppWidgetGuideHelper.LIZ = null;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context3, this);
                                    }
                                }, intentFilter);
                                Intent intent = new Intent();
                                intent.setAction("widget_callback_receiver");
                                AppWidgetGuideHelper.LIZ = interfaceC438410H0y2;
                                try {
                                    if (appWidgetManager.requestPinAppWidget(new ComponentName(context2, (Class<?>) C464030I1m.class), null, PendingIntent.getBroadcast(context2, 0, intent, 201326592))) {
                                        interfaceC438410H0y2.onSuccess(10);
                                    } else {
                                        C0I7A.LIZ();
                                    }
                                } catch (IllegalStateException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.fak2.app51", "repinwid", "java/lang/IllegalStateException", ProfileManager.VERSION);
                                    C0I7A.LIZ();
                                }
                            }
                        }
                        AppIconLocation appIconLocation = C0I7J.LIZ;
                        ActionType type2 = type;
                        Intrinsics.checkNotNullParameter(type2, "type");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("shortcut_guide_show", (Map<String, String>) C0I7J.LIZ(type2), "com.ss.android.ugc.aweme.feed.fakeicon.FakeIconLoggerHelper", "com.ss.android.ugc.aweme.feed.fakeicon.FakeIconLoggerHelper", "logDialogShow", "(Lcom/ss/android/ugc/aweme/feed/fakeicon/ActionType;)V", "0");
                    }
                }
            });
        }
    }
}
