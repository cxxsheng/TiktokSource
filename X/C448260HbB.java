package X;

import O.O;
import X.C0HC3;
import X.C0HCH;
import X.C0HKJ;
import X.C0HKN;
import X.C0HW1;
import X.C0HZA;
import X.C319990CZm;
import X.C449060HcT;
import X.C449070HcU;
import X.C449080HcV;
import X.C449090HcW;
import X.C449100HcX;
import X.C449110HcY;
import X.C449120HcZ;
import X.C449130Hca;
import X.C449780Hdd;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.alive.monitor.IMonitorCallback;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.push.interfaze.IPushCommonConfiguration;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.android.ManifestData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.proxy.ActivityManagerHooker;
import com.bytedance.push.proxy.ActivityTaskManagerHooker;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.push.settings.PushOnlineSettings$$SettingImpl;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.alive.monitor.model.StartType;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HbB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C448260HbB extends AbstractC447610Ha8 implements InterfaceC448980HcL {
    public final Context a;
    public final String b;
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final ProcessEnum d;
    public C448330HbI e;
    public final boolean f;
    public final Map<String, String> g;
    public boolean h;
    public boolean i;
    public boolean j;
    public IMonitorCallback k;
    public final long l;

    /* renamed from: m, reason: collision with root package name */
    public final List<String> f1591m;
    public final List<String> n;
    public final List<String> o;
    public final TransmitHandler p;

    public static boolean LIZLLL() {
        boolean z;
        boolean zLIZLLL;
        IPushCommonConfiguration iPushCommonConfiguration;
        PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
        if (pushCommonConfiguration != null && (iPushCommonConfiguration = pushCommonConfiguration.mIPushCommonConfiguration) != null && !iPushCommonConfiguration.fixAssociationStartMonitorServiceAnr()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isForeGround]allowReadFile:");
        sb.append(z);
        C0HZA.LIZIZ("AssociationStartMonitorService", StringBuilderCache.release(sb));
        if (z) {
            zLIZLLL = C0HBG.LIZLLL();
        } else {
            zLIZLLL = C0HBG.i;
        }
        return !zLIZLLL;
    }

    public final void LJIIIIZZ() {
        PushOnlineSettings pushOnlineSettings$$SettingImpl;
        if (this.c.getAndSet(true)) {
            return;
        }
        ProcessEnum processEnumLJII = ToolUtils.LJII(this.a);
        if (this.f) {
            pushOnlineSettings$$SettingImpl = new PushOnlineSettings$$SettingImpl(new C0HCM(this.a, "push_multi_process_config"));
        } else {
            pushOnlineSettings$$SettingImpl = (PushOnlineSettings) C0HTK.LIZ(this.a, PushOnlineSettings.class);
        }
        this.e = pushOnlineSettings$$SettingImpl.LJLJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(processEnumLJII.processSuffix);
        sb.append("] on monitorAssociationStart enableAssociationHook is ");
        sb.append(this.e.LIZ);
        sb.append(" enableAssociationStartMonitor is ");
        sb.append(this.e.LIZIZ);
        sb.append(" enableAssociationStartIntercept is ");
        sb.append(this.e.LIZLLL);
        sb.append(" interceptComponentWhiteList is ");
        sb.append(this.e.LJI);
        sb.append(" interceptComponentBlackList is ");
        sb.append(this.e.LJFF);
        sb.append(" isolationInterceptComponentBlackList is ");
        sb.append(this.e.LJ);
        sb.append(" monitorComponentWhiteList is ");
        sb.append(this.e.LIZJ);
        sb.append(" smpRedirectMap is ");
        sb.append(this.e.LJII);
        C0HZA.LIZIZ("AssociationStartMonitorService", StringBuilderCache.release(sb));
        if (this.e.LIZIZ && !this.f) {
            ((C448320HbH) C448320HbH.LIZJ()).LIZ().enableReport(true);
        }
        if (this.f) {
            ((HashMap) this.g).putAll(this.e.LJII);
        }
        if (this.f && !PushServiceManager.get().getIAllianceService().allowStartOthersProcessFromSmp()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[");
            sb2.append(processEnumLJII.processSuffix);
            sb2.append("] enable hook because mCurIsSmpProcess and allowStartOthersProcessFromSmp is false");
            C0HZA.LIZIZ("AssociationStartMonitorService", StringBuilderCache.release(sb2));
            this.e.LIZ = true;
        }
        if (ToolUtils.LJJIFFI(this.a) && !PushServiceManager.get().getPushExternalService().allowStartNonMainProcess()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[");
            sb3.append(processEnumLJII.processSuffix);
            sb3.append("] enable hook because allowStartNonMainProcess is false");
            C0HZA.LIZIZ("AssociationStartMonitorService", StringBuilderCache.release(sb3));
            this.e.LIZ = true;
        }
        if (!this.f) {
            this.j = pushOnlineSettings$$SettingImpl.LJIILL().LIZ;
        }
        if (this.j) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[");
            sb4.append(processEnumLJII.processSuffix);
            sb4.append("] enable hook because enableMonitorNotificationShow is true");
            C0HZA.LIZIZ("AssociationStartMonitorService", StringBuilderCache.release(sb4));
            this.e.LIZ = true;
        }
        if (this.e.LIZ) {
            if (ActivityManagerHooker.getInstance().addMethodInvokeProxy(this)) {
                ((C448320HbH) C448320HbH.LIZJ()).LIZ().onHookResult("ActivityManager", true, "success", ToolUtils.LJFF() - this.l);
                this.p.sendEmptyMessage(10141757);
            } else {
                C0HZA.LJ("AssociationStartMonitorService", "error when hook IActivityManager for AssociationStartMonitor");
                ((C448320HbH) C448320HbH.LIZJ()).LIZ().onHookResult("ActivityManager", false, "hook failed", ToolUtils.LJFF() - this.l);
            }
            if (ActivityTaskManagerHooker.getInstance().addMethodInvokeProxy(this)) {
                ((C448320HbH) C448320HbH.LIZJ()).LIZ().onHookResult("ActivityTaskManager", true, "success", ToolUtils.LJFF() - this.l);
                this.p.sendEmptyMessage(10141758);
            } else {
                ((C448320HbH) C448320HbH.LIZJ()).LIZ().onHookResult("ActivityTaskManager", false, "hook failed", ToolUtils.LJFF() - this.l);
            }
        }
    }

    public C448260HbB(Context context) {
        HashMap map = new HashMap();
        this.g = map;
        this.h = false;
        this.i = false;
        this.j = false;
        this.f1591m = new ArrayList();
        this.n = new ArrayList();
        this.o = new ArrayList();
        TransmitHandler transmitHandler = new TransmitHandler(C440770HAa.LIZJ().LIZIZ(), new Handler.Callback() { // from class: X.0HbF
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    return LIZ(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final boolean LIZ(Message message) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle msg:");
                sb.append(message.what);
                C0HZA.LIZIZ("AssociationStartMonitorService", StringBuilderCache.release(sb));
                switch (message.what) {
                    case 10141757:
                        C448260HbB c448260HbB = this.a;
                        c448260HbB.h = true;
                        IMonitorCallback iMonitorCallback = c448260HbB.k;
                        if (iMonitorCallback != null) {
                            iMonitorCallback.onHookActivityManagerResult(true);
                            break;
                        }
                        break;
                    case 10141758:
                        C448260HbB c448260HbB2 = this.a;
                        c448260HbB2.i = true;
                        IMonitorCallback iMonitorCallback2 = c448260HbB2.k;
                        if (iMonitorCallback2 != null) {
                            iMonitorCallback2.onHookActivityTaskManagerResult(true);
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        QmiHandler.setName2(transmitHandler, "AssociationStartMonitorServiceImpl_<init>_mHandler");
        this.p = transmitHandler;
        this.a = context;
        this.b = context.getPackageName();
        ProcessEnum processEnumLJII = ToolUtils.LJII(context);
        this.d = processEnumLJII;
        this.l = ToolUtils.LJFF();
        this.f = ToolUtils.LJJIIZ(context);
        String strLJIIIIZZ = ToolUtils.LJIIIIZZ(context);
        if (!TextUtils.isEmpty(strLJIIIIZZ)) {
            if (strLJIIIIZZ.endsWith(":smp")) {
                map.put("com.xiaomi.mipush.sdk.MessageHandleService", "com.xiaomi.mipush.sdk.SmpMessageHandleService");
                map.put("com.xiaomi.mipush.sdk.MIPushMessageHandler", "com.xiaomi.mipush.sdk.SmpMIPushMessageHandler");
                map.put("com.xiaomi.mipush.sdk.PushMessageHandler", "com.xiaomi.mipush.sdk.SmpPushMessageHandler");
                this.f1591m = LIZJ(":smp");
            } else if (strLJIIIIZZ.endsWith(":widgetProvider")) {
                map.put("com.xiaomi.mipush.sdk.MessageHandleService", "com.xiaomi.mipush.sdk.WidgetProviderMessageHandleService");
                map.put("com.xiaomi.mipush.sdk.MIPushMessageHandler", "com.xiaomi.mipush.sdk.WidgetProviderMIPushMessageHandler");
                map.put("com.xiaomi.mipush.sdk.PushMessageHandler", "com.xiaomi.mipush.sdk.WidgetProviderPushMessageHandler");
                this.f1591m = LIZJ(":widgetProvider");
            }
        }
        if (ToolUtils.LJJIFFI(context) && !PushServiceManager.get().getPushExternalService().allowStartNonMainProcess()) {
            if (processEnumLJII != ProcessEnum.PUSH) {
                this.n = LIZJ(":push");
            }
            if (processEnumLJII != ProcessEnum.PUSH_SERVICE) {
                this.o = LIZJ(":pushservice");
            }
        }
    }

    public final void LJ(final C448270HbC c448270HbC) {
        if (c448270HbC != null) {
            try {
                String str = c448270HbC.f;
                if (!TextUtils.equals(c448270HbC.c, this.b)) {
                    if (!TextUtils.isEmpty(str) && !str.contains("com.ss.alive.monitor.services.impl.AssociationStartMonitorEventServiceImpl.onAssociationStartEvent")) {
                        ((C448320HbH) C448320HbH.LIZJ()).LIZ().onAssociationStartEvent(c448270HbC);
                    } else {
                        C0HZA.LJ("AssociationStartMonitorService", "[onComponentStartInternal]not invoke onAssociationStartEvent because loop invoke");
                    }
                } else {
                    C0HZA.LJ("AssociationStartMonitorService", "[onComponentStartInternal]not invoke onAssociationStartEvent because cur startRecord is not cross app");
                }
                if (ToolUtils.LJJIFFI(this.a) && !PushServiceManager.get().getPushExternalService().allowStartNonMainProcess()) {
                    if (this.n.contains(c448270HbC.d)) {
                        final String str2 = ProcessEnum.PUSH.processSuffix;
                        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HBl
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                JSONObject jSONObjectLJJ = c448270HbC.LJJ();
                                try {
                                    jSONObjectLJJ.put("target_process", str2);
                                    jSONObjectLJJ.put("delay_time", ToolUtils.LJFF() - this.c.l);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.ali19.mon.ser.im.AssociationStartMonitorServiceImpl$4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    C0HZA.LJFF("AssociationStartMonitorService", "[onDelayStartChildProcessFailed]error when add json ", th);
                                }
                                PushServiceManager.get().getPushExternalService().getMultiProcessEventSenderService().onEventV3("bdpush_delay_start_child_process_error", jSONObjectLJJ);
                            }
                        });
                    } else if (this.o.contains(c448270HbC.d)) {
                        final String str3 = ProcessEnum.PUSH_SERVICE.processSuffix;
                        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HBl
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                JSONObject jSONObjectLJJ = c448270HbC.LJJ();
                                try {
                                    jSONObjectLJJ.put("target_process", str3);
                                    jSONObjectLJJ.put("delay_time", ToolUtils.LJFF() - this.c.l);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.ali19.mon.ser.im.AssociationStartMonitorServiceImpl$4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    C0HZA.LJFF("AssociationStartMonitorService", "[onDelayStartChildProcessFailed]error when add json ", th);
                                }
                                PushServiceManager.get().getPushExternalService().getMultiProcessEventSenderService().onEventV3("bdpush_delay_start_child_process_error", jSONObjectLJJ);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.ali19.mon.ser.im.AssociationStartMonitorServiceImpl", "onComponentStartInternal", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJ("AssociationStartMonitorService", O.C("onComponentStart error:", th.getMessage()));
                C0HZA.LJ("AssociationStartMonitorService", Log.getStackTraceString(th));
            }
        }
    }

    public final List<String> LIZJ(String str) {
        LocalSettings localSettings;
        List<String> listLJJIL;
        String str2;
        ArrayList arrayList = new ArrayList();
        String str3 = "[get " + str + " ProcessComponent]";
        try {
            if (this.f) {
                final Context context = this.a;
                final C0HCM c0hcm = new C0HCM(context, "push_multi_process_config");
                localSettings = new LocalSettings(context, c0hcm) { // from class: com.bytedance.push.settings.LocalSettings$$SettingImpl
                    public final C0HCH LIZ;
                    public final C449060HcT LIZIZ = new C0HKJ() { // from class: X.0HcT
                        @Override // X.C0HKJ
                        public final <T> T create(Class<T> cls) {
                            if (cls == C449070HcU.class) {
                                return (T) new C449070HcU();
                            }
                            if (cls == C449130Hca.class) {
                                return (T) new Object() { // from class: X.0Hca
                                };
                            }
                            if (cls == C449110HcY.class) {
                                return (T) new Object() { // from class: X.0HcY
                                };
                            }
                            if (cls == C449120HcZ.class) {
                                return (T) new Object() { // from class: X.0HcZ
                                };
                            }
                            if (cls == C449120HcZ.class) {
                                return (T) new Object() { // from class: X.0HcZ
                                };
                            }
                            if (cls == C449070HcU.class) {
                                return (T) new C449070HcU();
                            }
                            if (cls == C449100HcX.class) {
                                return (T) new Object() { // from class: X.0HcX
                                };
                            }
                            return null;
                        }
                    };

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final boolean LIZ() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("has_not_shown_red_badge")) {
                            return this.LIZ.getBoolean("has_not_shown_red_badge");
                        }
                        return false;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final int LIZIZ() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("scene_id_v2")) {
                            return this.LIZ.getInt("scene_id_v2");
                        }
                        return 0;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final boolean LJII() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("has_popped_notification_permission_popup")) {
                            return this.LIZ.getBoolean("has_popped_notification_permission_popup");
                        }
                        return false;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LJIIIZ() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putInt("monitor_notification_bar_support_level", 1);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final long LJIILL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("last_message_show_time_stamp")) {
                            return this.LIZ.getLong("last_message_show_time_stamp");
                        }
                        return 0L;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final long LJIILLIIL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("last_toast_dialog_time")) {
                            return this.LIZ.getLong("last_toast_dialog_time");
                        }
                        return 0L;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final String LJIJJ() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("google_permission_request_record")) {
                            return this.LIZ.getString("google_permission_request_record");
                        }
                        return "";
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final int LJJIIJZLJL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("ali_push_type")) {
                            return this.LIZ.getInt("ali_push_type");
                        }
                        return -1;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final boolean LJJIIZ() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("server_disable_aw_barrier")) {
                            return this.LIZ.getBoolean("server_disable_aw_barrier");
                        }
                        return false;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final boolean LJJIIZI() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("need_pop_notification_permission_popup_after_foreground")) {
                            return this.LIZ.getBoolean("need_pop_notification_permission_popup_after_foreground");
                        }
                        return false;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final String LJJIZ() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("red_badge_time_params")) {
                            return this.LIZ.getString("red_badge_time_params");
                        }
                        return "";
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final int LJJJ() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("local_pull_api_strategy")) {
                            return this.LIZ.getInt("local_pull_api_strategy");
                        }
                        return -1;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LJJJI() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putInt("monitor_user_present_support_level", 1);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final long LJJJJLL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("last_custom_dialog_time")) {
                            return this.LIZ.getLong("last_custom_dialog_time");
                        }
                        return 0L;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final String LJJJJZ() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("has_sys_dialog_show_failed")) {
                            return this.LIZ.getString("has_sys_dialog_show_failed");
                        }
                        return "";
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final String LJJJLL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("last_profile_id")) {
                            return this.LIZ.getString("last_profile_id");
                        }
                        return "";
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final long LJJJZ() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("last_pull_red_badge_time")) {
                            return this.LIZ.getLong("last_pull_red_badge_time");
                        }
                        return 0L;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final String LJJLIIIJILLIZJL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("default_notification_permission_rationale")) {
                            return this.LIZ.getString("default_notification_permission_rationale");
                        }
                        return "";
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final String LJJZZI() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("push_statistics_process_set")) {
                            return this.LIZ.getString("push_statistics_process_set");
                        }
                        return "[]";
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final int LJLIIIL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("default_notification_status")) {
                            return this.LIZ.getInt("default_notification_status");
                        }
                        return -1;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final int LJLJJL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("monitor_user_present_support_level")) {
                            return this.LIZ.getInt("monitor_user_present_support_level");
                        }
                        return 0;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final boolean LLIIIJ() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("push_notify_enable")) {
                            return this.LIZ.getBoolean("push_notify_enable");
                        }
                        return true;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final boolean LLILLIZIL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("allow_network")) {
                            return this.LIZ.getBoolean("allow_network");
                        }
                        return true;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final int LLILZLL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("monitor_notification_bar_support_level")) {
                            return this.LIZ.getInt("monitor_notification_bar_support_level");
                        }
                        return 0;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final boolean LLJJIII() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("has_barrier_hw_awareness_signal")) {
                            return this.LIZ.getBoolean("has_barrier_hw_awareness_signal");
                        }
                        return false;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final long LLJJJJLIIL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("pull_red_badge_request_interval_in_second")) {
                            return this.LIZ.getLong("pull_red_badge_request_interval_in_second");
                        }
                        return 1800L;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final String LLJJL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("red_badge_body_from_pull")) {
                            return this.LIZ.getString("red_badge_body_from_pull");
                        }
                        return "";
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final long LLJJLIIIJLLLLLLLZ() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("pull_local_push_request_interval_in_second")) {
                            return this.LIZ.getLong("pull_local_push_request_interval_in_second");
                        }
                        return 1800L;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final long LLJLILLLLZIIL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("last_unlock_awareness_time")) {
                            return this.LIZ.getLong("last_unlock_awareness_time");
                        }
                        return 0L;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putBoolean("last_enable_gif_permission_page", true);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final boolean LLLF() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("last_enable_gif_permission_page")) {
                            return this.LIZ.getBoolean("last_enable_gif_permission_page");
                        }
                        return false;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final long LLLFZ() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("last_hw_dialog_show_time")) {
                            return this.LIZ.getLong("last_hw_dialog_show_time");
                        }
                        return 0L;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final long LLLI() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("last_hms_notification_dialog_time")) {
                            return this.LIZ.getLong("last_hms_notification_dialog_time");
                        }
                        return 0L;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final long LLLIZZ() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("last_not_shown_red_badge_time_stamp")) {
                            return this.LIZ.getLong("last_not_shown_red_badge_time_stamp");
                        }
                        return 0L;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final String LLLLJ() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("push_channels_json_array")) {
                            return this.LIZ.getString("push_channels_json_array");
                        }
                        return "";
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLLLJI() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putString("push_daemon_monitor_result", "");
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final String LLLLLIL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("pull_strategy")) {
                            return this.LIZ.getString("pull_strategy");
                        }
                        return "";
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final long LLLLLLLLLL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("last_pull_local_push_time")) {
                            return this.LIZ.getLong("last_pull_local_push_time");
                        }
                        return 0L;
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final String LLLLLLZZ() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("last_sec_uid")) {
                            return this.LIZ.getString("last_sec_uid");
                        }
                        return "init_sec_uid";
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final String LLLLZI() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("push_daemon_monitor_result")) {
                            return this.LIZ.getString("push_daemon_monitor_result");
                        }
                        return "";
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final String getAbVersion() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("ab_version")) {
                            return this.LIZ.getString("ab_version");
                        }
                        return "";
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final String getAndroidId() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("android_id")) {
                            return this.LIZ.getString("android_id");
                        }
                        return "";
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final Map<String, C449090HcW> LJLJL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("cached_notification_channels")) {
                            String string = this.LIZ.getString("cached_notification_channels");
                            C0HKN.LIZ(C449070HcU.class, this.LIZIZ).getClass();
                            return C449070HcU.LJJI(string);
                        }
                        C0HKN.LIZ(C449070HcU.class, this.LIZIZ).getClass();
                        return new HashMap();
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final Map<String, C449090HcW> LLF() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("need_to_create_channels_after_allow_popup")) {
                            String string = this.LIZ.getString("need_to_create_channels_after_allow_popup");
                            C0HKN.LIZ(C449070HcU.class, this.LIZIZ).getClass();
                            return C449070HcU.LJJI(string);
                        }
                        C0HKN.LIZ(C449070HcU.class, this.LIZIZ).getClass();
                        return new HashMap();
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final C449080HcV LLIILZL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("signal_report_history")) {
                            String string = this.LIZ.getString("signal_report_history");
                            C0HKN.LIZ(C449110HcY.class, this.LIZIZ).getClass();
                            return (C449080HcV) C0HW1.LIZ(C449080HcV.class, string);
                        }
                        C0HKN.LIZ(C449110HcY.class, this.LIZIZ).getClass();
                        return new C449080HcV();
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final C0HC3 LLLIIII() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("component_process_info")) {
                            String string = this.LIZ.getString("component_process_info");
                            C0HKN.LIZ(C449130Hca.class, this.LIZIZ).getClass();
                            return new C0HC3(string);
                        }
                        C0HKN.LIZ(C449130Hca.class, this.LIZIZ).getClass();
                        return new C0HC3(null);
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final C449780Hdd LJJLIIIJLJLI() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("smp_device_duration_level")) {
                            String string = this.LIZ.getString("smp_device_duration_level");
                            C0HKN.LIZ(C449120HcZ.class, this.LIZIZ).getClass();
                            C449780Hdd c449780Hdd = (C449780Hdd) C0HW1.LIZ(C449780Hdd.class, string);
                            if (c449780Hdd == null) {
                                C0HZA.LJ("DeviceDurationLevelConverter", "deviceDurationLevelModel from json is null,return default object");
                                return new C449780Hdd();
                            }
                            return c449780Hdd;
                        }
                        C0HKN.LIZ(C449120HcZ.class, this.LIZIZ).getClass();
                        return new C449780Hdd();
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final C319990CZm LLFZ() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("sys_dialog_show_history")) {
                            String string = this.LIZ.getString("sys_dialog_show_history");
                            C0HKN.LIZ(C449100HcX.class, this.LIZIZ).getClass();
                            C319990CZm c319990CZm = (C319990CZm) C0HW1.LIZ(C319990CZm.class, string);
                            if (c319990CZm == null) {
                                C0HZA.LJ("SysDialogShowHistoryConverter", "sysDialogShowHistoryModel from json is null,return default object");
                                return new C319990CZm();
                            }
                            return c319990CZm;
                        }
                        C0HKN.LIZ(C449100HcX.class, this.LIZIZ).getClass();
                        return new C319990CZm();
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final C449780Hdd LLLLLZL() {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null && c0hch.contains("main_device_duration_level")) {
                            String string = this.LIZ.getString("main_device_duration_level");
                            C0HKN.LIZ(C449120HcZ.class, this.LIZIZ).getClass();
                            C449780Hdd c449780Hdd = (C449780Hdd) C0HW1.LIZ(C449780Hdd.class, string);
                            if (c449780Hdd == null) {
                                C0HZA.LJ("DeviceDurationLevelConverter", "deviceDurationLevelModel from json is null,return default object");
                                return new C449780Hdd();
                            }
                            return c449780Hdd;
                        }
                        C0HKN.LIZ(C449120HcZ.class, this.LIZIZ).getClass();
                        return new C449780Hdd();
                    }

                    @Override // com.bytedance.push.settings.ILocalSettings
                    public final void unregisterValChanged(IDataChangedListener iDataChangedListener) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            c0hch.unregisterValChanged(iDataChangedListener);
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LIZJ(String str4) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putString("ab_version", str4);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LIZLLL(int i) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putInt("scene_id_v2", i);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LJIJ(String str4) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putString("last_sec_uid", str4);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LJIJI(long j) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putLong("pull_local_push_request_interval_in_second", j);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LJIL(String str4) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putString("red_badge_body_from_pull", str4);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LJJIII(long j) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putLong("last_hms_notification_dialog_time", j);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LJJIJ(Map<String, C449090HcW> map) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putString("need_to_create_channels_after_allow_popup", ((C449070HcU) C0HKN.LIZ(C449070HcU.class, this.LIZIZ)).LJJ(map));
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LJJJJJL(long j) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putLong("last_custom_dialog_time", j);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LJJJJL(boolean z) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putBoolean("need_pop_notification_permission_popup_after_foreground", z);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LJJJJLI(long j) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putLong("last_pull_red_badge_time", j);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LJJLIIIJL(Map<String, C449090HcW> map) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putString("cached_notification_channels", ((C449070HcU) C0HKN.LIZ(C449070HcU.class, this.LIZIZ)).LJJ(map));
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LJJLIL(long j) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putLong("pull_red_badge_request_interval_in_second", j);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LJJZZIII(String str4) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putString("pull_strategy", str4);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LJLJI(long j) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putLong("last_not_shown_red_badge_time_stamp", j);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LJLLLLLL(boolean z) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putBoolean("has_not_shown_red_badge", z);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LJZL(long j) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putLong("last_toast_dialog_time", j);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLFF(long j) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putLong("last_unlock_awareness_time", j);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLIIL(C449780Hdd c449780Hdd) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            C0HKN.LIZ(C449120HcZ.class, this.LIZIZ).getClass();
                            editorEdit.putString("main_device_duration_level", C0HW1.LIZIZ(c449780Hdd));
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLIL(String str4) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putString("android_id", str4);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLILL(boolean z) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putBoolean("server_disable_aw_barrier", z);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLJ(String str4) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putString("google_permission_request_record", str4);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLJJ(int i) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putInt("local_pull_api_strategy", i);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLJJI(int i) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putInt("ali_push_type", i);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLJJIJI(boolean z) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putBoolean("has_barrier_hw_awareness_signal", z);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLJJJIL(String str4) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putString("push_channels_json_array", str4);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLJJJJ(String str4) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putString("default_notification_permission_rationale", str4);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLJLIL(int i) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putInt("default_notification_status", i);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLLIIIL(C0HC3 c0hc3) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            C0HKN.LIZ(C449130Hca.class, this.LIZIZ).getClass();
                            editorEdit.putString("component_process_info", c0hc3.toString());
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLLIL(String str4) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putString("push_statistics_process_set", str4);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLLILZ(String str4) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putString("last_profile_id", str4);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLLLIIL(String str4) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putString("has_sys_dialog_show_failed", str4);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLLLIILL(long j) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putLong("last_message_show_time_stamp", j);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLLLIILLL(long j) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putLong("last_hw_dialog_show_time", j);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLLLILI(String str4) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putString("red_badge_time_params", str4);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLLLLLIL(long j) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            editorEdit.putLong("last_pull_local_push_time", j);
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LJJJJZI(C449080HcV c449080HcV) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            C0HKN.LIZ(C449110HcY.class, this.LIZIZ).getClass();
                            editorEdit.putString("signal_report_history", C0HW1.LIZIZ(c449080HcV));
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LJLLILLLL(C319990CZm c319990CZm) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            C0HKN.LIZ(C449100HcX.class, this.LIZIZ).getClass();
                            editorEdit.putString("sys_dialog_show_history", C0HW1.LIZIZ(c319990CZm));
                            editorEdit.apply();
                        }
                    }

                    @Override // com.bytedance.push.settings.LocalSettings
                    public final void LLILLL(C449780Hdd c449780Hdd) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            SharedPreferences.Editor editorEdit = c0hch.edit();
                            C0HKN.LIZ(C449120HcZ.class, this.LIZIZ).getClass();
                            editorEdit.putString("smp_device_duration_level", C0HW1.LIZIZ(c449780Hdd));
                            editorEdit.apply();
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0HcT] */
                    {
                        this.LIZ = c0hcm;
                    }

                    @Override // com.bytedance.push.settings.ILocalSettings
                    public final void registerValChanged(Context context2, String str4, String str5, IDataChangedListener iDataChangedListener) {
                        C0HCH c0hch = this.LIZ;
                        if (c0hch != null) {
                            c0hch.registerValChanged(context2, str4, str5, iDataChangedListener);
                        }
                    }
                };
            } else {
                localSettings = (LocalSettings) C0HTK.LIZ(this.a, LocalSettings.class);
            }
            C0HC3 c0hc3LLLIIII = localSettings.LLLIIII();
            int i = ManifestData.getInt(this.a, "UPDATE_VERSION_CODE");
            C0HZA.LIZIZ("AssociationStartMonitorService", str3 + " updateVersionCode:" + i + " componentProcessInfo：" + c0hc3LLLIIII);
            if (i == c0hc3LLLIIII.b) {
                Map<String, String> map = c0hc3LLLIIII.a;
                if (map != null && (str2 = map.get(str)) != null) {
                    listLJJIL = ToolUtils.LJJIL(str2);
                } else {
                    listLJJIL = null;
                }
                if (listLJJIL != null) {
                    C0HZA.LIZIZ("AssociationStartMonitorService", str3 + " use cache component info,component size:" + listLJJIL.size());
                    return listLJJIL;
                }
            } else {
                C0HZA.LIZIZ("AssociationStartMonitorService", str3 + "update version code changed,get new component info");
            }
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.a.getPackageManager(), this.a.getPackageName(), 15);
            ServiceInfo[] serviceInfoArr = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.services;
            if (serviceInfoArr != null) {
                for (ServiceInfo serviceInfo : serviceInfoArr) {
                    if (serviceInfo.processName.endsWith(str)) {
                        C0HZA.LIZIZ("AssociationStartMonitorService", str3 + " service:" + serviceInfo.name);
                        arrayList.add(serviceInfo.name);
                    }
                }
            }
            ActivityInfo[] activityInfoArr = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.activities;
            if (activityInfoArr != null) {
                for (ActivityInfo activityInfo : activityInfoArr) {
                    if (activityInfo.processName.endsWith(str)) {
                        C0HZA.LIZIZ("AssociationStartMonitorService", str3 + " activity: " + activityInfo.name);
                        arrayList.add(activityInfo.name);
                    }
                }
            }
            ActivityInfo[] activityInfoArr2 = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.receivers;
            if (activityInfoArr2 != null) {
                for (ActivityInfo activityInfo2 : activityInfoArr2) {
                    if (activityInfo2.processName.endsWith(str)) {
                        C0HZA.LIZIZ("AssociationStartMonitorService", str3 + " receiver: " + activityInfo2.name);
                        arrayList.add(activityInfo2.name);
                    }
                }
            }
            ProviderInfo[] providerInfoArr = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.providers;
            if (providerInfoArr != null) {
                for (ProviderInfo providerInfo : providerInfoArr) {
                    if (providerInfo.processName.endsWith(str)) {
                        C0HZA.LIZIZ("AssociationStartMonitorService", str3 + " provider: " + providerInfo.authority);
                        arrayList.add(providerInfo.authority);
                    }
                }
            }
            String strLJJIJIIJI = ToolUtils.LJJIJIIJI(arrayList);
            C0HZA.LIZIZ("AssociationStartMonitorService", str3 + " save cur component info,updateVersionCode:" + i + " componentInfo size:" + arrayList.size());
            if (c0hc3LLLIIII.a == null) {
                c0hc3LLLIIII.a = new HashMap();
            }
            c0hc3LLLIIII.a.put(str, strLJJIJIIJI);
            c0hc3LLLIIII.b = i;
            localSettings.LLLIIIL(c0hc3LLLIIII);
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ali19.mon.ser.im.AssociationStartMonitorServiceImpl", "getTargetProcessComponent", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("AssociationStartMonitorService", str3 + " exception ", th);
            return arrayList;
        }
    }

    public final C448270HbC LJI(StartType startType, String str) {
        C448270HbC c448270HbC = new C448270HbC();
        c448270HbC.a = startType;
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        String stackTraceString = Log.getStackTraceString(new Throwable());
        c448270HbC.g = ToolUtils.LJFF();
        c448270HbC.d = str;
        c448270HbC.h = this.d.processSuffix;
        c448270HbC.e = stackTrace;
        c448270HbC.f = stackTraceString;
        return c448270HbC;
    }

    public final C448270HbC LJII(StartType startType, Uri uri) {
        if (uri != null) {
            uri.getHost();
            C448270HbC c448270HbC = new C448270HbC();
            c448270HbC.a = startType;
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            String stackTraceString = Log.getStackTraceString(new Throwable());
            c448270HbC.g = ToolUtils.LJFF();
            c448270HbC.b = LIZLLL();
            c448270HbC.d = uri.toString();
            c448270HbC.h = this.d.processSuffix;
            c448270HbC.e = stackTrace;
            c448270HbC.f = stackTraceString;
            return c448270HbC;
        }
        return null;
    }

    public final C448270HbC LJFF(StartType startType, Intent intent) {
        if (intent != null) {
            String str = intent.getPackage();
            ComponentName component = intent.getComponent();
            if (component != null) {
                C448270HbC c448270HbC = new C448270HbC();
                c448270HbC.a = startType;
                StackTraceElement[] stackTrace = new Throwable().getStackTrace();
                String stackTraceString = Log.getStackTraceString(new Throwable());
                c448270HbC.g = ToolUtils.LJFF();
                c448270HbC.b = LIZLLL();
                c448270HbC.c = str;
                c448270HbC.d = component.getClassName();
                c448270HbC.h = this.d.processSuffix;
                c448270HbC.e = stackTrace;
                c448270HbC.f = stackTraceString;
                return c448270HbC;
            }
            if (!TextUtils.isEmpty(intent.getAction())) {
                C448270HbC c448270HbC2 = new C448270HbC();
                c448270HbC2.a = startType;
                StackTraceElement[] stackTrace2 = new Throwable().getStackTrace();
                String stackTraceString2 = Log.getStackTraceString(new Throwable());
                c448270HbC2.g = ToolUtils.LJFF();
                c448270HbC2.b = LIZLLL();
                c448270HbC2.c = str;
                c448270HbC2.d = intent.getAction();
                c448270HbC2.h = this.d.processSuffix;
                c448270HbC2.e = stackTrace2;
                c448270HbC2.f = stackTraceString2;
                return c448270HbC2;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0077 A[Catch: all -> 0x00c9, TryCatch #3 {all -> 0x00c9, blocks: (B:3:0x0015, B:5:0x0023, B:6:0x002d, B:8:0x0037, B:9:0x0041, B:11:0x004b, B:12:0x0055, B:14:0x005f, B:16:0x0065, B:18:0x006f, B:19:0x0071, B:21:0x0077, B:22:0x007c, B:24:0x0082, B:32:0x0094, B:34:0x009e, B:35:0x00a7, B:37:0x00b1, B:39:0x00b7, B:40:0x00b9, B:41:0x00be, B:43:0x00c4), top: B:246:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018c  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.content.Intent] */
    @Override // X.AbstractC447610Ha8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C447650HaC LIZIZ(java.lang.Object r19, java.lang.reflect.Method r20, java.lang.Object[] r21) {
        /*
            Method dump skipped, instructions count: 1424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C448260HbB.LIZIZ(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):X.0HaC");
    }
}
