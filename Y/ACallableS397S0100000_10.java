package Y;

import X.C01Z8;
import X.C0HDP;
import X.C0HDX;
import X.C0HDZ;
import X.C0HE1;
import X.C0HE3;
import X.C0I7G;
import X.C0I7H;
import X.C0I7L;
import X.C0I9Q;
import X.C0IBF;
import X.C0ICS;
import X.C0ICZ;
import X.C13Q3;
import X.C1784050wPw;
import X.C1791970wci;
import X.C1CGQ;
import X.C1CGR;
import X.C20118513gy;
import X.C439140H3t;
import X.C439310H4k;
import X.C442650HHg;
import X.C444060HMr;
import X.C454820Hll;
import X.C459680Htb;
import X.C463200HzH;
import X.C463340HzV;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.telephony.CellLocation;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.webkit.WebView;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.aweme.storage.CompatJobService;
import com.aweme.storage.EnlargeCompatJobService;
import com.aweme.storage.EnlargeJobService;
import com.aweme.storage.JobService;
import com.aweme.storage.autoclean.BackgroundCleanProgressOpt;
import com.benchmark.netUtils.BytebenchFaasAPI;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.android.ug.expore.UserEngagementManager;
import com.bytedance.apm.ApmAgent;
import com.bytedance.bdinstall.oaid.Oaid;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.ugc.aweme.ab.EventBusBusinessLogicAB;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.net.NetWorkStateReceiver;
import com.ss.android.ugc.aweme.feed.fakeicon.FakeIconEventReactorWorkStatus;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ACallableS397S0100000_10 implements Callable {
    public final int $t;
    public Object l0;

    public static final Object call$20(ACallableS397S0100000_10 aCallableS397S0100000_10) {
        return PushService.lambda$triggerPushByWidgetUpdate$3((Context) aCallableS397S0100000_10.l0);
    }

    public static final /* synthetic */ Object call$21(ACallableS397S0100000_10 aCallableS397S0100000_10) {
        return ((Function0) aCallableS397S0100000_10.l0).invoke();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            default:
                return null;
        }
    }

    public static final Object call$13(ACallableS397S0100000_10 aCallableS397S0100000_10) {
        ((C0HDZ) aCallableS397S0100000_10.l0).LIZ.invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS397S0100000_10 aCallableS397S0100000_10) {
        ((C0HDX) aCallableS397S0100000_10.l0).LIZ.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0Hk6] */
    public static final Object call$0(ACallableS397S0100000_10 aCallableS397S0100000_10) {
        final C13Q3 c13q3 = (C13Q3) aCallableS397S0100000_10.l0;
        if (c13q3.LIZ.get() != null) {
            TelephonyManager telephonyManager = (TelephonyManager) c13q3.LIZ.get().getSystemService("phone");
            c13q3.LIZIZ = telephonyManager;
            if (telephonyManager != null) {
                if (c13q3.LIZJ == null) {
                    c13q3.LIZJ = new PhoneStateListener() { // from class: X.0Hk6
                        @Override // android.telephony.PhoneStateListener
                        public final void onCellLocationChanged(CellLocation cellLocation) {
                            Object[] objArr = {cellLocation};
                            if (!HeliosOptimize.shouldSkip(100911, this, objArr) && !HeliosOptimize.shouldSkip(100911, this)) {
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/CellLocation;)V");
                                extraInfo.setHashTokenValue(1276353914);
                                extraInfo.psm = 0;
                                heliosApiHook.preInvoke(100911, "com/bytedance/ies/ugc/aweme/network/manager/WeakNetDetectManager$2", "onCellLocationChanged", this, objArr, "void", extraInfo).isIntercept();
                            }
                        }

                        @Override // android.telephony.PhoneStateListener
                        public final void onServiceStateChanged(ServiceState serviceState) {
                            Object[] objArr = {serviceState};
                            if (!HeliosOptimize.shouldSkip(100923, this, objArr) && !HeliosOptimize.shouldSkip(100923, this)) {
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/ServiceState;)V");
                                extraInfo.setHashTokenValue(-665815952);
                                extraInfo.psm = 0;
                                heliosApiHook.preInvoke(100923, "com/bytedance/ies/ugc/aweme/network/manager/WeakNetDetectManager$2", "onServiceStateChanged", this, objArr, "void", extraInfo).isIntercept();
                            }
                        }

                        @Override // android.telephony.PhoneStateListener
                        public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
                            try {
                                String string = signalStrength.toString();
                                String[] strArrSplit = string.split(" ");
                                if (ContextCompat.checkSelfPermission(c13q3.LIZ.get(), "android.permission.READ_PHONE_STATE") != 0) {
                                    return;
                                }
                                if (TelephonyManagerEntry.getNetworkType(c13q3.LIZIZ, TokenCert.with("bpea-net_signal")).intValue() == 13) {
                                    C13Q3.LJIIL = Integer.parseInt(strArrSplit[9]);
                                    return;
                                }
                                if (TelephonyManagerEntry.getNetworkType(c13q3.LIZIZ, TokenCert.with("bpea-net_signal")).intValue() == 20) {
                                    String strSubstring = string.substring(string.indexOf("CellSignalStrengthNr"), string.length() - 1);
                                    String[] strArrSplit2 = strSubstring.substring(strSubstring.indexOf("ssRsrp"), strSubstring.length() - 1).split(" ");
                                    if (strArrSplit2 != null && strArrSplit2.length >= 3) {
                                        C13Q3.LJIIL = Integer.valueOf(strArrSplit2[2]).intValue();
                                        return;
                                    }
                                    return;
                                }
                                if (TelephonyManagerEntry.getNetworkType(c13q3.LIZIZ, TokenCert.with("bpea-net_signal")).intValue() == 0) {
                                    C13Q3.LJIIL = 0;
                                } else {
                                    C13Q3.LJIIL = (signalStrength.getGsmSignalStrength() * 2) - 113;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.n.man.WeakNetDetectManager$2", "osig1str23cha1", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    };
                }
                TelephonyManagerEntry.listen(c13q3.LIZIZ, c13q3.LIZJ, 256, TokenCert.with("bpea-net_signal"));
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object call$10(ACallableS397S0100000_10 aCallableS397S0100000_10) {
        ((ExploreServiceImpl) aCallableS397S0100000_10.l0).getClass();
        CrashlyticsWrapper.log("OppoSeedlingCard", "init configuration");
        int i = UserEngagementManager.LIZ;
        C463200HzH.LIZ.LIZIZ().setServiceCardConfiguration(new C463340HzV());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$17(ACallableS397S0100000_10 aCallableS397S0100000_10) {
        try {
            FutureTask futureTask = (FutureTask) ((Ref.ObjectRef) aCallableS397S0100000_10.l0).element;
            if (futureTask != null) {
                futureTask.run();
                return Unit.INSTANCE;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.spi.VisualSearchService$requestMultiSearchPageData$1$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
            return Unit.INSTANCE;
        }
    }

    public static final Object call$18(ACallableS397S0100000_10 aCallableS397S0100000_10) {
        JSONObject jSONObject = (JSONObject) aCallableS397S0100000_10.l0;
        if (jSONObject != null) {
            try {
                if ("playing".equals(jSONObject.optString("event_key"))) {
                    ApmAgent.trafficStats(jSONObject.optLong("download_size_delta", -1L), jSONObject.optString("live_stream_session_id", ""), "live", "", null, jSONObject);
                    return null;
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.ApmMonitorManager$1", "lambda$onPlayerCreate$0", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static final Object call$19(ACallableS397S0100000_10 aCallableS397S0100000_10) {
        String stringExtra = ((Intent) aCallableS397S0100000_10.l0).getStringExtra("status");
        C439140H3t.LIZ(new ALambdaS105S1000000_7(stringExtra, 98));
        Ensure.ensureNotReachHereWithLogType("xiaoyi_card_error", new RuntimeException("xiaoyistatus"), stringExtra);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS397S0100000_10 aCallableS397S0100000_10) throws Exception {
        if (BackgroundCleanProgressOpt.LIZ()) {
            if (C1CGR.LIZ(((CompatJobService) aCallableS397S0100000_10.l0).getApplication())) {
                C1CGQ.LJIIZILJ((CompatJobService) aCallableS397S0100000_10.l0);
                C1CGQ.LJIILLIIL((CompatJobService) aCallableS397S0100000_10.l0);
                return null;
            }
            return null;
        }
        C1CGQ.LIZLLL((CompatJobService) aCallableS397S0100000_10.l0);
        C1CGQ.LJIIZILJ((CompatJobService) aCallableS397S0100000_10.l0);
        return null;
    }

    public static final Object call$6(ACallableS397S0100000_10 aCallableS397S0100000_10) {
        C444060HMr c444060HMr;
        synchronized (C444060HMr.LIZJ) {
            if (C444060HMr.LIZLLL == null) {
                C444060HMr.LIZLLL = new C444060HMr();
            }
            c444060HMr = C444060HMr.LIZLLL;
        }
        c444060HMr.LIZJ(((EnlargeCompatJobService) aCallableS397S0100000_10.l0).getApplicationContext());
        return null;
    }

    public static final Object call$7(ACallableS397S0100000_10 aCallableS397S0100000_10) {
        C444060HMr c444060HMr;
        synchronized (C444060HMr.LIZJ) {
            if (C444060HMr.LIZLLL == null) {
                C444060HMr.LIZLLL = new C444060HMr();
            }
            c444060HMr = C444060HMr.LIZLLL;
        }
        c444060HMr.LIZJ(((EnlargeJobService) aCallableS397S0100000_10.l0).getApplicationContext());
        return null;
    }

    public static final Object call$8(ACallableS397S0100000_10 aCallableS397S0100000_10) throws Exception {
        if (BackgroundCleanProgressOpt.LIZ()) {
            if (C1CGR.LIZ((JobService) aCallableS397S0100000_10.l0)) {
                C1CGQ.LJIILLIIL((JobService) aCallableS397S0100000_10.l0);
                return null;
            }
            return null;
        }
        C1CGQ.LIZLLL((JobService) aCallableS397S0100000_10.l0);
        return null;
    }

    public static final Object call$15(ACallableS397S0100000_10 aCallableS397S0100000_10) {
        Integer firstInstallTime = C01Z8.LIZIZ.LIZ.getFirstInstallTime();
        if (firstInstallTime.intValue() > 0) {
            SettingsManager.getInstance().unregisterConfigurationCallbacks((C0I7L) aCallableS397S0100000_10.l0);
            if (firstInstallTime.intValue() > 1659693600) {
                C0I7H c0i7h = ((C0I7L) aCallableS397S0100000_10.l0).a;
                c0i7h.LIZIZ(new FakeIconEventReactorWorkStatus(c0i7h));
                C454820Hll.LIZ.LIZJ();
            } else {
                ((C0I7L) aCallableS397S0100000_10.l0).a.LIZIZ(new C0I7G());
                ((C0I7L) aCallableS397S0100000_10.l0).a.stopTimer();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS397S0100000_10 aCallableS397S0100000_10) {
        NetWorkStateReceiver netWorkStateReceiver = (NetWorkStateReceiver) aCallableS397S0100000_10.l0;
        netWorkStateReceiver.getClass();
        NetworkStateManager.getInstance().LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) AppContextManager.INSTANCE.getApplicationContext().getSystemService("connectivity")));
        NetworkUtils.NetworkType networkType = NetworkStateManager.getInstance().getNetworkType();
        if (networkType != netWorkStateReceiver.LIZ) {
            C20118513gy.LIZJ();
        }
        if (netWorkStateReceiver.LIZ != NetworkUtils.NetworkType.UNKNOWN) {
            NetWorkStateReceiver.LIZJ = true;
        }
        netWorkStateReceiver.LIZ = networkType;
        if (((Boolean) EventBusBusinessLogicAB.LIZIZ.getValue()).booleanValue()) {
            if (netWorkStateReceiver.LIZIZ && NetWorkStateReceiver.LIZJ) {
                EventBusWrapper.post(new C459680Htb());
                return null;
            }
            EventBusWrapper.post(new C459680Htb());
            return null;
        }
        return null;
    }

    public static final Object call$22(ACallableS397S0100000_10 aCallableS397S0100000_10) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        WebView webView = (WebView) aCallableS397S0100000_10.l0;
        eventMapBuilder.appendParam("url", webView.getUrl());
        eventMapBuilder.appendParam("container", webView.getClass().getCanonicalName());
        eventMapBuilder.appendParam("page", webView.getContext().getClass().getCanonicalName());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("security_loadurl_no_scene", eventMapBuilder.builder(), "com.bytedance.ies.security.processor.ValidVerifyChain", "com.bytedance.ies.security.processor.ValidVerifyChain$reportIllegalState$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS397S0100000_10 r12) {
        /*
            java.lang.Object r9 = r12.l0
            android.content.Context r9 = (android.content.Context) r9
            com.bytedance.common.utility.NetworkUtils$NetworkType r1 = com.bytedance.common.utility.NetworkUtils.getNetworkType(r9)
            com.bytedance.common.utility.NetworkUtils$NetworkType r0 = com.bytedance.common.utility.NetworkUtils.NetworkType.WIFI
            if (r1 != r0) goto L8d
            r1 = 102608(0x190d0, float:1.43784E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9)
            r3 = 0
            java.lang.String r4 = "android.permission.ACCESS_WIFI_STATE"
            if (r0 != 0) goto L67
            r0 = 1
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r3] = r4
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9, r10)
            if (r0 != 0) goto L67
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r12.<init>(r3, r0)
            r2 = 2041750640(0x79b2a470, float:1.159455E35)
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r0 = "auto_cert_"
            java.lang.String r0 = r0.concat(r1)
            r12.proxyCallerToken = r0
            r12.setHashTokenValue(r2)
            r12.psm = r3
            r6 = 102608(0x190d0, float:1.43784E-40)
            java.lang.String r7 = "android/content/Context"
            java.lang.String r8 = "checkSelfPermission"
            java.lang.String r11 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L67
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L60:
            if (r0 == 0) goto L6c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            return r0
        L67:
            int r0 = r9.checkSelfPermission(r4)
            goto L60
        L6c:
            android.content.Context r1 = r9.getApplicationContext()
            java.lang.String r0 = "wifi"
            java.lang.Object r1 = r1.getSystemService(r0)
            android.net.wifi.WifiManager r1 = (android.net.wifi.WifiManager) r1
            if (r1 == 0) goto L8d
            java.lang.String r0 = "bpea-net_signal"
            com.bytedance.bpea.cert.token.TokenCert r0 = com.bytedance.bpea.cert.token.TokenCert.with(r0)
            android.net.wifi.WifiInfo r0 = com.bytedance.bpea.entry.api.device.info.WifiManagerEntry.getConnectionInfo(r1, r0)
            if (r0 == 0) goto L8d
            int r0 = r0.getRssi()
            X.C13Q3.LJIILIIL = r0
        L8d:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS397S0100000_10.call$1(Y.ACallableS397S0100000_10):java.lang.Object");
    }

    public static final Object call$11(ACallableS397S0100000_10 aCallableS397S0100000_10) {
        Oaid oaid = (Oaid) aCallableS397S0100000_10.l0;
        oaid.getClass();
        C0I9Q.LIZ("Oaid#initOaid");
        if (C0IBF.LIZIZ <= 0) {
            C0IBF.LIZIZ = System.currentTimeMillis();
        }
        try {
            C0I9Q.LIZ("Oaid#initOaid exec");
            C0ICS c0icsLIZ = C0ICS.LIZ(oaid.LIZIZ.LIZ.getString("oaid", ""));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Oaid#initOaid fetch=");
            sb.append(c0icsLIZ);
            C0I9Q.LIZ(StringBuilderCache.release(sb));
            if (c0icsLIZ != null) {
                oaid.LJII = c0icsLIZ;
            }
            if (C0IBF.LIZJ <= 0) {
                C0IBF.LIZJ = System.currentTimeMillis();
            }
            C0ICS c0icsLIZ2 = oaid.LIZ(oaid.LIZLLL, c0icsLIZ);
            if (C0IBF.LIZLLL <= 0) {
                C0IBF.LIZLLL = System.currentTimeMillis();
            }
            if (c0icsLIZ2 != null) {
                oaid.LIZIZ.LIZ.edit().putString("oaid", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c0icsLIZ2.LIZIZ())).apply();
                oaid.LJII = c0icsLIZ2;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Oaid#initOaid oaidModel=");
            sb2.append(c0icsLIZ2);
            C0I9Q.LIZ(StringBuilderCache.release(sb2));
            return c0icsLIZ2;
        } finally {
            if (C0IBF.LJ <= 0) {
                C0IBF.LJ = System.currentTimeMillis();
            }
            oaid.LJFF = new C0ICZ(oaid);
            oaid.LJFF();
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [X.0H4k] */
    public static final Object call$12(ACallableS397S0100000_10 aCallableS397S0100000_10) {
        boolean z;
        Object objCreateFailure;
        C439310H4k c439310H4k = C0HDP.LIZ;
        final Context applicationContext = ((BulletCardView) aCallableS397S0100000_10.l0).getContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        C0HE3 c0he3 = ((BulletCardView) aCallableS397S0100000_10.l0).screenCaptureListener;
        if (c0he3 != null) {
            if (!C0HDP.LIZJ.get()) {
                if (C0HDP.LIZ == null) {
                    final Uri INTERNAL_CONTENT_URI = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
                    Intrinsics.checkNotNullExpressionValue(INTERNAL_CONTENT_URI, "INTERNAL_CONTENT_URI");
                    C0HDP.LIZ = new C0HE1(INTERNAL_CONTENT_URI, applicationContext) { // from class: X.0H4k
                        public AsyncContext _async_context;

                        public static int LJ(Cursor cursor, String str) {
                            if (HeliosOptimize.shouldSkip(104503, cursor)) {
                                return cursor.getColumnIndex(str);
                            }
                            Object[] objArr = {str};
                            if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                                return cursor.getColumnIndex(str);
                            }
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                            extraInfo.setHashTokenValue(1747351819);
                            extraInfo.psm = 0;
                            Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                            if (resultPreInvoke.isIntercept()) {
                                heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                                return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                            }
                            int columnIndex = cursor.getColumnIndex(str);
                            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                            return columnIndex;
                        }

                        @Override // X.C0HE1
                        public final void LIZLLL() {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                LJFF();
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }

                        public final void LJFF() throws Throwable {
                            this.LIZJ = System.currentTimeMillis();
                            BulletLogger bulletLogger = BulletLogger.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onUserCaptureScreen InternalScreenCaptureObserver.onChange, timestamp=");
                            sb.append(this.LIZJ);
                            bulletLogger.printTridentLog(StringBuilderCache.release(sb), null, LogLevel.I, "", "", "", "");
                            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.LIZIZ.getContentResolver(), this.LIZ, new String[]{"_data", "date_added"}, null, null, "date_modified desc");
                            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                                Throwable th = null;
                                try {
                                    int count = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount();
                                    if (this.LIZLLL >= count) {
                                        this.LIZLLL = count;
                                    } else {
                                        this.LIZLLL = count;
                                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                                            int iLJ = LJ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "date_added");
                                            int iLJ2 = LJ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_data");
                                            long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(iLJ);
                                            String relativePath = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(iLJ2);
                                            Intrinsics.checkNotNullExpressionValue(relativePath, "relativePath");
                                            LIZJ(j, relativePath);
                                        }
                                    }
                                    CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                                } catch (Throwable th2) {
                                    try {
                                        CatcherTrace.reportThrowable(th2, "c.b.ie.bul.ui.com.ut.int130", "com_bytedance_ies_bullet_ui_common_utils_InternalScreenCaptureObserver_fork_by_transmit_onChange", "java/lang/Throwable", ProfileManager.VERSION);
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                    try {
                                        throw th2;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        th = th2;
                                        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, th);
                                        throw th;
                                    }
                                }
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(INTERNAL_CONTENT_URI, applicationContext);
                            Intrinsics.checkNotNullParameter(INTERNAL_CONTENT_URI, "uri");
                            Intrinsics.checkNotNullParameter(applicationContext, "appContext");
                        }
                    };
                }
                if (C0HDP.LIZIZ == null) {
                    Uri EXTERNAL_CONTENT_URI = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "EXTERNAL_CONTENT_URI");
                    C0HDP.LIZIZ = new C0HE1(EXTERNAL_CONTENT_URI, applicationContext);
                }
                if (Build.VERSION.SDK_INT > 28) {
                    z = true;
                } else {
                    z = false;
                }
                try {
                    ContentResolver contentResolver = applicationContext.getContentResolver();
                    Uri uri = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
                    C439310H4k c439310H4k2 = C0HDP.LIZ;
                    C0HE1 c0he1 = null;
                    if (c439310H4k2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("internalObserver");
                        c439310H4k2 = null;
                    }
                    C0HDP.LIZ(contentResolver, uri, z, c439310H4k2);
                    ContentResolver contentResolver2 = applicationContext.getContentResolver();
                    Uri uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    C0HE1 c0he12 = C0HDP.LIZIZ;
                    if (c0he12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("externalObserver");
                    } else {
                        c0he1 = c0he12;
                    }
                    C0HDP.LIZ(contentResolver2, uri2, z, c0he1);
                    objCreateFailure = Unit.INSTANCE;
                    kotlin.Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.ui.com.ut.scr18", "regscrcapobs1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    kotlin.Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
                }
                C0HDP.LIZJ.set(true);
            }
            Iterator<WeakReference<C0HE3>> it = C0HDP.LIZLLL.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().get(), c0he3)) {
                        break;
                    }
                } else {
                    C0HDP.LIZLLL.add(new WeakReference<>(c0he3));
                    break;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS397S0100000_10 aCallableS397S0100000_10) throws IOException {
        BytebenchFaasAPI bytebenchFaasAPI = (BytebenchFaasAPI) RetrofitUtils.getSsRetrofit("https://63q4n15j.fn.bytedance.net").create(BytebenchFaasAPI.class);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aCallableS397S0100000_10.l0);
        SsResponse<TypedInput> ssResponseExecute = bytebenchFaasAPI.reportResult(C1791970wci.LIZIZ().LIZ(), RequestBody.create(MediaType.parse("application/json"), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)).execute();
        try {
            byte[] bArr = new byte[4096];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            InputStream inputStreamIn = ssResponseExecute.body().in();
            while (true) {
                int i = inputStreamIn.read(bArr, 0, 4096);
                if (i <= 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
            JSONObject jSONObject = new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            int iOptInt = jSONObject.optInt("status_code");
            String strOptString = jSONObject.optString("message");
            if (iOptInt != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportResultFromAPI failed: ");
                sb.append(iOptInt);
                sb.append("  ");
                sb.append(strOptString);
                StringBuilderCache.release(sb);
                C1784050wPw.LIZIZ("BytebenchV2");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            C1784050wPw.LIZIZ("BytebenchV2");
            return null;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static final Object call$9(ACallableS397S0100000_10 aCallableS397S0100000_10) throws IOException {
        if (!((File) aCallableS397S0100000_10.l0).exists()) {
            ((File) aCallableS397S0100000_10.l0).createNewFile();
            InputStream inputStreamOpen = C442650HHg.LIZ().getApplicationContext().getAssets().open("audio_metrics_v1.3.model");
            Throwable th = null;
            try {
                FileOutputStream fileOutputStream = new FileOutputStream((File) aCallableS397S0100000_10.l0);
                try {
                    byte[] bArr = new byte[1024];
                    for (int i = inputStreamOpen.read(bArr); i != -1; i = inputStreamOpen.read(bArr)) {
                        fileOutputStream.write(bArr, 0, i);
                    }
                    fileOutputStream.flush();
                    CloseableKt.closeFinally(fileOutputStream, null);
                    CloseableKt.closeFinally(inputStreamOpen, null);
                } finally {
                    th = th;
                }
            } finally {
            }
        }
        ALogger.d("AudioSamiDiagnosisImpl", "createLiveStream: file.exists(): " + ((File) aCallableS397S0100000_10.l0).exists() + "file size: " + ((File) aCallableS397S0100000_10.l0).length());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$16(Y.ACallableS397S0100000_10 r14) throws java.security.NoSuchAlgorithmException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS397S0100000_10.call$16(Y.ACallableS397S0100000_10):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0008 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$4(Y.ACallableS397S0100000_10 r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS397S0100000_10.call$4(Y.ACallableS397S0100000_10):java.lang.Object");
    }

    public ACallableS397S0100000_10(Function0 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public ACallableS397S0100000_10(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACallableS397S0100000_10(JSONObject jSONObject, int i) {
        this.$t = i;
        if (3 - i != 0) {
            this.l0 = jSONObject;
        } else {
            this.l0 = jSONObject;
        }
    }
}
