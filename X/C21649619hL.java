package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.applog.priority.PriorityWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.priority.PriorityCallbackImpl;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19hL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21649619hL extends TransmitThread implements DeviceRegisterManager.OnDeviceConfigUpdateListener {
    public CallbackRunnable _d_p;
    public boolean u;
    public final /* synthetic */ AppLog v;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public final void LIZLLL() throws JSONException {
        C21650919hY c21650919hYPoll;
        String str;
        DeviceRegisterManager.getOldApi().LJJII(this);
        if (!this.v.setupLogReaper()) {
            return;
        }
        this.v.ensureHeaderCopy();
        if (AppLog.isGroupPriorityEnable()) {
            Context context = this.v.mContext;
            String strValueOf = String.valueOf(AppLog.getAppId());
            if (AppLog.APPLOG_URL().length > 0) {
                str = AppLog.APPLOG_URL()[0];
            } else {
                str = "";
            }
            AppLog.priorityWrapper = new PriorityWrapper(context, strValueOf, str, C21655719iK.LJ(), new PriorityCallbackImpl(this.v.mContext));
            if (AppLog.sGroupPriorityAutoStartEnable) {
                AppLog.priorityWrapper.LIZLLL();
            }
        }
        this.v.checkSessionEnd();
        while (true) {
            synchronized (this.v.mQueue) {
                if (!AppLog.sStopped) {
                    if (this.v.mQueue.isEmpty()) {
                        try {
                            if (this.u) {
                                AppLog appLog = this.v;
                                appLog.mQueue.wait(appLog.mSessionInterval);
                            } else {
                                this.v.mQueue.wait();
                            }
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.app43", "com_ss_android_common_applog_AppLog$ActionReaper_fork_by_async_run", "java/lang/InterruptedException", ProfileManager.VERSION);
                        }
                        if (!AppLog.sStopped) {
                            if (!this.v.mQueue.isEmpty()) {
                                c21650919hYPoll = this.v.mQueue.poll();
                            } else {
                                c21650919hYPoll = null;
                            }
                        } else {
                            return;
                        }
                    } else {
                        c21650919hYPoll = this.v.mQueue.poll();
                    }
                } else {
                    return;
                }
            }
            if (c21650919hYPoll != null) {
                this.v.processItem(c21650919hYPoll);
                this.u = true;
            } else if (this.u) {
                this.u = false;
                this.v.checkSessionEnd();
            }
            this.v.tryUpdateConfig(true, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21649619hL(AppLog appLog) {
        super("ActionReaper");
        this.v = appLog;
    }

    @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
    public final void onDidLoadLocally(boolean z) {
        synchronized (AppLog.class) {
            AppLog.sHasLoadDid = true;
            if (AppLog.sPendingActiveUser) {
                AppLog.activeUserInvokeInternal(this.v.mContext);
            }
        }
    }

    @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
    public final void onRemoteConfigUpdate(boolean z, boolean z2) throws JSONException {
        AppLog appLog = this.v;
        if (appLog.mHasUpdateConfig) {
            appLog.mHasUpdateConfig = false;
        } else if (z && AppLog.sInitGuard) {
            this.v.tryUpdateConfig(false, true, z2);
        }
    }

    @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
    public final void onDeviceRegistrationInfoChanged(String str, String str2) throws JSONException {
        C21650919hY c21650919hY = new C21650919hY(AppLog.ActionQueueType.DEVICE_ID_UPDATE);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_id", str);
            jSONObject.put("install_id", str2);
            c21650919hY.LIZIZ = jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.app43", "odevreg6icha1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.v.enqueue(c21650919hY);
        this.v.mHasUpdateConfig = true;
    }
}
