package X;

import Y.AObjectS131S0000000_40;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.networkopt.ABConfig;
import com.ss.android.ugc.aweme.networkopt.NetworkDancer;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* renamed from: X.13mP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20152213mP implements C13WV {
    @Override // X.C13WV
    public final void LIZIZ(boolean z) {
    }

    @Override // X.C13WV
    public final void LJI() {
    }

    @Override // X.C13WV
    public final void LIZ() throws JSONException {
        if (ABConfig.LIZJ() != 0) {
            C20123313hk.LIZLLL(10);
        }
    }

    @Override // X.C13WV
    public final void LIZJ() throws JSONException {
        if (ABConfig.LIZJ() != 0) {
            C20123313hk.LIZLLL(51);
        }
    }

    @Override // X.C13WV
    public final void LJFF() throws JSONException {
        if (ABConfig.LIZJ() != 0) {
            C20123313hk.LIZLLL(1);
        }
    }

    @Override // X.C13WV
    public final void LJII() throws JSONException {
        if (ABConfig.LIZJ() != 0) {
            C20123313hk.LIZJ(1);
        }
    }

    public static void LJIIL() throws JSONException {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("华为网络切换监听器Observer注册：");
            sb.append(C20152513mS.LIZIZ);
            C20123313hk.LJI(StringBuilderCache.release(sb));
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "HwWeakNetKit_registerNetSwitchBroadcast");
            final TransmitHandler transmitHandler2 = transmitHandler;
            LJ(AppContextManager.INSTANCE.getApplicationContext().getContentResolver(), C20152513mS.LIZJ, new ContentObserver(transmitHandler2) { // from class: X.13mQ
                public long LIZ;
                public AsyncContext _async_context;

                @Override // android.database.ContentObserver
                public final void onChange(boolean z) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ(z);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public final void LIZ(boolean z) throws JSONException {
                    Bundle bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call;
                    super.onChange(z);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - this.LIZ < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        return;
                    }
                    try {
                        AppContextManager appContextManager = AppContextManager.INSTANCE;
                        String packageName = appContextManager.getApplicationContext().getPackageName();
                        Bundle bundle = new Bundle();
                        bundle.putString("packageName", packageName);
                        bundle.putString("hms_cp_bundle_key", "content://com.huawei.hms.contentprovider/com.huawei.hms.wireless/qoe");
                        bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(appContextManager.getApplicationContext().getContentResolver(), C20152513mS.LIZ, "QueryNwChangeInfo", packageName, bundle);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.pla.hww2", "com_ss_android_ugc_aweme_networkopt_platform_HwWeakNetKit$HwNetSwitchObserver_fork_by_transmit_onChange", "java/lang/Exception", ProfileManager.VERSION);
                        C20123313hk.LIZIZ(e.toString());
                        C20123313hk.LJ(1406);
                    }
                    if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call == null) {
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("网络更改信号接收：");
                    sb2.append(C20152213mP.LJIIJ(bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call));
                    C20123313hk.LJI(StringBuilderCache.release(sb2));
                    int i = bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getInt("switchStatus");
                    int i2 = bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getInt("switchType");
                    if (i == 1 && i2 != 0 && ((Boolean) ABConfig.LIZLLL.getValue()).booleanValue()) {
                        C20123313hk.LJI("收到切换通知，完成切换清理");
                        C13U1.LIZ().LJJJJJ();
                    }
                    this.LIZ = jCurrentTimeMillis;
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.pla.hww", "regnet1swbro1", "java/lang/Exception", ProfileManager.VERSION);
            C20123313hk.LIZIZ(e.toString());
            C20123313hk.LJ(1407);
        }
    }

    @Override // X.C13WV
    public final void LIZLLL() throws JSONException {
        boolean z;
        final Application application = ApplicationHolder.getApplication();
        if (ABConfig.LIZJ() != 0) {
            z = true;
        } else {
            z = false;
        }
        boolean zBooleanValue = ((Boolean) ABConfig.LIZJ.getValue()).booleanValue();
        if (z) {
            try {
                LJIILIIL(application);
                LJIIJJI(application);
                ThreadPoolHelper.getScheduledExecutor().scheduleAtFixedRate(new Runnable() { // from class: X.13mR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        C20152213mP.LJIILIIL(application);
                    }
                }, 60L, 240L, TimeUnit.SECONDS);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.pla.hww", "oweanet1pre7in", "java/lang/Exception", ProfileManager.VERSION);
                C20123313hk.LIZIZ(e.toString());
                C20123313hk.LJ(1404);
                return;
            }
        }
        if (zBooleanValue) {
            if (!z) {
                LJIILIIL(application);
                ThreadPoolHelper.getScheduledExecutor().scheduleAtFixedRate(new Runnable() { // from class: X.13mR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        C20152213mP.LJIILIIL(application);
                    }
                }, 60L, 240L, TimeUnit.SECONDS);
            }
            LJIIL();
        }
    }

    @Override // X.C13WV
    public final void LJIIIIZZ() throws JSONException {
        if (ABConfig.LIZJ() != 0) {
            Bundle bundle = new Bundle();
            bundle.putString("hms_cp_bundle_key", "content://com.huawei.hms.contentprovider/com.huawei.hms.wireless/qoe");
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            bundle.putString("pkg_Name", appContextManager.getApplicationContext().getPackageName());
            bundle.putString("event_Type", ProfileManager.VERSION);
            bundle.putInt(Scene.SCENE_SERVICE, 2);
            bundle.putInt("experience", 1);
            C20123313hk.LJI("卡顿上报：report start");
            try {
                GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(appContextManager.getApplicationContext().getContentResolver(), C20152513mS.LIZ, "ReportAppQuality", appContextManager.getApplicationContext().getPackageName(), bundle);
                C20123313hk.LJ(101);
            } catch (SecurityException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.pla.hww", "orelbl", "java/lang/SecurityException", ProfileManager.VERSION);
                C20123313hk.LJI("卡顿上报：report failed");
                C20123313hk.LJ(1001);
            }
            C20123313hk.LJI("卡顿上报：report stop");
        }
    }

    @Override // X.C13WV
    public final void LJIIIZ(Bundle bundle) {
        if (ABConfig.LIZJ() == 0 || !((Boolean) ABConfig.LIZIZ.getValue()).booleanValue()) {
            return;
        }
        NetworkDancer.LIZIZ().LJ(bundle);
    }

    public static String LJIIJ(Bundle bundle) {
        String strRelease = "";
        for (String str : bundle.keySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append("{");
            sb.append(str);
            sb.append(": ");
            sb.append(bundle.get(str));
            sb.append("}; ");
            strRelease = StringBuilderCache.release(sb);
        }
        return strRelease;
    }

    public static void LJIIJJI(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("华为高铁信号监听器Observer注册：");
        Uri uri = C20152513mS.LIZIZ;
        sb.append(uri);
        C20123313hk.LJI(StringBuilderCache.release(sb));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HwWeakNetKit_registerMetroObserver");
        final TransmitHandler transmitHandler2 = transmitHandler;
        LJ(context.getContentResolver(), uri, new ContentObserver(transmitHandler2) { // from class: X.13mO
            public AsyncContext _async_context;

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(z);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(boolean z) throws JSONException {
                if (ABConfig.LIZJ() == 0 || ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS131S0000000_40(0))).booleanValue() || !((Boolean) ABConfig.LIZIZ.getValue()).booleanValue()) {
                    return;
                }
                try {
                    C20123313hk.LJFF(11);
                    C20123313hk.LJI("华为高铁更改信号接收");
                    super.onChange(z);
                    Bundle bundle = new Bundle();
                    bundle.putString("hms_cp_bundle_key", "content://com.huawei.hms.contentprovider/com.huawei.hms.wireless/qoe");
                    bundle.putInt("pid", Process.myPid());
                    bundle.putInt("uid", Process.myUid());
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    bundle.putString("packageName", appContextManager.getApplicationContext().getPackageName());
                    Bundle bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(appContextManager.getApplicationContext().getContentResolver(), C20152513mS.LIZ, "QueryMetroInfo", appContextManager.getApplicationContext().getPackageName(), bundle);
                    if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call == null) {
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("华为高铁更改信号接收：");
                    sb2.append(C20152213mP.LJIIJ(bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call));
                    C20123313hk.LJI(StringBuilderCache.release(sb2));
                    int i = bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getInt("type");
                    int i2 = bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getInt("enter_time");
                    int i3 = bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getInt("leave_time");
                    int i4 = bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getInt("Scene");
                    int i5 = bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getInt("msg_Id");
                    int i6 = bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getInt("cache_duration");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("华为高铁更改信号 enterType：");
                    sb3.append(i);
                    sb3.append("enteringTime：");
                    sb3.append(i2);
                    sb3.append("leavingTime：");
                    sb3.append(i3);
                    sb3.append("scene:");
                    sb3.append(i4);
                    sb3.append("cache_duration:");
                    sb3.append(i6);
                    sb3.append(" ，msg_id");
                    sb3.append(i5);
                    C20123313hk.LJI(StringBuilderCache.release(sb3));
                    if (i4 == 0) {
                        NetworkDancer.LIZIZ().LJII = false;
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("type", i);
                    bundle2.putInt("enteringTime", i2);
                    bundle2.putInt("leavingTime", i3);
                    NetworkDancer.LIZIZ().LJ(bundle2);
                    if (i4 == 2) {
                        NetworkDancer.LIZIZ().LJII = true;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.pla.hww1", "com_ss_android_ugc_aweme_networkopt_platform_HwWeakNetKit$HwMetroSignalObserver_fork_by_transmit_onChange", "java/lang/Exception", ProfileManager.VERSION);
                    C20123313hk.LIZIZ(e.toString());
                    C20123313hk.LJ(1405);
                }
            }
        });
    }

    public static void LJIILIIL(Context context) throws JSONException {
        if (AppMonitor.INSTANCE.getCurrentActivity() == null) {
            return;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("华为弱网功能系统注册URI：");
            Uri uri = C20152513mS.LIZ;
            sb.append(uri);
            sb.append(" method：");
            sb.append("RegisterWeakSignal");
            sb.append(" hms_cp_bundle_key：");
            sb.append("content://com.huawei.hms.contentprovider/com.huawei.hms.wireless/qoe");
            C20123313hk.LJI(StringBuilderCache.release(sb));
            Bundle bundle = new Bundle();
            bundle.putString("hms_cp_bundle_key", "content://com.huawei.hms.contentprovider/com.huawei.hms.wireless/qoe");
            GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(context.getContentResolver(), uri, "RegisterWeakSignal", context.getPackageName(), bundle);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.pla.hww", "regweanet1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("华为弱网功能注册异常：");
            sb2.append(e.toString());
            C20123313hk.LIZIZ(StringBuilderCache.release(sb2));
            C20123313hk.LJ(1407);
        }
    }

    public static void LJ(ContentResolver contentResolver, Uri uri, ContentObserver contentObserver) {
        CallbackContextCarrier.captureAndSet(contentObserver);
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.TRUE, contentObserver};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-1528408389);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, true, contentObserver);
    }
}
