package X;

import O.O;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.alliance.base.component.BaseProvider;
import com.bytedance.alliance.bean.PassData;
import com.bytedance.alliance.bean.WakeUpLog;
import com.bytedance.alliance.bean.WakeupComponentType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.common.push.interfaze.IPushCommonConfiguration;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.alliance.partner.MdService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: X.0HWI, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HWI extends BaseJson implements C0HWF, C0HWG {
    public volatile boolean a;
    public volatile boolean b;
    public volatile Context c;
    public Map<String, C0HWE> d;
    public final C0HWB e = new BroadcastReceiver(this) { // from class: X.0HWB
        public final C0HWG LIZ;
        public AsyncContext _async_context;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        {
            this.LIZ = this;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final void LIZ(Intent intent) {
            C0HWE c0hwe;
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            if (this.LIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceive: CrossAppBroadCastReceiver:");
                sb.append(this);
                C0HZA.LIZIZ("CrossAppBroadCastReceiver", StringBuilderCache.release(sb));
                C0HWI c0hwi = (C0HWI) this.LIZ;
                c0hwi.getClass();
                if (intent != null) {
                    String stringExtra = intent.getStringExtra("package");
                    String stringExtra2 = intent.getStringExtra("method");
                    String stringExtra3 = intent.getStringExtra("session_id");
                    String stringExtra4 = intent.getStringExtra("callback_action");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("originPackage:");
                    sb2.append(stringExtra);
                    sb2.append(" method:");
                    sb2.append(stringExtra2);
                    sb2.append(" sessionId:");
                    sb2.append(stringExtra3);
                    sb2.append(" callBackAction:");
                    sb2.append(stringExtra4);
                    String strRelease = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[onMethodCall]");
                    sb3.append(strRelease);
                    C0HZA.LIZIZ("CrossAppService", StringBuilderCache.release(sb3));
                    if (TextUtils.isEmpty(stringExtra2)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("error in com.bytedance.alliance.services.impl.CrossAppService.onMethodCall because method is null,");
                        sb4.append(strRelease);
                        String strRelease2 = StringBuilderCache.release(sb4);
                        Boolean bool = C441590HDe.LIZ;
                        if (bool != null && !bool.booleanValue()) {
                            return;
                        }
                        try {
                            EnsureManager.ensureNotReachHere(strRelease2);
                            C441590HDe.LIZ = Boolean.TRUE;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.pus.h.EnsureExceptionHelper", "ensnot1rea5her", "java/lang/Throwable", ProfileManager.VERSION);
                            C441590HDe.LIZ = Boolean.FALSE;
                            return;
                        }
                    }
                    stringExtra2.getClass();
                    switch (stringExtra2.hashCode()) {
                        case -2119987191:
                            if (stringExtra2.equals("onReceiveMdInfo")) {
                                Bundle extras = intent.getExtras();
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("[onMethodCall]receive md info:");
                                sb5.append(extras);
                                C0HZA.LIZIZ("CrossAppService", StringBuilderCache.release(sb5));
                                if (extras != null) {
                                    String string = extras.getString("md5");
                                    if (string != null && string.equals(DigestUtils.md5Hex("com.bytedance.push.alliance"))) {
                                        PassData passData = new PassData(extras);
                                        WakeUpLog wakeUpLog = new WakeUpLog();
                                        wakeUpLog.b = passData.i;
                                        wakeUpLog.c = passData.j;
                                        wakeUpLog.a = "md_service";
                                        wakeUpLog.d = extras.getString("session_id_for_md_service");
                                        wakeUpLog.e = MdService.class.getName();
                                        JSONObject jSONObject = new JSONObject();
                                        try {
                                            jSONObject.put("extra_on_receive_timestamp", System.currentTimeMillis());
                                            jSONObject.put("initiative_alliance_sdk_version_name", passData.e);
                                            jSONObject.put("initiative_alliance_sdk_version_code", passData.d);
                                        } catch (Throwable th2) {
                                            CatcherTrace.reportThrowable(th2, "c.b.all.ser.im.CrossAppService", "onMethodCall", "java/lang/Throwable", ProfileManager.VERSION);
                                        }
                                        ((C446540HWf) C443700HLh.LIZ.LJIILIIL()).LJIILIIL(c0hwi.c.getApplicationContext(), passData, wakeUpLog, BaseProvider.getAndSetFirstProcess(), jSONObject, WakeupComponentType.RECEIVER);
                                        break;
                                    } else {
                                        C0HTH.LIZIZ("CrossAppService", "[onMethodCall]md5 check not pass");
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1142183720:
                            if (stringExtra2.equals("isAliveCallback") && (c0hwe = (C0HWE) ((ConcurrentHashMap) c0hwi.d).remove(stringExtra3)) != null) {
                                c0hwe.LIZ();
                                break;
                            }
                            break;
                        case 2054309315:
                            if (stringExtra2.equals("isAlive")) {
                                c0hwi.LJJ(stringExtra3, stringExtra, stringExtra4, "isAliveCallback", null, null);
                                break;
                            }
                            break;
                    }
                }
            }
        }
    };
    public long f;
    public String g;
    public IntentFilter h;

    public final Context LJJI() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    this.c = C0HAY.LIZ;
                }
            }
        }
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [X.0HWD] */
    public final boolean LJJIII(String str, String str2) {
        String strRelease;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final boolean[] zArr = {false};
        ?? r15 = new C0HWE() { // from class: X.0HWD
            @Override // X.C0HWE
            public final void LIZ() {
                C0HZA.LIZIZ("CrossAppService", "receive callback, partner is alive");
                zArr[0] = true;
                countDownLatch.countDown();
            }
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJJI().getPackageName());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(System.currentTimeMillis());
        String strRelease2 = StringBuilderCache.release(sb);
        if (!TextUtils.equals("master", str2) && !TextUtils.isEmpty(str2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(".");
            sb2.append(str2);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append(".action.cross.app");
        sb3.append(strRelease);
        LJJ(strRelease2, str, StringBuilderCache.release(sb3), "isAlive", null, r15);
        try {
            if (this.f == 0) {
                this.f = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZLLL(LJJI()).LIZIZ();
            }
            countDownLatch.await(this.f, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.all.ser.im.CrossAppService", "partnerIsAlive", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ((ConcurrentHashMap) this.d).remove(strRelease2);
        return zArr[0];
    }

    public final void LJJII(final Context context, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on CrossAppService init,allowOptAnr:");
        sb.append(z);
        C0HZA.LIZIZ("CrossAppService", StringBuilderCache.release(sb));
        this.c = context;
        if (!this.a) {
            synchronized (this) {
                if (!this.a) {
                    this.a = true;
                    this.d = new ConcurrentHashMap();
                    this.h = new IntentFilter();
                    if (ToolUtils.LJJIFFI(context)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(context.getPackageName());
                        sb2.append(".action.cross.app");
                        this.g = StringBuilderCache.release(sb2);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(context.getPackageName());
                        sb3.append(".action.cross.app");
                        sb3.append(".");
                        sb3.append(ToolUtils.LJIIJ(context));
                        this.g = StringBuilderCache.release(sb3);
                    }
                    this.h.addAction(this.g);
                    if (!z) {
                        try {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("registerReceiver:");
                            sb4.append(this.g);
                            C0HZA.LIZIZ("CrossAppService", StringBuilderCache.release(sb4));
                            PushCommonSupport.getInstance().getIPushCommonConfiguration().registerReceiver(context, this.e, this.h);
                            this.b = true;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.CrossAppService", "in", "java/lang/Throwable", ProfileManager.VERSION);
                            C0HZA.LJFF("CrossAppService", "error when registerReceiver ", th);
                        }
                    } else if (PushCommonSupport.getInstance().getPushConfigurationService().keepOldInitTimeCostV2()) {
                        C0HD7.LIZ(new Runnable() { // from class: X.0HWJ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    C0HZA.LIZIZ("CrossAppService", O.C("registerReceiver:", this.b.g));
                                    IPushCommonConfiguration iPushCommonConfiguration = PushCommonSupport.getInstance().getIPushCommonConfiguration();
                                    Context context2 = context;
                                    C0HWI c0hwi = this.b;
                                    iPushCommonConfiguration.registerReceiver(context2, c0hwi.e, c0hwi.h);
                                    this.b.b = true;
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.all.ser.im.CrossAppService$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    C0HZA.LJFF("CrossAppService", "error when registerReceiver ", th2);
                                }
                            }
                        });
                    } else {
                        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HWK
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    C0HZA.LIZIZ("CrossAppService", O.C("registerReceiver:", this.b.g));
                                    IPushCommonConfiguration iPushCommonConfiguration = PushCommonSupport.getInstance().getIPushCommonConfiguration();
                                    Context context2 = context;
                                    C0HWI c0hwi = this.b;
                                    iPushCommonConfiguration.registerReceiver(context2, c0hwi.e, c0hwi.h);
                                    this.b.b = true;
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.all.ser.im.CrossAppService$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    C0HZA.LJFF("CrossAppService", "error when registerReceiver ", th2);
                                }
                            }
                        });
                    }
                }
            }
            return;
        }
        if (!this.b && !z) {
            try {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("force registerReceiver:");
                sb5.append(this.g);
                C0HZA.LIZIZ("CrossAppService", StringBuilderCache.release(sb5));
                PushCommonSupport.getInstance().getIPushCommonConfiguration().registerReceiver(context, this.e, this.h);
                this.b = true;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.all.ser.im.CrossAppService", "in", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJFF("CrossAppService", "error when registerReceiver ", th2);
            }
        }
    }

    public final void LJJ(String str, String str2, String str3, String str4, Intent intent, C0HWD c0hwd) {
        if (intent == null) {
            intent = new Intent();
        }
        intent.setComponent(null);
        intent.setAction(str3);
        intent.putExtra("method", str4);
        intent.putExtra("callback_action", this.g);
        intent.putExtra("package", LJJI().getPackageName());
        intent.putExtra("session_id", str);
        if (c0hwd != null) {
            ((ConcurrentHashMap) this.d).put(str, c0hwd);
        }
        if (!TextUtils.isEmpty(null)) {
            intent.putExtra("params", (String) null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[callTargetMethod]targetApp:");
        sb.append(str2);
        sb.append(" action:");
        sb.append(str3);
        sb.append(" method:");
        sb.append(str4);
        sb.append(" params:");
        sb.append((String) null);
        sb.append(" sessionId :");
        sb.append(str);
        C0HZA.LIZIZ("CrossAppService", StringBuilderCache.release(sb));
        LJJI().sendBroadcast(intent);
    }
}
