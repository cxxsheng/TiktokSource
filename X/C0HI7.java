package X;

import O.O;
import android.app.NotificationChannel;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.third.PushChannelHelper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HI7, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HI7 extends BaseJson implements InterfaceC447840HaV {
    public volatile C0HIB a;

    public C0HI7() {
        C447790HaQ c447790HaQ = C447790HaQ.LJJJJIZL;
        if (!c447790HaQ.LJJIL) {
            C0HIE.LIZ = c447790HaQ.LJIJ;
            this.a = (C0HIB) C0HKM.LIZ(C0HIB.class);
        }
    }

    @Override // X.InterfaceC447840HaV
    public final void LJIJJLI() {
        WeakHandler weakHandler = C441280HBz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Push switcher monitor：");
        sb.append("the out-app switcher upload success");
        C0HZA.LJI("Monitor", StringBuilderCache.release(sb));
        C441280HBz.LIZ(0, null);
    }

    @Override // X.InterfaceC447840HaV
    public final void LJIIJJI() {
        if (C0HI8.LIZJ.compareAndSet(false, true)) {
            if (QmiHandler.hasMessages2(C0HI8.LIZ(), 2)) {
                QmiHandler.removeMessages2(C0HI8.LIZ(), 2);
            }
            C0HI8.LIZIZ(0, ToolUtils.LJFF() - C0HI8.LIZLLL);
        }
    }

    public final C0HIB LJJ() {
        if (this.a == null && C447790HaQ.LJJJJIZL.LJJIL) {
            synchronized (this) {
                if (this.a == null) {
                    this.a = (C0HIB) C0HKM.LIZ(C0HIB.class);
                }
            }
        }
        return this.a;
    }

    @Override // X.InterfaceC447840HaV
    public final void init() {
        if (ToolUtils.LJJIFFI(C0HAY.LIZ)) {
            C0HI8.LIZLLL = ToolUtils.LJFF();
            C0HI8.LIZ().sendEmptyMessageDelayed(2, C447790HaQ.LJJJJIZL.LJJI);
        }
        if (!C447790HaQ.LJJJJIZL.LJJIL && LJJ() != null) {
            LJJ().LJJLI();
        }
    }

    @Override // X.InterfaceC447840HaV
    public final void LJII() throws JSONException {
        WeakHandler weakHandler = C441280HBz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Push Sender Monitor: ");
        sb.append("update sender success");
        C0HZA.LJI("Monitor", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", 0);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.mon.SenderMonitor", "sendUpdateSenderResultToMonitor", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C0HIE.LIZJ("push_monitor_update_sender", jSONObject, null, null);
        if (LJJ() != null) {
            LJJ().LJLJJI();
        }
    }

    @Override // X.InterfaceC447840HaV
    public final void LJIILIIL(final long j) {
        if (j > 0 && ToolUtils.LJJIFFI(C447790HaQ.LJJJJIZL.LIZ)) {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HI6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String str;
                    boolean z;
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject.put("time_cost", j);
                        if (C0HI4.LJIIIIZZ()) {
                            str = "harmony";
                        } else {
                            str = "android";
                        }
                        jSONObject2.put("os_detail_type", str);
                        jSONObject2.put("rom", C0HI4.LIZJ);
                        jSONObject2.put("process", ToolUtils.LJIIJ(C447790HaQ.LJJJJIZL.LIZ));
                        if (!PushCommonSupport.getInstance().getPushConfigurationService().keepOldInitTimeCost()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        jSONObject2.put("opt_init_time_cost", z);
                        String strLIZ = C0HI4.LIZ();
                        if (!TextUtils.isEmpty(strLIZ)) {
                            jSONObject2.put("extra_rom_version", strLIZ);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.pus.mon.MonitorImpl$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    C0HIE.LIZJ("push_init_event", jSONObject2, jSONObject, null);
                }
            });
        }
    }

    @Override // X.InterfaceC447840HaV
    public final void LJIILLIIL(final NotificationChannel notificationChannel) {
        if (Build.VERSION.SDK_INT >= 26) {
            final StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HID
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("channel_id", notificationChannel.getId());
                        jSONObject.put("channel_name", notificationChannel.getName());
                        jSONObject.put("importance", notificationChannel.getImportance());
                        JSONArray jSONArray = new JSONArray();
                        int i = 0;
                        for (StackTraceElement stackTraceElement : stackTrace) {
                            if (i >= 5) {
                                JSONObject jSONObject2 = new JSONObject();
                                this.c.add(jSONObject2, AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, stackTraceElement.getClassName());
                                this.c.add(jSONObject2, "file_name", stackTraceElement.getFileName());
                                this.c.add(jSONObject2, "method_name", stackTraceElement.getMethodName());
                                this.c.add(jSONObject2, "line_number", stackTraceElement.getLineNumber());
                                jSONArray.put(jSONObject2);
                            } else {
                                i++;
                            }
                        }
                        jSONObject.put("stack_trace", jSONArray);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.pus.mon.MonitorImpl$2", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    C0HZ3.LJIJJLI.LJIIIIZZ().monitorEvent("create_notification_channel_event", jSONObject, null, null);
                }
            });
        }
    }

    @Override // X.InterfaceC447840HaV
    public final void LJIIIIZZ(String str) throws JSONException {
        WeakHandler weakHandler = C441280HBz.LIZIZ;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("eventType", "handle_pass_through_msg");
            jSONObject.put("eventDesc", str);
            C0HIE.LIZJ("push_monitor_common_event", jSONObject, null, null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.mon.SenderMonitor", "moe", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC447840HaV
    public final void LJIIZILJ(int i) {
        Map<Integer, Boolean> map = C441280HBz.LIZJ;
        synchronized (map) {
            if (((Boolean) ((ConcurrentHashMap) map).get(Integer.valueOf(i))) == null) {
                ((ConcurrentHashMap) map).put(Integer.valueOf(i), Boolean.TRUE);
                WeakHandler weakHandler = C441280HBz.LIZIZ;
                weakHandler.sendMessageDelayed(weakHandler.obtainMessage(1001, Integer.valueOf(i)), TimeUnit.MINUTES.toMillis(1L));
            }
        }
        if (LJJ() != null) {
            LJJ().LJJIJIL();
        }
    }

    @Override // X.InterfaceC447840HaV
    public final void LJIILL(int i) throws JSONException {
        Map<Integer, Boolean> map = C441280HBz.LIZJ;
        synchronized (map) {
            Boolean bool = (Boolean) ((ConcurrentHashMap) map).get(Integer.valueOf(i));
            if (bool != null && bool.booleanValue()) {
                ((ConcurrentHashMap) map).put(Integer.valueOf(i), Boolean.FALSE);
                QmiHandler.removeMessages2(C441280HBz.LIZIZ, 1001, Integer.valueOf(i));
                PushChannelHelper.LJIIJJI(C0HAY.LIZ).LJFF(i);
                C0HZA.LJI("Monitor", "Push Sender Monitor: " + i + " register success");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("status", 0);
                    jSONObject.put("pushType", i);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.pus.mon.SenderMonitor", "doRegisterPushSuccess", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                C0HIE.LIZJ("push_monitor_register_result", jSONObject, null, null);
            }
        }
        if (LJJ() != null) {
            LJJ().LJJJJZI();
        }
    }

    @Override // X.InterfaceC447840HaV
    public final void LIZJ(int i, boolean z) {
        WeakHandler weakHandler = C441280HBz.LIZIZ;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("compliance", z);
            jSONObject.put(MiPushCommandMessage.KEY_REASON, i);
            C0HIE.LIZJ("push_monitor_harmony_os4_compliance", jSONObject, null, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.mon.SenderMonitor", "monitorHarmonyOs4Compliance", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC447840HaV
    public final void LJIL(int i, int i2) throws JSONException {
        WeakHandler weakHandler = C441280HBz.LIZIZ;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i2);
            jSONObject.put("pushType", i);
            C0HIE.LIZJ("push_monitor_decrypt_result", jSONObject, null, null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.mon.SenderMonitor", "monitorDecryptResult", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC447840HaV
    public final void LIZIZ(int i, String str) throws JSONException {
        String str2;
        WeakHandler weakHandler = C441280HBz.LIZIZ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("log", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.mon.SenderMonitor", "markOuterSwitchUploadFailed", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (i != 301) {
            if (i != 302) {
                if (i != 304) {
                    str2 = "";
                } else {
                    str2 = "Server return empty response";
                }
            } else {
                str2 = "Server return not success";
            }
        } else {
            str2 = "network error";
        }
        C441280HBz.LIZ(i, jSONObject);
        C0HZA.LJ("Monitor", "Push switcher monitor：upload error，reason: ".concat(str2));
    }

    @Override // X.InterfaceC447840HaV
    public final void LJFF(String str, boolean z) throws JSONException {
        WeakHandler weakHandler = C441280HBz.LIZIZ;
        if (z) {
            C0HZA.LJI("Monitor", "Push Sender Monitor: get sender success");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", 107);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.mon.SenderMonitor", "monitorRegisterSenderResult", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("sender", str);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.pus.mon.SenderMonitor", "monitorRegisterSenderResult", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        C0HIE.LIZJ("push_monitor_register_result", jSONObject, null, jSONObject2);
        C0HZA.LJ("Monitor", "Push Sender Monitor: This device does not support the sender/channel delivered by the server");
    }

    @Override // X.InterfaceC447840HaV
    public final void LJIJ(int i, int i2, String str, String str2) throws JSONException {
        Map<Integer, Boolean> map = C441280HBz.LIZJ;
        synchronized (map) {
            Boolean bool = (Boolean) ((ConcurrentHashMap) map).get(Integer.valueOf(i));
            if (bool != null && bool.booleanValue()) {
                ((ConcurrentHashMap) map).put(Integer.valueOf(i), Boolean.FALSE);
                QmiHandler.removeMessages2(C441280HBz.LIZIZ, 1001, Integer.valueOf(i));
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("pushType", i);
                    jSONObject.put("status", i2);
                    jSONObject.put("3rd_code", str);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.pus.mon.SenderMonitor", "doRegisterPushFailed", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("msg", str2);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.pus.mon.SenderMonitor", "doRegisterPushFailed", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                C0HZA.LJ("Monitor", PushChannelHelper.LJIIJJI(C0HAY.LIZ).LJFF(i) + " register failed，reason: " + str2);
                C0HIE.LIZJ("push_monitor_register_result", jSONObject, null, jSONObject2);
            }
        }
        if (LJJ() != null) {
            C0HIB c0hibLJJ = LJJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(", ");
            sb.append(str2);
            StringBuilderCache.release(sb);
            c0hibLJJ.LJJJJZI();
        }
    }

    @Override // X.InterfaceC447840HaV
    public final void LJIJI(int i, int i2, String str, String str2) throws JSONException {
        String str3;
        String str4;
        WeakHandler weakHandler = C441280HBz.LIZIZ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("log", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.mon.SenderMonitor", "markUpdateSenderFailed", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        switch (i) {
            case 301:
                str3 = "network error";
                break;
            case 302:
                str3 = "server return error";
                break;
            case 303:
                str3 = "server return empty allow_push_list";
                break;
            case 304:
                str3 = "update_sender api return empty";
                break;
            default:
                str3 = "";
                break;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("code", i);
            jSONObject2.put("detailCode", i2);
            jSONObject2.put("msg", str3);
            jSONObject2.put("detailMsg", str);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.pus.mon.SenderMonitor", "markUpdateSenderFailed", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        JSONObject jSONObject3 = new JSONObject();
        try {
            if (TextUtils.isEmpty(str2)) {
                str4 = "null";
            } else {
                str4 = str2;
            }
            jSONObject3.put("extraMsg", str4);
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.pus.mon.SenderMonitor", "markUpdateSenderFailed", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        C0HIE.LIZJ("push_monitor_update_sender", jSONObject2, null, jSONObject);
        C0HZA.LJ("Monitor", O.C("Push Sender Monitor: update sender error, reason: ", str2));
        if (LJJ() != null) {
            LJJ().LJLJJI();
        }
    }
}
