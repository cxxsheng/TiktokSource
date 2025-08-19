package com.bytedance.alliance.base.component;

import X.C0HTH;
import X.C0HWI;
import X.C0HWX;
import X.C440770HAa;
import X.C443700HLh;
import X.C446540HWf;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import com.bytedance.alliance.bean.PassData;
import com.bytedance.alliance.bean.WakeUpLog;
import com.bytedance.alliance.bean.WakeupComponentType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.alliance.DsProcessService;
import com.bytedance.push.alliance.partner.MdService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class BaseService extends Service implements WeakHandler.IHandler {
    public WeakHandler a;
    public Messenger b;
    public long c = -1;
    public long d = -1;
    public long e = -1;

    public void LIZ(Intent intent) {
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    public void LJ() {
        stopSelf();
    }

    public final Messenger LIZIZ() {
        if (this.b == null) {
            WeakHandler weakHandler = new WeakHandler(this);
            QmiHandler.setName2(weakHandler, "BaseService_getMessenger_mHandler");
            this.a = weakHandler;
            this.b = new Messenger(this.a);
        }
        return this.b;
    }

    @Override // android.app.Service
    public void onCreate() {
        C0HTH.LIZ("BDAlliance", "BaseService.onCreate");
        C443700HLh.LIZ.LJIILL(getApplicationContext());
        this.c = ToolUtils.LJFF();
        super.onCreate();
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    public final boolean LIZLLL(Intent intent) {
        if (this instanceof DsProcessService) {
            String stringExtra = intent.getStringExtra("others_process_alive_component_name");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onDepthsProcessStart]othersProcessAliveComponentName:");
            sb.append(stringExtra);
            C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb));
            if (!TextUtils.isEmpty(stringExtra)) {
                C0HTH.LIZ("BDAlliance", "[onDepthsProcessStart]invoke onSmpProcessStart");
                ((C446540HWf) C443700HLh.LIZ.LJIILIIL()).LJIIL(this, stringExtra, "others_process_alive", null, null);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        final Bundle extras;
        C0HTH.LIZIZ("BDAlliance", "BaseService onBind");
        C0HWX c0hwx = C443700HLh.LIZ;
        c0hwx.LJIILL(getApplicationContext());
        if (LIZLLL(intent)) {
            C0HTH.LIZIZ("BDAlliance", "[onBind]onDepthsProcessStart return true");
            LJ();
            return LIZIZ().getBinder();
        }
        if (this instanceof MdService) {
            C0HTH.LIZ("BDAlliance", "[onMdServiceStart]");
            ((C0HWI) c0hwx.LJI()).LJJII(this, false);
            C0HTH.LIZIZ("BDAlliance", "[onBind]onMdServiceStart return true");
            LJ();
            return LIZIZ().getBinder();
        }
        this.d = ToolUtils.LJFF();
        final boolean andSetFirstProcess = BaseProvider.getAndSetFirstProcess();
        if (intent != null && (extras = intent.getExtras()) != null) {
            String string = extras.getString("md5");
            if (string != null && string.equals(DigestUtils.md5Hex("com.bytedance.push.alliance"))) {
                C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HW8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.c.LIZJ(extras, "bind_service", andSetFirstProcess);
                        this.c.LJ();
                    }
                });
                return LIZIZ().getBinder();
            }
            C0HTH.LIZIZ("BDAlliance", "BaseService onBind md5 check not pass");
            LJ();
            return LIZIZ().getBinder();
        }
        C0HTH.LIZIZ("BDAlliance", "BaseService onBind bundle is null");
        LJ();
        return LIZIZ().getBinder();
    }

    public final void LIZJ(Bundle bundle, String str, boolean z) {
        if (bundle == null) {
            C0HTH.LIZIZ("BDAlliance", "BaseService initPushAndRedBadge bundle null");
            return;
        }
        PassData passData = new PassData(bundle);
        WakeUpLog wakeUpLog = new WakeUpLog();
        wakeUpLog.b = bundle.getString("source_app_package");
        wakeUpLog.c = bundle.getString("source_app_name");
        wakeUpLog.a = str;
        wakeUpLog.d = bundle.getString("session_id");
        wakeUpLog.e = getClass().getName();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("extra_on_create_timestamp", this.c);
            jSONObject.put("on_start_command_timestamp", this.e);
            jSONObject.put("on_bind_timestamp", this.d);
            jSONObject.put("initiative_alliance_sdk_version_name", passData.e);
            jSONObject.put("initiative_alliance_sdk_version_code", passData.d);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ba.com3.BaseService", "initPushAndRedBadge", "java/lang/Throwable", ProfileManager.VERSION);
        }
        ((C446540HWf) C443700HLh.LIZ.LJIILIIL()).LJIILIIL(this, passData, wakeUpLog, z, jSONObject, WakeupComponentType.SERVICE);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        final Bundle extras;
        C0HTH.LIZ("BDAlliance", "BaseService.onStartCommand");
        C443700HLh.LIZ.LJIILL(getApplicationContext());
        if (LIZLLL(intent)) {
            C0HTH.LIZIZ("BDAlliance", "[onStartCommand]onDepthsProcessStart return true");
            LJ();
        } else {
            this.e = ToolUtils.LJFF();
            final boolean andSetFirstProcess = BaseProvider.getAndSetFirstProcess();
            LIZ(intent);
            if (intent != null && (extras = intent.getExtras()) != null) {
                String string = extras.getString("md5");
                if (string != null && string.equals(DigestUtils.md5Hex("com.bytedance.push.alliance"))) {
                    C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HW9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.c.LIZJ(extras, "start_service", andSetFirstProcess);
                            this.c.LJ();
                        }
                    });
                } else {
                    C0HTH.LIZIZ("BDAlliance", "BaseService onStartCommand md5 check not pass");
                    LJ();
                }
            } else {
                C0HTH.LIZIZ("BDAlliance", "BaseService onStartCommand bundle is null");
                LJ();
            }
        }
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}
