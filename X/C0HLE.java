package X;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.alliance.utils.Utils;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.push.BaseJson;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0HLE, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HLE extends BaseJson implements C0HLH, Handler.Callback {
    public static volatile C0HLE j;
    public Context a;
    public C446700HWv b;
    public volatile boolean f;
    public boolean g;
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final C443590HKw e = new C443590HKw("alliance_second_process.lock");
    public final C0HLF h = new Observer() { // from class: X.0HLF
        @Override // java.util.Observer
        public final void update(Observable observable, Object obj) {
            if (!((Boolean) obj).booleanValue()) {
                C0HTH.LIZ("BDAlliance", "process from background to foreground,set mDisableReportTerminateEvent=false");
                this.a.f = true;
                this.a.g = false;
            }
            C0HBG.LIZ().deleteObserver(this);
        }
    };
    public Boolean i = null;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LJJ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public static C0HLH LJJII() {
        if (j == null) {
            synchronized (C0HLE.class) {
                if (j == null) {
                    j = new C0HLE();
                }
            }
        }
        return j;
    }

    public final void LJJIIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setIsStartedByAlliance]isStartedByAlliance:");
        sb.append(true);
        C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb));
        this.i = Boolean.TRUE;
    }

    public final void LJJIIJ() {
        C0HTH.LIZ("BDAlliance", "onApplicationStart");
        this.a = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication;
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HWm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0HWX c0hwx = C443700HLh.LIZ;
                PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
                c0hwx.LIZJ = true;
                c0hwx.LJIILL(pushCommonConfiguration.mApplication);
                C446590HWk c446590HWk = (C446590HWk) c0hwx.LIZLLL();
                c446590HWk.getClass();
                PushCommonConfiguration pushCommonConfiguration2 = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
                boolean zBooleanValue = false;
                if (c446590HWk.LJ.compareAndSet(false, true)) {
                    Application application = pushCommonConfiguration2.mApplication;
                    if (application != null) {
                        c446590HWk.LIZLLL = application;
                    }
                    if (c446590HWk.LIZLLL == null) {
                        c446590HWk.LIZLLL = C0HAY.LIZ;
                    }
                    if (!ToolUtils.LJJIIZ(c446590HWk.LIZLLL) && !TextUtils.isEmpty(pushCommonConfiguration2.mAppName)) {
                        c446590HWk.LIZIZ = pushCommonConfiguration2.mAppName;
                        if (c446590HWk.LIZLLL != null) {
                            ((C0HWM) c0hwx.LJIIJJI()).LIZJ(c446590HWk.LIZLLL).LLJLL(c446590HWk.LIZIZ);
                            if (pushCommonConfiguration2.mAid != 0) {
                                ((C0HWM) c0hwx.LJIIJJI()).LIZJ(c446590HWk.LIZLLL).LJJIL(pushCommonConfiguration2.mAid);
                            }
                        }
                    }
                    String.valueOf(pushCommonConfiguration2.mVersionCode);
                    String.valueOf(pushCommonConfiguration2.mUpdateVersionCode);
                    c446590HWk.LIZ = String.valueOf(pushCommonConfiguration2.mAid);
                }
                C446750HXa c446750HXaLIZJ = C446750HXa.LIZJ();
                Application application2 = pushCommonConfiguration.mApplication;
                Boolean bool = Utils.LIZ;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    String strLJIIIIZZ = ToolUtils.LJIIIIZZ(application2);
                    if (strLJIIIIZZ != null && strLJIIIIZZ.contains(Constants.COLON_SEPARATOR)) {
                        Utils.LIZ = Boolean.FALSE;
                    } else {
                        Boolean boolValueOf = Boolean.valueOf(application2.getPackageName().equals(strLJIIIIZZ));
                        Utils.LIZ = boolValueOf;
                        zBooleanValue = boolValueOf.booleanValue();
                    }
                }
                c446750HXaLIZJ.LJFF(application2, zBooleanValue);
                c0hwx.LIZIZ();
            }
        });
        if (PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIsLaunchFromIcon) {
            return;
        }
        if (Utils.LJIILL(ToolUtils.LJIIIIZZ(this.a))) {
            final Context context = this.a;
            ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HLG
                public CallbackRunnable _d_p;
                public final /* synthetic */ String b = "";

                @Override // java.lang.Runnable
                public final void run() {
                    Utils.LJIJJ(context, this.b);
                }
            });
            if (((C446540HWf) C443700HLh.LIZ.LJIILIIL()).d) {
                Utils.LJIIJJI(this.a);
                return;
            } else {
                Utils.LIZLLL = true;
                return;
            }
        }
        if (ToolUtils.LJIJJLI(this.a)) {
            C0HTH.LIZ("BDAlliance", "monitor depths isolation because cur is cur is active user");
            C440770HAa.LIZJ().LIZLLL(new RunnableC442420HGj(this));
        } else {
            C0HTH.LIZ("BDAlliance", "not monitor depths isolation because cur is cur is inactive user");
        }
    }

    public final boolean LJJI() {
        C0HTH.LIZ("BDAlliance", "[disableReportTerminateEvent]");
        if (this.f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[disableReportTerminateEvent]mHasCheckAllowReportAppLogEvent is true ,return mDisableReportTerminateEvent:");
            sb.append(this.g);
            C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb));
            return this.g;
        }
        if (this.a == null) {
            this.a = C0HAY.LIZ;
        }
        Context context = this.a;
        boolean z = false;
        if (context == null) {
            C0HTH.LIZ("BDAlliance", "[disableReportTerminateEvent]mApplicationContext is null ,return false");
            return false;
        }
        if (!ToolUtils.LJJIFFI(context)) {
            this.g = false;
            this.f = true;
            C0HTH.LIZ("BDAlliance", "[disableReportTerminateEvent]cur is not main process ,return false and set mHasCheckAllowReportAppLogEvent=true");
            return false;
        }
        C0HBG.LIZ().addObserver(this.h);
        if (C0HBG.LIZ().c) {
            this.f = true;
            this.g = false;
            C0HTH.LIZ("BDAlliance", "[disableReportTerminateEvent]cur process has foreground ,return false and set mHasCheckAllowReportAppLogEvent=true");
            C0HBG.LIZ().deleteObserver(this.h);
            return false;
        }
        Boolean boolLJJIII = LJJIII(this.a);
        if (boolLJJIII == null) {
            C0HTH.LIZ("BDAlliance", "[disableReportTerminateEvent]startedByAlliance is null ,return false");
            return false;
        }
        if (!boolLJJIII.booleanValue()) {
            C0HTH.LIZ("BDAlliance", "[disableReportTerminateEvent]startedByAlliance is false ,return false and set mHasCheckAllowReportAppLogEvent=true");
            this.g = false;
            this.f = true;
            return false;
        }
        C442440HGl c442440HGlLIZIZ = C442440HGl.LIZIZ();
        Context context2 = this.a;
        if (c442440HGlLIZIZ.LJFF.LIZ(context2)) {
            z = KevaSpAopHook.getSharedPreferences(context2, "local_settings_sp", 0).getBoolean("disable_report_terminate_event", false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("read disable report applog event success , disable is:");
            sb2.append(z);
            sb2.append(" on ");
            sb2.append(C0H7Y.LIZ(context2));
            StringBuilderCache.release(sb2);
            c442440HGlLIZIZ.LJFF.LIZJ();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[disableReportTerminateEvent]disableReportTerminateEvent:");
        sb3.append(z);
        C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb3));
        if (!this.f) {
            this.g = z;
            this.f = true;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[disableReportTerminateEvent]return disableReportTerminateEvent.disableReportTerminateEvent：");
            sb4.append(z);
            sb4.append(", set mHasCheckAllowReportAppLogEvent=true");
            C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb4));
        } else {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[disableReportTerminateEvent]return mDisableReportTerminateEvent:");
            sb5.append(this.g);
            C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb5));
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("[disableReportTerminateEvent]return mDisableReportTerminateEvent：");
        sb6.append(this.g);
        C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb6));
        return this.g;
    }

    public final boolean LJJ(Message message) {
        if (message.what == 341757) {
            if (NetworkClient.getDefault().getClass().getName().contains("DummyNetworkClient")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("network is not ready:");
                sb.append(NetworkClient.getDefault().getClass().getName());
                C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb));
                C440770HAa c440770HAaLIZJ = C440770HAa.LIZJ();
                c440770HAaLIZJ.LIZ(this);
                c440770HAaLIZJ.a.sendEmptyMessageDelayed(341757, PageSessionHandleDelay.DEFAULT);
            } else {
                C0HTH.LIZ("BDAlliance", "network is ready!");
                Context context = this.a;
                Utils.LJI = true;
                ((C446500HWb) C443700HLh.LIZ.LJ()).LIZIZ();
                if (PushServiceManager.get().getAliveMonitorService().hasHookActivityManagerSuccess(context)) {
                    C0HTH.LIZ("BDAlliance", "doAfterNetworkReady: AssociationStartMonitorService.hasHookActivityManagerSuccess is true , try update sender");
                    Utils.LJIJJLI(context);
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    public final void LJJIIJZLJL(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setDisableReportTerminateEvent]return disableReportTerminateEvent：");
        sb.append(z);
        C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb));
        if (!this.f) {
            C0HBG.LIZ().addObserver(this.h);
            this.g = z;
            this.f = true;
            if (C0HBG.LIZ().c) {
                this.f = true;
                this.g = false;
                C0HTH.LIZ("BDAlliance", "[setDisableReportTerminateEvent]cur process has foreground ,return false and set mHasCheckAllowReportAppLogEvent=true");
                C0HBG.LIZ().deleteObserver(this.h);
            }
        }
    }

    public final Boolean LJJIII(Context context) {
        Boolean bool = this.i;
        if (bool != null) {
            return bool;
        }
        if (ToolUtils.LJJIIZ(context)) {
            return this.i;
        }
        if (this.a == null) {
            this.a = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication;
        }
        C442440HGl c442440HGlLIZIZ = C442440HGl.LIZIZ();
        Context context2 = this.a;
        Integer num = c442440HGlLIZIZ.LIZLLL;
        boolean z = false;
        if (num == null) {
            if (c442440HGlLIZIZ.LJFF.LIZ(context2)) {
                c442440HGlLIZIZ.LIZLLL = Integer.valueOf(KevaSpAopHook.getSharedPreferences(context2, "local_settings_sp", 0).getInt("first_process_pid", 0));
                c442440HGlLIZIZ.LJFF.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("read first process pid success , first process pid is:");
                sb.append(c442440HGlLIZIZ.LIZLLL);
                sb.append(" on ");
                sb.append(C0H7Y.LIZ(context2));
                StringBuilderCache.release(sb);
            }
            num = c442440HGlLIZIZ.LIZLLL;
        }
        String str = null;
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ToolUtils.LJIILLIIL()) {
            if (num != null && runningAppProcessInfo.pid == num.intValue()) {
                str = runningAppProcessInfo.processName;
            }
            if (runningAppProcessInfo.processName.endsWith(":smp") || runningAppProcessInfo.processName.endsWith(":widgetProvider")) {
                z = true;
            }
        }
        if (str != null && (str.endsWith(":smp") || str.endsWith(":widgetProvider"))) {
            C0HTH.LIZ("BDAlliance", "[isStartedByAlliance]first process is smp so cur app is started by alliance ");
            this.i = Boolean.TRUE;
        } else if (z && !C0HBG.LIZ().c) {
            C0HTH.LIZ("BDAlliance", "[isStartedByAlliance]first process is not smp but cur app has not foreground and smpIsAlive so cur app is started by alliance");
            this.i = Boolean.TRUE;
        } else {
            C0HTH.LIZ("BDAlliance", "[isStartedByAlliance]first process is null and smp is not alive,not started by alliance");
        }
        return this.i;
    }
}
