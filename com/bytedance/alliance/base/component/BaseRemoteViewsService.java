package com.bytedance.alliance.base.component;

import X.C0HTH;
import X.C0HWX;
import X.C0HXP;
import X.C440770HAa;
import X.C443700HLh;
import X.C446540HWf;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.text.TextUtils;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import com.bytedance.alliance.bean.PassData;
import com.bytedance.alliance.bean.WakeUpLog;
import com.bytedance.alliance.bean.WakeupComponentType;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.interfaze.IHostWidgetService;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class BaseRemoteViewsService extends RemoteViewsService implements WeakHandler.IHandler {
    public static final AtomicBoolean d = new AtomicBoolean(false);
    public long a = -1;
    public long b = -1;
    public long c = -1;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // android.app.Service
    public final void onCreate() {
        C0HTH.LIZ("BaseRemoteViewsService", "BaseRemoteViewsService.onCreate");
        this.a = ToolUtils.LJFF();
        super.onCreate();
    }

    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        final Context applicationContext = getApplicationContext();
        return new RemoteViewsService.RemoteViewsFactory(applicationContext) { // from class: X.0HfD
            public final Context LIZ;

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final int getCount() {
                return 3;
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final long getItemId(int i) {
                return i;
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final RemoteViews getLoadingView() {
                return null;
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final int getViewTypeCount() {
                return 3;
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final boolean hasStableIds() {
                return true;
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final void onCreate() {
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final void onDataSetChanged() {
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final void onDestroy() {
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final RemoteViews getViewAt(int i) {
                Bitmap bitmapLIZ;
                try {
                    PushCommonSupport.getInstance().getIPushCommonConfiguration().onRemoteViewsServiceGetView(i);
                    C0HTH.LIZLLL("DepthsRemoteViewServiceFactory", "[getViewAt]position:" + i + ", process: " + ToolUtils.LJIIJ(this.LIZ));
                    Context applicationContext2 = this.LIZ;
                    if (applicationContext2 == null) {
                        applicationContext2 = this.LIZIZ.getApplicationContext();
                    }
                    RemoteViews remoteViews = new RemoteViews(applicationContext2.getPackageName(), R.layout.__res_0x7f0d44f6);
                    List<String> list = ((C0HXP) C443700HLh.LIZ.LJIILJJIL()).LIZ(applicationContext2).LIZIZ;
                    if (list != null && list.size() >= 2) {
                        String str = list.get(i % 2);
                        C0HTH.LIZLLL("DepthsRemoteViewServiceFactory", "[getViewAt]curImageUrl:" + str);
                        bitmapLIZ = LIZ(i, str);
                    } else {
                        bitmapLIZ = LIZ(i, null);
                    }
                    if (bitmapLIZ != null) {
                        remoteViews.setImageViewBitmap(R.id.b3, bitmapLIZ);
                    }
                    return remoteViews;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.all.ba.com3.BaseRemoteViewsService$DepthsRemoteViewServiceFactory", "gvat", "java/lang/Exception", ProfileManager.VERSION);
                    C0HTH.LIZJ("DepthsRemoteViewServiceFactory", "[getViewAt]exception: ", e);
                    return null;
                }
            }

            {
                this.LIZ = applicationContext;
            }

            public final Bitmap LIZ(int i, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[loadImage]position:");
                sb.append(i);
                sb.append(" imageUrl:");
                sb.append(str);
                C0HTH.LIZLLL("DepthsRemoteViewServiceFactory", StringBuilderCache.release(sb));
                if (TextUtils.isEmpty(str)) {
                    C0HTH.LIZLLL("DepthsRemoteViewServiceFactory", "[loadImage]use local image");
                    if (i % 2 == 0) {
                        return BitmapFactory.decodeResource(this.LIZIZ.getResources(), R.drawable.__res_0x7f08408c);
                    }
                    return BitmapFactory.decodeResource(this.LIZIZ.getResources(), R.drawable.__res_0x7f08408d);
                }
                C0HTH.LIZLLL("DepthsRemoteViewServiceFactory", "[loadImage]download image");
                return ((C451300Hg5) ((C451370HgC) C451370HgC.LJJ()).LJJI()).LIZ(str);
            }
        };
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.widget.RemoteViewsService, android.app.Service
    public final IBinder onBind(Intent intent) {
        Bundle extras;
        C0HWX c0hwx = C443700HLh.LIZ;
        c0hwx.LJIILL(getApplicationContext());
        this.b = ToolUtils.LJFF();
        boolean andSetFirstProcess = BaseProvider.getAndSetFirstProcess();
        boolean andSet = d.getAndSet(true);
        final C0HXP c0hxp = (C0HXP) c0hwx.LJIILJJIL();
        c0hxp.getClass();
        C0HTH.LIZ("WidgetDepthsService", "[onFlipperCallback]");
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HXn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this) {
                    if (!c0hxp.LIZJ(this) || !c0hxp.LIZIZ()) {
                        IHostWidgetService hostWidgetService = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration.getHostWidgetService();
                        if (hostWidgetService != null) {
                            C0HTH.LIZ("WidgetDepthsService", "[onFlipperCallback]finish flipper");
                            hostWidgetService.updateWidget();
                        } else {
                            C0HTH.LIZIZ("WidgetDepthsService", "[onFlipperCallback]can't stop flipper because hostWidgetService is null!");
                        }
                    }
                }
            }
        });
        JSONObject processStartInfoObject = PushServiceManager.get().getAliveMonitorService().getProcessStartInfoObject(this);
        C0HTH.LIZLLL("BaseRemoteViewsService", "BaseRemoteViewsService onBind:" + this + " isFirstProcess:" + andSetFirstProcess + " hasLaunchedDepths:" + andSet + " cur_name:" + getClass().getName() + " processStartInfoObject:" + processStartInfoObject);
        if (andSet) {
            C0HTH.LJ("BaseRemoteViewsService", "[BaseRemoteViewsService-onBind]do nothing because hasLaunchedDepths is true");
            return super.onBind(intent);
        }
        if (processStartInfoObject == null) {
            C0HTH.LIZIZ("BaseRemoteViewsService", "[BaseRemoteViewsService-onBind]do nothing because processStartInfoObject is null");
            return super.onBind(intent);
        }
        try {
            String string = JSONObjectProtectorUtils.getString(processStartInfoObject, "start_component");
            if (!TextUtils.equals(string, getClass().getName())) {
                C0HTH.LIZIZ("BaseRemoteViewsService", "[BaseRemoteViewsService-onBind]do nothing because cur is not start_component,startComponent:" + string);
                return super.onBind(intent);
            }
            if (intent != null) {
                extras = intent.getExtras();
            } else {
                extras = null;
            }
            if (extras == null) {
                C0HTH.LIZIZ("BaseRemoteViewsService", "BaseRemoteViewsService onBind bundle is null");
                return super.onBind(intent);
            }
            String string2 = extras.getString("md5");
            if (string2 != null && string2.equals(DigestUtils.md5Hex("com.bytedance.push.alliance"))) {
                LIZ(extras, "widget_flipper", andSetFirstProcess);
                return super.onBind(intent);
            }
            C0HTH.LIZIZ("BaseRemoteViewsService", "BaseRemoteViewsService onBind md5 check not pass");
            return super.onBind(intent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ba.com3.BaseRemoteViewsService", "obi", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZIZ("BaseRemoteViewsService", "[BaseRemoteViewsService-onBind]do nothing because parse  start_component error");
            return super.onBind(intent);
        }
    }

    public final void LIZ(Bundle bundle, String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[initPushAndRedBadge]wakeMethod:");
        sb.append(str);
        sb.append(" isFirstProcess:");
        sb.append(z);
        C0HTH.LIZ("BaseRemoteViewsService", StringBuilderCache.release(sb));
        if (bundle == null) {
            C0HTH.LIZIZ("BaseRemoteViewsService", "BaseRemoteViewsService initPushAndRedBadge bundle null");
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
            jSONObject.put("extra_on_create_timestamp", this.a);
            jSONObject.put("on_start_command_timestamp", this.c);
            jSONObject.put("on_bind_timestamp", this.b);
            jSONObject.put("initiative_alliance_sdk_version_name", passData.e);
            jSONObject.put("initiative_alliance_sdk_version_code", passData.d);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ba.com3.BaseRemoteViewsService", "initPushAndRedBadge", "java/lang/Throwable", ProfileManager.VERSION);
        }
        ((C446540HWf) C443700HLh.LIZ.LJIILIIL()).LJIILIIL(this, passData, wakeUpLog, z, jSONObject, WakeupComponentType.SERVICE);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        final Bundle extras;
        C0HTH.LIZ("BaseRemoteViewsService", "BaseRemoteViewsService.onStartCommand");
        super.onStartCommand(intent, i, i2);
        C443700HLh.LIZ.LJIILL(getApplicationContext());
        this.c = ToolUtils.LJFF();
        final boolean andSetFirstProcess = BaseProvider.getAndSetFirstProcess();
        if (intent != null && (extras = intent.getExtras()) != null) {
            String string = extras.getString("md5");
            if (string != null && string.equals(DigestUtils.md5Hex("com.bytedance.push.alliance"))) {
                C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HW4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.c.LIZ(extras, "start_service", andSetFirstProcess);
                        this.c.getClass();
                    }
                });
            } else {
                C0HTH.LIZIZ("BaseRemoteViewsService", "BaseRemoteViewsService onStartCommand md5 check not pass");
            }
        } else {
            C0HTH.LIZIZ("BaseRemoteViewsService", "BaseRemoteViewsService onStartCommand bundle is null");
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
