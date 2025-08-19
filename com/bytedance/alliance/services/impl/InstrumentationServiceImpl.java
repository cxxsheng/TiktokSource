package com.bytedance.alliance.services.impl;

import X.C0H8X;
import X.C0HBG;
import X.C0HTH;
import X.C0HWM;
import X.C0HWX;
import X.C440770HAa;
import X.C440850HAi;
import X.C443700HLh;
import X.C446900HXp;
import X.C446920HXr;
import X.C446960HXv;
import X.C449310Hcs;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.alliance.bean.PassData;
import com.bytedance.alliance.bean.WakeUpLog;
import com.bytedance.alliance.services.interfaze.IInstrumentationService;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Map;
import java.util.Observer;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class InstrumentationServiceImpl extends C449310Hcs implements IInstrumentationService, Handler.Callback {
    public C446920HXr mAppAliveInfoModel;
    public Observer mAppStatusObserver;
    public Context mContext;
    public boolean mHasStarted;
    public C446900HXp mInstrumentationMonitorSettingsModel;
    public String mMainProcessPid;
    public String mSelfAction;
    public final String TAG = "InstrumentationServiceImpl";
    public final int MSG_WHAT_SAVE_ALIVE_TIMESTAMP = 7201354;
    public final String KEY_ALLIANCE_STICK_EXTRA = "alliance_stick_extra";
    public final String KEY_LAST_ALIVE_TIME = "last_active_time";
    public final String KEY_ACTION_SUFFIX = ".alliance.stick";
    public C440850HAi mDeviceKeyReceiver = new C440850HAi(this);

    private void saveAliveTimeStamp() {
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_bytedance_alliance_services_impl_InstrumentationServiceImpl_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // com.bytedance.android.service.manager.alliance.ICommonInstrumentation
    public IBinder getBinder() {
        return this.mActivityManagerRemoteBinder;
    }

    @Override // com.bytedance.android.service.manager.alliance.ICommonInstrumentation
    public int getStartInstrumentationFlag() {
        return this.mStartInstrumentationFlag;
    }

    @Override // com.bytedance.android.service.manager.alliance.ICommonInstrumentation
    public void initInstrumentation() {
        initInstrumentationInternal();
    }

    public void startMonitor() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startMonitor: mHasStarted is ");
        sb.append(this.mHasStarted);
        C0HTH.LIZ("InstrumentationServiceImpl", StringBuilderCache.release(sb));
        if (this.mHasStarted) {
            return;
        }
        this.mHasStarted = true;
    }

    public boolean com_bytedance_alliance_services_impl_InstrumentationServiceImpl_fork_by_async_handleMessage(Message message) {
        if (message.what != 7201354) {
            return false;
        }
        saveAliveTimeStamp();
        return true;
    }

    @Override // com.bytedance.alliance.services.interfaze.IInstrumentationService
    public void startInstrumentationMonitor(final Context context) {
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HYT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.startInstrumentationMonitorInternal(context);
            }
        });
    }

    @Override // com.bytedance.alliance.services.interfaze.IInstrumentationService
    public void onInstrumentationCreate(Context context) {
        this.mContext = context;
        C0HWX c0hwx = C443700HLh.LIZ;
        this.mInstrumentationMonitorSettingsModel = ((C0HWM) c0hwx.LJIIJJI()).LIZLLL(this.mContext).LJL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onInstrumentationCreate]mInstrumentationMonitorSettingsModel.enableMonitor is ");
        sb.append(this.mInstrumentationMonitorSettingsModel.b);
        C0HTH.LIZ("InstrumentationServiceImpl", StringBuilderCache.release(sb));
        if (this.mInstrumentationMonitorSettingsModel.b) {
            final C446920HXr c446920HXrLJIIJ = ((C0HWM) c0hwx.LJIIJJI()).LIZJ(this.mContext).LJIIJ();
            String packageName = context.getPackageName();
            Iterator<ActivityManager.RunningAppProcessInfo> it = ToolUtils.LJIILLIIL().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (TextUtils.equals(next.processName, packageName)) {
                    this.mMainProcessPid = String.valueOf(next.pid);
                    break;
                }
            }
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HXq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C446920HXr c446920HXr = c446920HXrLJIIJ;
                    String str = this.b.mMainProcessPid;
                    Map<String, C0HY2> map = c446920HXr.a;
                    if (map != null && ((ConcurrentHashMap) map).size() != 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[getLastAppAliveInfo] cur app's MainProcessPid is ");
                        sb2.append(str);
                        sb2.append(" mItemDataMap is ");
                        sb2.append(c446920HXr.a);
                        C0HZA.LIZIZ("AppAliveInfoModel", StringBuilderCache.release(sb2));
                        for (Map.Entry entry : ((ConcurrentHashMap) c446920HXr.a).entrySet()) {
                            if (TextUtils.isEmpty(str) || !TextUtils.equals((CharSequence) entry.getKey(), str)) {
                                C0HY2 c0hy2 = (C0HY2) entry.getValue();
                                if (c0hy2 != null) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("lastAppAliveInfo is ");
                                    JSONObject jSONObject = new JSONObject();
                                    c0hy2.add(jSONObject, "last_alive_time", c0hy2.a);
                                    c0hy2.add(jSONObject, "last_is_fore_ground", c0hy2.b);
                                    sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                    C0HTH.LIZ("InstrumentationServiceImpl", StringBuilderCache.release(sb3));
                                    long jCurrentTimeMillis = System.currentTimeMillis() - c0hy2.a;
                                    if (c0hy2.b || jCurrentTimeMillis < this.b.mInstrumentationMonitorSettingsModel.d) {
                                        ((C0HWL) C443700HLh.LIZ.LJII()).LJIIL(jCurrentTimeMillis, c0hy2.b);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            });
        }
    }

    public void startInstrumentationMonitorInternal(Context context) {
        if (ToolUtils.LJJIFFI(context)) {
            this.mContext = context;
            C0HWX c0hwx = C443700HLh.LIZ;
            C446900HXp c446900HXpLJL = ((C0HWM) c0hwx.LJIIJJI()).LIZLLL(this.mContext).LJL();
            this.mInstrumentationMonitorSettingsModel = c446900HXpLJL;
            if (!c446900HXpLJL.a || !TextUtils.isEmpty(this.mSelfAction)) {
                return;
            }
            C0HTH.LIZ("InstrumentationServiceImpl", "startInstrumentationMonitor");
            this.mMainProcessPid = String.valueOf(Process.myPid());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mContext.getPackageName());
            sb.append(".alliance.stick");
            this.mSelfAction = C0H8X.LIZ(StringBuilderCache.release(sb));
            PushCommonSupport.getInstance().getIPushCommonConfiguration().registerReceiver(this.mContext, this.mDeviceKeyReceiver, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            C440770HAa.LIZJ().LIZ(this);
            this.mAppAliveInfoModel = ((C0HWM) c0hwx.LJIIJJI()).LIZJ(this.mContext).LJIIJ();
            this.mAppStatusObserver = new C446960HXv(this);
            C0HBG.LIZ().addObserver(this.mAppStatusObserver);
            if (!C0HBG.LIZLLL()) {
                C0HTH.LIZ("InstrumentationServiceImpl", "cur is foreground,startMonitor");
                startMonitor();
            }
        }
    }

    @Override // com.bytedance.android.service.manager.alliance.ICommonInstrumentation
    public boolean startInstrumentation(ComponentName componentName, Bundle bundle) {
        return startInstrumentation(componentName, bundle, 1);
    }

    @Override // com.bytedance.alliance.services.interfaze.IInstrumentationService
    public String getPartnerAllianceStick(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".alliance.stick");
        String strLIZ = C0H8X.LIZ(StringBuilderCache.release(sb));
        Intent intentRegisterReceiver = PushCommonSupport.getInstance().getIPushCommonConfiguration().registerReceiver(context, null, new IntentFilter(strLIZ));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getPartnerAllianceStick for ");
        sb2.append(str);
        sb2.append(" action is ");
        sb2.append(strLIZ);
        sb2.append(" intent is ");
        sb2.append(intentRegisterReceiver);
        C0HTH.LIZ("InstrumentationServiceImpl", StringBuilderCache.release(sb2));
        if (intentRegisterReceiver == null) {
            return null;
        }
        String stringExtra = intentRegisterReceiver.getStringExtra("alliance_stick_extra");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getPartnerAllianceStick for ");
        sb3.append(str);
        sb3.append(" allianceStickExtra is ");
        sb3.append(stringExtra);
        C0HTH.LIZ("InstrumentationServiceImpl", StringBuilderCache.release(sb3));
        return stringExtra;
    }

    @Override // com.bytedance.alliance.services.interfaze.IInstrumentationService, com.bytedance.android.service.manager.alliance.ICommonInstrumentation
    public boolean startInstrumentation(ComponentName componentName, Bundle bundle, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startInstrumentation:");
        sb.append(componentName.toString());
        C0HTH.LIZ("InstrumentationServiceImpl", StringBuilderCache.release(sb));
        initInstrumentation();
        IBinder iBinder = this.mActivityManagerRemoteBinder;
        if (iBinder != null && this.mStartInstrumentationFlag > 0) {
            if (isAndroidOHigher()) {
                return startInstrumentationO(iBinder, componentName, null, 0, bundle, null, null, 0, null, i);
            }
            if (isAndroidLHigher()) {
                return startInstrumentationL(iBinder, componentName, null, 0, bundle, null, null, 0, null, i);
            }
            throw new UnsupportedOperationException("< android 5.0 not support");
        }
        return false;
    }

    @Override // com.bytedance.alliance.services.interfaze.IInstrumentationService
    public boolean startInstrumentation(Context context, ComponentName componentName, Bundle bundle, int i, int i2) {
        boolean zStartInstrumentation;
        if ((i & 1) == 1) {
            C0HTH.LIZ("InstrumentationServiceImpl", "startInstrumentation by context");
            zStartInstrumentation = context.startInstrumentation(componentName, null, bundle);
        } else {
            zStartInstrumentation = false;
        }
        if ((i & 2) == 2 && !zStartInstrumentation) {
            C0HTH.LIZ("InstrumentationServiceImpl", "startInstrumentation by binder call");
            return startInstrumentation(componentName, bundle, i2);
        }
        return zStartInstrumentation;
    }

    @Override // com.bytedance.alliance.services.interfaze.IInstrumentationService
    public void adjustProcessAdj(Context context, PassData passData, WakeUpLog wakeUpLog, boolean z, JSONObject jSONObject, boolean z2) {
        if (!z) {
            C0HTH.LIZ("InstrumentationServiceImpl", "[adjustProcessAdj] isFirstProcess is false so not adjustProcessAdj");
            return;
        }
        if (!passData.l) {
            C0HTH.LIZ("InstrumentationServiceImpl", "[adjustProcessAdj] needImproveProcessAdj is false so not adjustProcessAdj");
            return;
        }
        Boolean boolLJJII = ToolUtils.LJJII(context);
        if (boolLJJII != null && boolLJJII.booleanValue()) {
            if (this.mActivityManagerRemoteBinder != null && this.mStartInstrumentationFlag > 0) {
                return;
            }
            C0HTH.LIZ("InstrumentationServiceImpl", "[adjustProcessAdj] mActivityManagerRemoteBinder is null so not adjustProcessAdj");
            return;
        }
        C0HTH.LIZ("InstrumentationServiceImpl", "[adjustProcessAdj] main process is started so not adjustProcessAdj");
    }
}
