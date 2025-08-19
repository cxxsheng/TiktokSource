package X;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HYq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447170HYq extends BaseJson implements C0HWZ, Observer, Handler.Callback {
    public C447210HYu b;
    public Context c;
    public long d;
    public String e;
    public long f;
    public volatile boolean g;
    public VirtualDisplay j;
    public final AtomicBoolean a = new AtomicBoolean(false);
    public volatile boolean h = true;
    public boolean i = false;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LJJ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final void LJJIII() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[startUDInternal]mUdActionName:");
        sb.append(this.e);
        C0HTH.LIZ("UnDozeServiceImpl", StringBuilderCache.release(sb));
        if (this.j == null) {
            this.j = ((DisplayManager) this.c.getSystemService(DisplayManager.class)).createVirtualDisplay(this.e, 1, 1, 1, null, 0);
            C440770HAa.LIZJ().LIZLLL(new RunnableC447180HYr(this, null, null));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[startUDInternal]stop ud after ");
            sb2.append(this.b.LIZIZ);
            C0HTH.LIZ("UnDozeServiceImpl", StringBuilderCache.release(sb2));
            this.d = System.currentTimeMillis();
            C440770HAa.LIZJ().a.sendEmptyMessageDelayed(20241017, this.b.LIZIZ);
            return;
        }
        C0HTH.LIZ("UnDozeServiceImpl", "[startUDInternal]do nothing because virtualDisplay is not null");
    }

    public final String LJJII(C447220HYv c447220HYv) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[sendLoopUnDozeMessage]cur index:");
        sb.append(c447220HYv.LJ);
        C0HTH.LIZ("UnDozeServiceImpl", StringBuilderCache.release(sb));
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(C0HAY.LIZ.getContentResolver(), Uri.parse(c447220HYv.LIZ), null, null, null, null);
            WeakHandler weakHandler = C440770HAa.LIZJ().a;
            weakHandler.sendMessageDelayed(weakHandler.obtainMessage(20250415, c447220HYv), c447220HYv.LIZJ);
            return ProfileManager.VERSION;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.undoze.UnDozeServiceImpl", "sendLoopUnDozeMessage", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[sendLoopUnDozeMessage]exception:");
            sb2.append(th.getLocalizedMessage());
            C0HTH.LIZ("UnDozeServiceImpl", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("exception:");
            sb3.append(th.getLocalizedMessage());
            String strRelease = StringBuilderCache.release(sb3);
            long j = c447220HYv.LIZIZ;
            long j2 = c447220HYv.LIZJ;
            LJJI(strRelease, c447220HYv.LIZLLL, j * j2, c447220HYv.LJ * j2, false, c447220HYv.LIZ);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("exception:");
            sb4.append(th.getLocalizedMessage());
            return StringBuilderCache.release(sb4);
        }
    }

    public final boolean LJJ(Message message) throws JSONException {
        String str;
        int i = message.what;
        boolean z = true;
        if (i == 20241014) {
            boolean zLIZLLL = C0HBG.LIZLLL();
            long j = C0HBG.LIZ().b;
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[disableReportTerminateEvent]inBackGround:");
            sb.append(zLIZLLL);
            sb.append(" backGroundTime:");
            sb.append(j);
            sb.append(" backGroundDuration:");
            sb.append(jCurrentTimeMillis);
            C0HTH.LIZLLL("UnDozeServiceImpl", StringBuilderCache.release(sb));
            if (this.h && j > 0 && jCurrentTimeMillis >= this.f) {
                this.g = true;
            } else {
                this.g = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[disableReportTerminateEvent]set mDisableTerminateEvent:");
            sb2.append(this.g);
            C0HTH.LIZLLL("UnDozeServiceImpl", StringBuilderCache.release(sb2));
            return true;
        }
        if (i == 20241017) {
            C0HTH.LIZ("UnDozeServiceImpl", "stop UD because MSG_CANCEL_UN_DOZE");
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.d;
            if (jCurrentTimeMillis2 <= this.b.LIZIZ + 500) {
                z = false;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("UDDuration:");
            sb3.append(jCurrentTimeMillis2);
            sb3.append(" UDTime:");
            sb3.append(this.b.LIZIZ);
            sb3.append(" timeOut:");
            sb3.append(z);
            C0HTH.LIZ("UnDozeServiceImpl", StringBuilderCache.release(sb3));
            boolean z2 = !z;
            if (z) {
                str = "time out";
            } else {
                str = "success";
            }
            LJJIIJZLJL(this.b.LIZIZ, jCurrentTimeMillis2, str, z2);
        } else if (i == 20250415) {
            C0HTH.LIZ("UnDozeServiceImpl", "handle msg loop ud doze");
            C447220HYv c447220HYv = (C447220HYv) message.obj;
            if (c447220HYv != null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("hasExecuteLoopCnt:");
                sb4.append(c447220HYv.LJ);
                sb4.append(" loopCnt:");
                sb4.append(c447220HYv.LIZIZ);
                C0HTH.LIZ("UnDozeServiceImpl", StringBuilderCache.release(sb4));
                int i2 = c447220HYv.LJ;
                if (i2 < c447220HYv.LIZIZ) {
                    c447220HYv.LJ = i2 + 1;
                    LJJII(c447220HYv);
                    return false;
                }
                C0HTH.LIZ("UnDozeServiceImpl", "finished loop ud");
                long j2 = c447220HYv.LIZIZ;
                long j3 = c447220HYv.LIZJ;
                LJJI("to max loop cnt", c447220HYv.LIZLLL, j2 * j3, c447220HYv.LJ * j3, true, c447220HYv.LIZ);
                return false;
            }
        }
        return false;
    }

    public final void LJJIIJ(Context context) {
        if (!this.a.compareAndSet(false, true)) {
            C0HTH.LIZ("UnDozeServiceImpl", "[startUD]repeat start,do nothing");
            return;
        }
        C0HTH.LIZ("UnDozeServiceImpl", "[startUD]");
        C447190HYs c447190HYsLLD = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZLLL(context).LLD();
        if (c447190HYsLLD == null) {
            C0HTH.LIZ("UnDozeServiceImpl", "[startUD]do nothing because unDozeSettings is null");
            return;
        }
        if (!c447190HYsLLD.LIZ) {
            C0HTH.LIZ("UnDozeServiceImpl", "[startUD]do nothing because enableVvUD is false");
            return;
        }
        Map<String, C447210HYu> map = c447190HYsLLD.LIZJ;
        if (map != null && !map.isEmpty()) {
            String strLJIIJ = ToolUtils.LJIIJ(context);
            C447210HYu c447210HYu = c447190HYsLLD.LIZJ.get(strLJIIJ);
            if (c447210HYu == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[startUD]do nothing because curProcessUDProcessSettings is null,curProcessNameSuffix:");
                sb.append(strLJIIJ);
                C0HTH.LIZ("UnDozeServiceImpl", StringBuilderCache.release(sb));
                return;
            }
            if (!c447210HYu.LIZ) {
                C0HTH.LIZ("UnDozeServiceImpl", "[startUD]do nothing because curProcessUDProcessSettings.enableVvUDoze is false");
                return;
            }
            if (c447210HYu.LIZIZ <= 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[startUD]do nothing because curProcessUDProcessSettings.UDTime is invalid:");
                sb2.append(c447210HYu.LIZIZ);
                C0HTH.LIZ("UnDozeServiceImpl", StringBuilderCache.release(sb2));
                return;
            }
            this.i = c447190HYsLLD.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[startUD]mOptTerminateReport:");
            sb3.append(this.i);
            C0HTH.LIZ("UnDozeServiceImpl", StringBuilderCache.release(sb3));
            if (this.i) {
                this.f = PushServiceManager.get().getIPushStatisticsExternalService().getValidDeviceDozeDuration(this.c);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[startUD]ValidDeviceDozeDuration:");
                sb4.append(this.f);
                C0HTH.LIZ("UnDozeServiceImpl", StringBuilderCache.release(sb4));
                if (this.f <= 0) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("[startUD]do nothing because deviceDozeDuration is invalid:");
                    sb5.append(this.f);
                    C0HTH.LIZ("UnDozeServiceImpl", StringBuilderCache.release(sb5));
                    return;
                }
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("ud_depths_");
            sb6.append(strLJIIJ);
            this.e = StringBuilderCache.release(sb6);
            this.c = context;
            this.b = c447210HYu;
            if (this.i) {
                C440770HAa.LIZJ().LIZ(this);
            }
            if (C0HBG.LIZLLL()) {
                C0HTH.LIZ("UnDozeServiceImpl", "[startUD]startUDInternal because cur is in background");
                if (this.i) {
                    long j = C0HBG.LIZ().b;
                    long jCurrentTimeMillis = System.currentTimeMillis() - j;
                    if (j == 0) {
                        C440770HAa.LIZJ().a.sendEmptyMessageDelayed(20241014, this.f);
                    } else if (this.f > jCurrentTimeMillis) {
                        C440770HAa.LIZJ().a.sendEmptyMessageDelayed(20241014, this.f - jCurrentTimeMillis);
                    } else {
                        C440770HAa.LIZJ().a.sendEmptyMessage(20241014);
                    }
                }
                LJJIII();
            } else {
                C0HTH.LIZ("UnDozeServiceImpl", "[startUD]wait for app to background to startUDInternal");
            }
            C0HBG.LIZ().addObserver(this);
            return;
        }
        C0HTH.LIZ("UnDozeServiceImpl", "[startUD]do nothing because UDProcessSettings is null");
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        this.h = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[update]isInBackGround:");
        sb.append(this.h);
        C0HTH.LIZ("UnDozeServiceImpl", StringBuilderCache.release(sb));
        if (this.h) {
            C0HTH.LIZ("UnDozeServiceImpl", "[appStatusUpdate]from foreground to background,startUDInternal");
            if (this.i) {
                C440770HAa.LIZJ().a.sendEmptyMessageDelayed(20241014, this.f);
            }
            LJJIII();
            return;
        }
        if (this.i) {
            QmiHandler.removeMessages2(C440770HAa.LIZJ().a, 20241014);
            C0HTH.LIZLLL("UnDozeServiceImpl", "[disableReportTerminateEvent]set mDisableTerminateEvent to false because app to foreground");
            this.g = false;
        }
        C0HTH.LIZ("UnDozeServiceImpl", "[appStatusUpdate]from background to foreground");
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HYw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.LJJIIJZLJL(-1L, -1L, "app to foreground", true);
            }
        });
    }

    public final String LJJIIZ(String str, JSONObject jSONObject) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[tryUDTargetApp]extraConfig:");
        sb.append(jSONObject);
        C0HTH.LIZLLL("UnDozeServiceImpl", StringBuilderCache.release(sb));
        if (jSONObject == null) {
            C0HTH.LIZLLL("UnDozeServiceImpl", "[tryUDTargetApp]do nothing because extraConfig is null");
            return "extraConfig is null";
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ud_config");
        if (jSONObjectOptJSONObject == null) {
            C0HTH.LIZLLL("UnDozeServiceImpl", "[tryUDTargetApp]do nothing because udConfigObj is null");
            return "udConfigObj is null";
        }
        C447220HYv c447220HYv = (C447220HYv) C0HW1.LIZ(C447220HYv.class, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
        if (c447220HYv != null && !TextUtils.isEmpty(c447220HYv.LIZ) && c447220HYv.LIZIZ != 0 && c447220HYv.LIZJ != 0) {
            C0HTH.LIZLLL("UnDozeServiceImpl", "[tryUDTargetApp]execute");
            C440770HAa.LIZJ().LIZ(this);
            String strLJJII = LJJII(c447220HYv);
            c447220HYv.LIZLLL = str;
            C440770HAa.LIZJ().LIZLLL(new RunnableC447180HYr(this, str, c447220HYv.LIZ));
            return strLJJII;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[tryUDTargetApp]do nothing because loopUnDozeConfig is invalid,extraConfig:");
        sb2.append(jSONObject);
        C0HTH.LIZLLL("UnDozeServiceImpl", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("loopUnDozeConfig is invalid:");
        sb3.append(jSONObjectOptJSONObject);
        return StringBuilderCache.release(sb3);
    }

    public final void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIsDebugMode) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[monitorEvent]report event:");
            sb.append(str);
            C0HTH.LIZ("UnDozeServiceImpl", StringBuilderCache.release(sb));
            PushServiceManager.get().getPushExternalService().getMultiProcessEventSenderService().onEventV3(str, jSONObject);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[monitorEvent]report monitor:");
        sb2.append(str);
        C0HTH.LIZ("UnDozeServiceImpl", StringBuilderCache.release(sb2));
        PushServiceManager.get().getPushExternalService().getIMultiProcessMonitor().monitorEvent(str, jSONObject, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL(long r20, long r22, java.lang.String r24, boolean r25) throws org.json.JSONException {
        /*
            r19 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[stopUDInternal]virtualDisplay:"
            r1.append(r0)
            r10 = r19
            android.hardware.display.VirtualDisplay r0 = r10.j
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = "UnDozeServiceImpl"
            X.C0HTH.LIZ(r2, r0)
            X.0HAa r0 = X.C440770HAa.LIZJ()
            com.bytedance.common.utility.collection.WeakHandler r1 = r0.a
            r0 = 20241017(0x134da79, float:3.3217525E-38)
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r1, r0)
            android.hardware.display.VirtualDisplay r0 = r10.j
            if (r0 == 0) goto L7c
            r12 = 0
            r15 = r22
            r17 = r25
            r13 = r20
            r11 = r24
            r18 = r12
            r10.LJJI(r11, r12, r13, r15, r17, r18)
            java.lang.String r0 = "[stopUDInternal]stop now"
            X.C0HTH.LIZ(r2, r0)
            android.hardware.display.VirtualDisplay r6 = r10.j
            r2 = 102103(0x18ed7, float:1.43077E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L7d
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L7d
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r9.<init>(r1, r0)
            r0 = -1856343357(0xffffffff915a72c3, float:-1.7232531E-28)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 102103(0x18ed7, float:1.43077E-40)
            java.lang.String r4 = "android/hardware/display/VirtualDisplay"
            java.lang.String r5 = "release"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L7d
        L79:
            r0 = 0
            r10.j = r0
        L7c:
            return
        L7d:
            r6.release()
            goto L79
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C447170HYq.LJJIIJZLJL(long, long, java.lang.String, boolean):void");
    }

    public final void LJJI(String str, String str2, long j, long j2, boolean z, String str3) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onUDResult]success:");
        sb.append(z);
        sb.append(" udFinishReason:");
        sb.append(str);
        C0HTH.LIZ("UnDozeServiceImpl", StringBuilderCache.release(sb));
        final JSONObject jSONObject = new JSONObject();
        add(jSONObject, "process", ToolUtils.LJIIJ(this.c));
        add(jSONObject, "result", z);
        add(jSONObject, "finish_reason", str);
        add(jSONObject, "ud_time", j);
        add(jSONObject, "ud_duration", j2);
        add(jSONObject, "opt_terminate_report", this.i);
        add(jSONObject, "device_doze_duration", this.f);
        if (!TextUtils.isEmpty(str2)) {
            add(jSONObject, "target_pkg", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            add(jSONObject, "target_uri", str3);
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
            monitorEvent("ud_finish_event", jSONObject, null, null);
        } else {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HYt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.monitorEvent("ud_finish_event", jSONObject, null, null);
                }
            });
        }
    }
}
