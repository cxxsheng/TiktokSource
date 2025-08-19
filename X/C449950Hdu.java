package X;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.alliance.IAllianceService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.support.impl.PushNetworkClient;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hdu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449950Hdu extends BaseJson implements InterfaceC449980Hdx {
    public final void LJJ(C450090He8 c450090He8, String str, String str2, JSONObject jSONObject) throws JSONException {
        LJJI(c450090He8, str, str2, jSONObject, null);
    }

    public final void LJJI(C450090He8 c450090He8, final String str, String str2, JSONObject jSONObject, final InterfaceC449970Hdw interfaceC449970Hdw) throws JSONException {
        boolean z;
        JSONObject jSONObject2 = jSONObject;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        ConcurrentHashMap<String, WeakReference<InterfaceC449990Hdy>> businessExtraInfoProviderMap = C0HZ3.LJIJJLI.LJIILL().getBusinessExtraInfoProviderMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[reportSignal]signalName:");
        sb.append(str);
        sb.append(" signalInfo:");
        sb.append(jSONObject2);
        C0HZA.LIZIZ("SignalReporterImpl", StringBuilderCache.release(sb));
        IAllianceService iAllianceService = PushServiceManager.get().getIAllianceService();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("signal$");
        sb2.append(str);
        iAllianceService.startClientAccountRetryTask(StringBuilderCache.release(sb2));
        JSONObject jSONObject3 = new JSONObject();
        if (businessExtraInfoProviderMap != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[reportSignal]businessExtraInfoProviderMap size is ");
            sb3.append(businessExtraInfoProviderMap.size());
            C0HZA.LIZIZ("SignalReporterImpl", StringBuilderCache.release(sb3));
            for (String str3 : businessExtraInfoProviderMap.keySet()) {
                WeakReference<InterfaceC449990Hdy> weakReference = businessExtraInfoProviderMap.get(str3);
                if (weakReference != null) {
                    InterfaceC449990Hdy interfaceC449990Hdy = weakReference.get();
                    if (interfaceC449990Hdy != null) {
                        String strLIZ = interfaceC449990Hdy.LIZ(str);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("[reportSignal]extraInfoString for ");
                        sb4.append(str3);
                        sb4.append(" is ");
                        sb4.append(strLIZ);
                        C0HZA.LJIIIZ("SignalReporterImpl", StringBuilderCache.release(sb4));
                        if (!TextUtils.isEmpty(strLIZ)) {
                            add(jSONObject3, str3, strLIZ);
                        }
                    } else {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("[reportSignal]iBusinessExtraInfoProvider for ");
                        sb5.append(str3);
                        sb5.append(" is null");
                        C0HZA.LJIIIZ("SignalReporterImpl", StringBuilderCache.release(sb5));
                    }
                }
            }
        } else {
            C0HZA.LIZIZ("SignalReporterImpl", "[reportSignal]businessExtraInfoProviderMap is null");
        }
        try {
            JSONObject jSONObject4 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "extra_string");
            Iterator<String> itKeys = jSONObject4.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                add(jSONObject3, next, jSONObject4.get(next).toString());
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.ev.sy.SignalReporterImpl", "reportSignal", "org/json/JSONException", ProfileManager.VERSION);
            C0HZA.LJ("SignalReporterImpl", String.valueOf(e));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        add(jSONObject2, "extra_string", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        if (c450090He8.LIZJ > 0) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("[reportSignal]need frequency control because signalReportInterval is ");
            sb6.append(c450090He8.LIZJ);
            C0HZA.LIZIZ("SignalReporterImpl", StringBuilderCache.release(sb6));
            C0HZB.LIZIZ().getClass();
            LocalSettings localSettingsLIZJ = C0HZB.LIZJ();
            C449080HcV c449080HcVLLIILZL = localSettingsLIZJ.LLIILZL();
            if (c449080HcVLLIILZL == null) {
                C0HZA.LJIIIZ("SignalReporterImpl", "[reportSignal]signalReportHistory is null");
                c449080HcVLLIILZL = new C449080HcV();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this) {
                Map<String, C449960Hdv> map = c449080HcVLLIILZL.LIZ;
                if (map != null) {
                    C449960Hdv c449960Hdv = map.get(str);
                    if (c449960Hdv != null) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("[reportSignal]itemSignalReportHistory:");
                        sb7.append(C0HW1.LIZIZ(c449960Hdv));
                        C0HZA.LIZIZ("SignalReporterImpl", StringBuilderCache.release(sb7));
                        long j = jCurrentTimeMillis - c449960Hdv.LIZIZ;
                        boolean zEquals = TextUtils.equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), c449960Hdv.LIZ);
                        if (j < c450090He8.LIZJ) {
                            z = true;
                        } else {
                            z = false;
                        }
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("[reportSignal]dataIsSame:");
                        sb8.append(zEquals);
                        sb8.append(" timeFrequencyControl:");
                        sb8.append(z);
                        C0HZA.LIZIZ("SignalReporterImpl", StringBuilderCache.release(sb8));
                        if (zEquals && z) {
                            C0HZA.LIZIZ("SignalReporterImpl", "[reportSignal]not report because frequency control");
                            if (interfaceC449970Hdw != null) {
                                interfaceC449970Hdw.LIZ("frequency control", false);
                            }
                            return;
                        }
                    } else {
                        C0HZA.LJIIIZ("SignalReporterImpl", "[reportSignal]itemSignalReportHistory is null");
                    }
                } else {
                    C0HZA.LJIIIZ("SignalReporterImpl", "[reportSignal]signalReportHistory.history is null");
                }
                C0HZA.LIZIZ("SignalReporterImpl", "[reportSignal]not frequency control,write cur data to cache");
                if (c449080HcVLLIILZL.LIZ == null) {
                    c449080HcVLLIILZL.LIZ = new HashMap();
                }
                c449080HcVLLIILZL.LIZ.put(str, new C449960Hdv(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), jCurrentTimeMillis));
                localSettingsLIZJ.LJJJJZI(c449080HcVLLIILZL);
            }
        } else {
            C0HZA.LIZIZ("SignalReporterImpl", "[reportSignal]needn't frequency control because signalReportInterval is 0");
        }
        add(jSONObject2, "client_time", System.currentTimeMillis());
        add(jSONObject2, "trigger_scene", str2);
        final JSONObject jSONObject5 = new JSONObject();
        add(jSONObject5, "signal_name", str);
        add(jSONObject5, "extra_info", jSONObject2);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("[reportSignal]final_signal_data:");
        sb9.append(jSONObject5);
        C0HZA.LIZIZ("SignalReporterImpl", StringBuilderCache.release(sb9));
        if ((c450090He8.LIZIZ & 2) == 2) {
            C0HZA.LIZIZ("SignalReporterImpl", "[reportSignal]report signal by applog");
            C0HZ3.LJIJJLI.LJII().onEventV3("bdpush_client_signal", jSONObject5);
        }
        if ((c450090He8.LIZIZ & 1) == 1) {
            C0HZA.LIZIZ("SignalReporterImpl", "[reportSignal]report signal by http");
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0Hdt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int responseCode;
                    C449950Hdu c449950Hdu = this.d;
                    String str4 = str;
                    JSONObject jSONObject6 = jSONObject5;
                    c449950Hdu.getClass();
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("[reporterSignalByHttp]signalData:");
                    sb10.append(jSONObject6);
                    C0HZA.LIZIZ("SignalReporterImpl", StringBuilderCache.release(sb10));
                    boolean z2 = false;
                    if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                        C0HZA.LJ("SignalReporterImpl", "[reporterSignalByHttp]don't invoke cur method in main thread! ");
                    } else if (jSONObject6 == null) {
                        C0HZA.LJ("SignalReporterImpl", "[reporterSignalByHttp]events is empty,not request! ");
                    } else {
                        Map<String, String> httpCommonParams = PushCommonSupport.getInstance().getPushCommonParamService().getHttpCommonParams();
                        String strLIZ2 = C441060HBd.LIZ("/cloudpush/event_sync/");
                        NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
                        reqContext.addCommonParams = false;
                        String strLIZJ = ToolUtils.LIZJ(strLIZ2, httpCommonParams);
                        try {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(new Pair("event_version", String.valueOf(1)));
                            Iterator<String> itKeys2 = jSONObject6.keys();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                try {
                                    arrayList.add(new Pair(next2, jSONObject6.get(next2).toString()));
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.pus.ev.sy.SignalReporterImpl", "reporterSignalByHttp", "java/lang/Throwable", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                }
                            }
                            JSONObject jSONObject7 = new JSONObject();
                            c449950Hdu.add(jSONObject7, "signal_name", str4);
                            String strPost = PushNetworkClient.getDefault().post(strLIZJ, arrayList, ToolUtils.LIZ(null), reqContext, jSONObject7);
                            if (TextUtils.isEmpty(strPost)) {
                                C0HZA.LJ("SignalReporterImpl", "[reporterSignalByHttp]request failed because server return empty");
                            } else {
                                JSONObject jSONObject8 = new JSONObject(strPost);
                                if (!TextUtils.equals("success", jSONObject8.optString("message"))) {
                                    C0HZA.LJ("SignalReporterImpl", "[reporterSignalByHttp]request failed because server response is not success");
                                } else {
                                    if (TextUtils.equals(str4, "hw_screen_status")) {
                                        boolean zOptBoolean = jSONObject8.optBoolean("server_disable_aw_barrier", false);
                                        C0HZB.LIZIZ().getClass();
                                        C0HZB.LIZJ().LLILL(zOptBoolean);
                                        if (zOptBoolean) {
                                            C0HZ3.LJIJJLI.LJIILL().onHwScreenConfigDisable();
                                        }
                                    }
                                    C0HZA.LIZIZ("SignalReporterImpl", "[reporterSignalByHttp]request success");
                                    z2 = true;
                                }
                            }
                            z2 = false;
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.pus.ev.sy.SignalReporterImpl", "reporterSignalByHttp", "java/lang/Throwable", ProfileManager.VERSION);
                            if (th2 instanceof CommonHttpException) {
                                responseCode = th2.getResponseCode();
                            } else {
                                responseCode = -100;
                            }
                            C0HZA.LJ("SignalReporterImpl", String.format("[reporterSignalByHttp]request failed,errorCode: %s errorMsg: %s", Integer.valueOf(responseCode), th2.getMessage()));
                            z2 = false;
                        }
                    }
                    C449950Hdu c449950Hdu2 = this.d;
                    InterfaceC449970Hdw interfaceC449970Hdw2 = interfaceC449970Hdw;
                    c449950Hdu2.getClass();
                    if (interfaceC449970Hdw2 != null) {
                        interfaceC449970Hdw2.LIZ("reporterSignalByHttp", z2);
                    }
                }
            });
        }
    }
}
