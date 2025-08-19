package X;

import android.content.Context;
import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.pull.PullConfiguration;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.model.Result;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.interfaze.ApiCallback;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.pull.PullScene;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.ttm.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451650Hge implements InterfaceC450500Hen, WeakHandler.IHandler, Observer {
    public WeakHandler a;
    public PthreadHandlerThreadV2 b;
    public boolean c;
    public long d;
    public long e;
    public long f;
    public PullConfiguration g;
    public long h;
    public Map<Long, JSONObject> o;
    public boolean p;
    public boolean q;
    public final AtomicBoolean i = new AtomicBoolean(false);
    public final AtomicBoolean j = new AtomicBoolean(false);
    public final AtomicBoolean k = new AtomicBoolean(false);
    public final AtomicBoolean l = new AtomicBoolean(false);
    public final Set<WeakReference<InterfaceC451870Hh0>> r = new HashSet();

    /* renamed from: m, reason: collision with root package name */
    public final List<C451740Hgn> f1592m = new ArrayList();
    public final List<JSONObject> n = new ArrayList();

    @Override // X.InterfaceC450500Hen
    public final /* synthetic */ void LIZLLL(Context context, int i, PullScene pullScene) {
        C451820Hgv.LIZ(i, pullScene);
    }

    @Override // X.InterfaceC450500Hen
    public final PullConfiguration LIZ() {
        return this.g;
    }

    @Override // X.InterfaceC450500Hen
    public final long LIZIZ() {
        return this.h;
    }

    @Override // X.InterfaceC450500Hen
    public final void LIZJ() {
        C450470Hek.LIZIZ("V2PullServiceImpl", "[requestLocalPush]do nothing  because v2 pull not support");
    }

    @Override // X.InterfaceC450500Hen
    public final void initOnApplication() {
        if (this.j.compareAndSet(false, true)) {
            PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
            String strLJIIIIZZ = ToolUtils.LJIIIIZZ(pushCommonConfiguration.mApplication);
            this.p = ToolUtils.LJJIIZ(pushCommonConfiguration.mApplication);
            boolean zLJJIFFI = ToolUtils.LJJIFFI(pushCommonConfiguration.mApplication);
            this.q = zLJJIFFI;
            if (!this.p && !zLJJIFFI) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init for ");
                sb.append(strLJIIIIZZ);
                sb.append(" process, not worker or smp , do nothing");
                C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb));
                return;
            }
            final ProcessEnum processEnumLJII = ToolUtils.LJII(pushCommonConfiguration.mApplication);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initOnApplication on ");
            sb2.append(processEnumLJII.processSuffix);
            sb2.append(" process");
            C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb2));
            C0HD7.LIZ(new Runnable() { // from class: X.0Hez
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    String strLIZ = C441120HBj.LIZIZ().LIZ();
                    if (!TextUtils.isEmpty(strLIZ)) {
                        C451650Hge c451650Hge = this.b;
                        if (c451650Hge.q) {
                            String str = processEnumLJII.processSuffix;
                            if (c451650Hge.p) {
                                i = 2;
                            } else {
                                i = 1;
                            }
                            PullConfiguration pullConfiguration = new PullConfiguration(str, i, strLIZ);
                            pullConfiguration.setIsActive(true);
                            this.b.start(pullConfiguration);
                        }
                    }
                }
            });
        }
    }

    public final void LJ(boolean z) {
        synchronized (this.r) {
            Iterator it = ((HashSet) this.r).iterator();
            while (it.hasNext()) {
                InterfaceC451870Hh0 interfaceC451870Hh0 = (InterfaceC451870Hh0) ((WeakReference) it.next()).get();
                if (interfaceC451870Hh0 != null) {
                    interfaceC451870Hh0.onResult(z);
                }
            }
            ((HashSet) this.r).clear();
        }
    }

    @Override // X.InterfaceC450500Hen
    public final void requestAndShowContent(final String str) {
        InterfaceC451870Hh0 interfaceC451870Hh0 = new InterfaceC451870Hh0() { // from class: X.0Hgq
            @Override // X.InterfaceC451870Hh0
            public final void onResult(boolean z) {
                C451650Hge c451650Hge = this.LIZ;
                String str2 = str;
                c451650Hge.getClass();
                if (z) {
                    C450470Hek.LIZIZ("V2PullServiceImpl", "[requestAndShowContent]init success");
                    if (!((C450450Hei) C450450Hei.LIZ()).LJ().LJJIII().LIZJ.contains("host_invoke")) {
                        C450470Hek.LIZIZ("V2PullServiceImpl", "[requestAndShowContent]do nothing because pullSettings$allowSceneList not contains host invoke");
                        return;
                    }
                    if (!((C450450Hei) C450450Hei.LIZ()).LJ().LJJIII().LIZLLL.contains(str2)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[requestAndShowContent]do nothing because pullSettings$allowBranchScene not contains ");
                        sb.append(str2);
                        C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb));
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[requestAndShowContent]send MSG_TRIGGER_PULL_FROM_HOST for ");
                    sb2.append(str2);
                    C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb2));
                    c451650Hge.a.sendMessage(c451650Hge.a.obtainMessage(10072, str2));
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[requestAndShowContent]can't start pull for ");
                sb3.append(str2);
                sb3.append(" because pullService init failed");
                C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb3));
            }
        };
        if (this.a != null) {
            interfaceC451870Hh0.onResult(true);
            return;
        }
        synchronized (this.r) {
            ((HashSet) this.r).add(new WeakReference(interfaceC451870Hh0));
        }
    }

    public final void LJIIIIZZ(JSONObject jSONObject) throws JSONException {
        long jOptLong = jSONObject.optLong("arrive_time");
        int iOptInt = jSONObject.optInt("valid_interval_in_second") * 1000;
        if (iOptInt + jOptLong < System.currentTimeMillis()) {
            C450470Hek.LIZ("V2PullServiceImpl", "localPush  not show in " + this.g.getProcessName() + " process because cur message is expired! arriveTimeForLocalPush is " + jOptLong + " validIntervalInMill is " + iOptInt);
        } else {
            if (this.g.getSceneId() == 2) {
                String strOptString = jSONObject.optString("notify_channel");
                String strCheckAndGetValidChannelId = PushServiceManager.get().getPushExternalService().checkAndGetValidChannelId(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication, strOptString);
                if (!TextUtils.equals(strCheckAndGetValidChannelId, strOptString)) {
                    C450470Hek.LIZ("V2PullServiceImpl", "update local push channel id from " + strOptString + " to " + strCheckAndGetValidChannelId);
                    try {
                        jSONObject.put("notify_channel", strCheckAndGetValidChannelId);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.pul.mo.PullBody", "setChannelIdForLocalPush", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("pull_id", this.h);
                jSONObject2.put("request_id", jSONObject.optLong("request_id"));
                jSONObject2.put("ab_version", ((C450450Hei) C450450Hei.LIZ()).LJ().getAbVersion());
                C450470Hek.LIZIZ("V2PullServiceImpl", "showLocalPushInternalNow in " + this.g.getProcessName() + " process , pushBodyJsonObject is " + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                C451630Hgc.LIZ(jSONObject, jSONObject2);
                PushServiceManager.get().getPushExternalService().getPushSdkMonitorService().onContentShow("post_compose", "local_push", this.g.getSceneId());
                PushServiceManager.get().getPushExternalService().showPush(jSONObject, 2, null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.pul.sup.im.v2p", "slocpusint1now", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        long jOptLong2 = jSONObject.optLong("next_rule_id");
        long jOptLong3 = jSONObject.optLong("next_push_show_interval");
        JSONObject jSONObject3 = (JSONObject) ((HashMap) this.o).get(Long.valueOf(jOptLong2));
        if (jSONObject3 == null) {
            return;
        }
        Message messageObtainMessage = this.a.obtainMessage(10070, jSONObject3);
        C450470Hek.LIZIZ("V2PullServiceImpl", "show local push in " + this.g.getProcessName() + " process after " + jOptLong3 + " mill for " + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        this.a.sendMessageDelayed(messageObtainMessage, jOptLong3);
    }

    public final void LJIIJ(JSONObject jSONObject) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try showLocalPush in ");
        sb.append(this.g.getProcessName());
        sb.append(" process ,pushBodyJsonObject is  ");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb));
        int iOptInt = jSONObject.optInt("show_interval_after_background_in_second");
        if (iOptInt == -1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("localPush tryShow in ");
            sb2.append(this.g.getProcessName());
            sb2.append(" process because cur localPush allow tryShow on foreground");
            C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb2));
            LJIIIIZZ(jSONObject);
            return;
        }
        long j = iOptInt * 1000;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("localPush tryShow in ");
        sb3.append(this.g.getProcessName());
        sb3.append(" process, showIntervalAfterBackgroundInMill is ");
        sb3.append(j);
        sb3.append(" mill , mIsInBackGround is ");
        sb3.append(this.c);
        C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb3));
        if (j >= 0) {
            if (this.c) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.d;
                if (jUptimeMillis >= j) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("localPush tryShow in ");
                    sb4.append(this.g.getProcessName());
                    sb4.append(" process because app is in background and curBackGroundInterval >= showIntervalAfterBackgroundInMill");
                    C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb4));
                    LJIIIIZZ(jSONObject);
                    return;
                }
                long j2 = j - jUptimeMillis;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("localPush  will tryShow in ");
                sb5.append(this.g.getProcessName());
                sb5.append(" process after  ");
                sb5.append(j2);
                sb5.append(" mill because app is in background but curBackGroundInterval < showIntervalAfterBackgroundInMill");
                C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb5));
                this.a.sendMessageDelayed(this.a.obtainMessage(10070, jSONObject), j2);
                return;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("localPush  not tryShow in ");
            sb6.append(this.g.getProcessName());
            sb6.append(" process because cur localPush need tryShow on backgroud but cur in foreground, add it to cache for next tryShow");
            C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb6));
            synchronized (this.n) {
                ((ArrayList) this.n).add(jSONObject);
            }
            return;
        }
        LJIIIIZZ(jSONObject);
    }

    @Override // X.InterfaceC450500Hen
    public final void start(PullConfiguration pullConfiguration) {
        if (!this.i.compareAndSet(false, true)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start for ");
            sb.append(pullConfiguration.getProcessName());
            sb.append(" process, has started , do nothing");
            C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb));
            return;
        }
        if (ToolUtils.LJJIIZ(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication)) {
            initOnApplication();
        }
        ((C450450Hei) C450450Hei.LIZ()).LJ().updateSettings(pullConfiguration.getSettingsFromCompose());
        if (!((C450450Hei) C450450Hei.LIZ()).LJ().LJII(pullConfiguration.getSceneId())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start for ");
            sb2.append(pullConfiguration.getProcessName());
            sb2.append(" process, isAllowUseNewV2Api is false, do nothing");
            C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb2));
            LJ(false);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("start on ");
        sb3.append(pullConfiguration.getProcessName());
        sb3.append(" process success");
        C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb3));
        this.g = pullConfiguration;
        this.o = new HashMap();
        this.h = System.currentTimeMillis();
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("pullThread");
        this.b = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        WeakHandler weakHandler = new WeakHandler(this.b.getLooper(), this);
        QmiHandler.setName2(weakHandler, "V2PullServiceImpl_start_mHandler");
        this.a = weakHandler;
        this.c = C0HBG.LIZLLL();
        List<String> list = ((C450450Hei) C450450Hei.LIZ()).LJ().LJJIII().LIZJ;
        if (this.q) {
            ActivityLifecycleObserver.getIns().addObserver(this);
            this.d = C0HBG.LIZ().a;
            if (list.contains("app_launch")) {
                if (!this.k.get() && !ActivityLifecycleObserver.getIns().isBackGround()) {
                    this.a.sendEmptyMessage(10065);
                }
            } else {
                C450470Hek.LIZIZ("V2PullServiceImpl", "do nothing for cold launch scene because pull settings not enable cold launch pull");
            }
        } else if (this.p) {
            if (list.contains("depths")) {
                this.a.sendEmptyMessage(10064);
            } else {
                C450470Hek.LIZIZ("V2PullServiceImpl", "do nothing for cold launch scene because pull settings not enable depths pull");
            }
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("start pull failed because cur process is not target process:");
            sb4.append(this.g.getProcessName());
            C450470Hek.LIZ("V2PullServiceImpl", StringBuilderCache.release(sb4));
        }
        LJ(true);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) throws JSONException {
        boolean z;
        Object[] array;
        Object[] array2;
        int i = message.what;
        if (i != 10064) {
            if (i == 10065) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startPullForColdLaunch for ");
                sb.append(this.g.getProcessName());
                sb.append(" process,mHasColdLaunch:");
                sb.append(this.k.get());
                C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb));
                if (!this.k.compareAndSet(false, true)) {
                    return;
                }
                if (!((C450450Hei) C450450Hei.LIZ()).LJ().LJJIII().LIZJ.contains("app_launch")) {
                    C450470Hek.LIZIZ("V2PullServiceImpl", "not startPullForColdLaunch because allowScene not contains SCENE_COLD_LAUNCH");
                    return;
                }
                this.c = C0HBG.LIZLLL();
                if (this.q && this.g.getSceneId() == 1) {
                    Result resultLJII = LJII("app_launch", null, false);
                    LJI(this.g.getSceneId(), this.h, resultLJII.getRequestId(), resultLJII.allowRequestPull() ? 1 : 0, resultLJII.getMessage(), "app_launch", null, this.g.isActive() ? 1 : 0);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("failed for startPullForColdLaunch, process:");
                sb2.append(this.g.getProcessName());
                sb2.append(" scene_id:");
                sb2.append(this.g.getSceneId());
                C450470Hek.LIZ("V2PullServiceImpl", StringBuilderCache.release(sb2));
                return;
            }
            switch (i) {
                case 10069:
                    LJIIJJI((C451740Hgn) message.obj, false);
                    return;
                case 10070:
                    LJIIJ((JSONObject) message.obj);
                    return;
                case 10071:
                    synchronized (this.f1592m) {
                        array = ((ArrayList) this.f1592m).toArray();
                        ((ArrayList) this.f1592m).clear();
                    }
                    for (Object obj : array) {
                        LJIIJJI((C451740Hgn) obj, false);
                    }
                    ((C450450Hei) C450450Hei.LIZ()).LJ().LJJIIZI(false);
                    synchronized (this.n) {
                        array2 = ((ArrayList) this.n).toArray();
                        ((ArrayList) this.n).clear();
                    }
                    for (Object obj2 : array2) {
                        LJIIJ((JSONObject) obj2);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("startPullForSwitchToBackground for ");
                    sb3.append(this.g.getProcessName());
                    sb3.append(" process");
                    C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb3));
                    if (!this.q || this.g.getSceneId() != 1) {
                        return;
                    }
                    if (((C450450Hei) C450450Hei.LIZ()).LJ().LJJIII().LIZJ.contains("switch_to_background")) {
                        Result resultLJII2 = LJII("switch_to_background", null, false);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("[startPullForSwitchToBackground]request result:");
                        sb4.append(resultLJII2);
                        C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb4));
                        LJI(this.g.getSceneId(), this.h, resultLJII2.getRequestId(), resultLJII2.allowRequestPull() ? 1 : 0, resultLJII2.getMessage(), "switch_to_background", null, this.g.isActive() ? 1 : 0);
                        return;
                    }
                    C450470Hek.LIZIZ("V2PullServiceImpl", "[startPullForSwitchToBackground]not request because allowScene not contains SCENE_SWITCH_TO_BACKGROUND");
                    return;
                case 10072:
                    String str = (String) message.obj;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("startPullFromHostTrigger for ");
                    sb5.append(this.g.getProcessName());
                    sb5.append(" process,branchScene:");
                    sb5.append(str);
                    C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb5));
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("[startPullFromHostTrigger]init success,start pull for ");
                    sb6.append(str);
                    C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb6));
                    Result resultLJII3 = LJII("host_invoke", str, false);
                    LJI(this.g.getSceneId(), this.h, resultLJII3.getRequestId(), resultLJII3.allowRequestPull() ? 1 : 0, resultLJII3.getMessage(), "host_invoke", str, this.g.isActive() ? 1 : 0);
                    return;
                case 10073:
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("startPullForSwitchToForeground for ");
                    sb7.append(this.g.getProcessName());
                    sb7.append(" process");
                    C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb7));
                    if (!this.q) {
                        return;
                    }
                    if (this.g.getSceneId() == 1) {
                        if (!((C450450Hei) C450450Hei.LIZ()).LJ().LJJIII().LIZJ.contains("switch_to_foreground")) {
                            return;
                        }
                        Result resultLJII4 = LJII("switch_to_foreground", null, false);
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("[startPullForSwitchToForeground]request result:");
                        sb8.append(resultLJII4);
                        C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb8));
                        LJI(this.g.getSceneId(), this.h, resultLJII4.getRequestId(), resultLJII4.allowRequestPull() ? 1 : 0, resultLJII4.getMessage(), "switch_to_foreground", null, this.g.isActive() ? 1 : 0);
                        return;
                    }
                    C450470Hek.LIZIZ("V2PullServiceImpl", "[startPullForSwitchToForeground]not request because allowScene not contains SCENE_SWITCH_TO_FOREGROUND");
                    return;
                case 10074:
                    C451860Hgz c451860Hgz = (C451860Hgz) message.obj;
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("startPullForLoopRequest for ");
                    sb9.append(this.g.getProcessName());
                    sb9.append(" process,originScene:");
                    sb9.append(c451860Hgz.LIZ);
                    sb9.append(" origin branchScene:");
                    sb9.append(c451860Hgz.LIZIZ);
                    C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb9));
                    if (!this.q || this.g.getSceneId() != 1) {
                        return;
                    }
                    Result resultLJII5 = LJII("loop", null, true);
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("[startPullForLoopRequest]request result:");
                    sb10.append(resultLJII5);
                    C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb10));
                    LJI(this.g.getSceneId(), this.h, resultLJII5.getRequestId(), resultLJII5.allowRequestPull() ? 1 : 0, resultLJII5.getMessage(), "loop", null, this.g.isActive() ? 1 : 0);
                    return;
                default:
                    return;
            }
        }
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("startPullForDepths for ");
        sb11.append(this.g.getProcessName());
        sb11.append(" process");
        C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb11));
        if (!this.p || this.g.getSceneId() != 2) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            z = true;
        } else {
            z = false;
        }
        PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
        if (!z || (ToolUtils.LIZLLL(pushCommonConfiguration.mApplication) == 1 && ToolUtils.LJIJJ(pushCommonConfiguration.mApplication))) {
            PushServiceManager.get().getPushExternalService().createDefaultChannel(pushCommonConfiguration.mApplication);
        }
        Result resultLJII6 = LJII("depths", null, false);
        LJI(this.g.getSceneId(), this.h, resultLJII6.getRequestId(), resultLJII6.allowRequestPull() ? 1 : 0, resultLJII6.getMessage(), "depths", null, this.g.isActive() ? 1 : 0);
    }

    public final void LJIIJJI(C451740Hgn c451740Hgn, boolean z) {
        if (c451740Hgn == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[tryShowRedBadge]redBadge will not be show in ");
            sb.append(this.g.getProcessName());
            sb.append(" process because redBadgeBody is null");
            C450470Hek.LIZ("V2PullServiceImpl", StringBuilderCache.release(sb));
            return;
        }
        if (TextUtils.isEmpty(c451740Hgn.LJFF)) {
            C450470Hek.LIZ("V2PullServiceImpl", "[tryShowRedBadge]redbadgeBody#scene is empty,do nothing");
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("try tryShowRedBadge in ");
        sb2.append(this.g.getProcessName());
        sb2.append(" process ,redBadgeBody.allowReUse is  ");
        sb2.append(c451740Hgn.LIZLLL);
        C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb2));
        boolean z2 = true;
        if (!z && c451740Hgn.LIZLLL == 1) {
            ((C450450Hei) C450450Hei.LIZ()).LJ().LJIIJ(c451740Hgn);
        }
        long j = c451740Hgn.LIZJ;
        if (j == -1) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("redBadge tryShow in ");
            sb3.append(this.g.getProcessName());
            sb3.append(" process because cur redBadge allow tryShow on foreground");
            C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb3));
            LJIIIZ(c451740Hgn, c451740Hgn.LJFF, c451740Hgn.LJI);
            return;
        }
        long j2 = j * 1000;
        if (j2 > 0) {
            if (this.c) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.d;
                if (jUptimeMillis >= j2) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("redBadge tryShow in ");
                    sb4.append(this.g.getProcessName());
                    sb4.append(" process because app is in background and curBackGroundInterval >= showIntervalAfterBackgroundInMill");
                    C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb4));
                    LJIIIZ(c451740Hgn, c451740Hgn.LJFF, c451740Hgn.LJI);
                    return;
                }
                Message messageObtainMessage = this.a.obtainMessage(10069, c451740Hgn);
                long j3 = j2 - jUptimeMillis;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("redBadge  will tryShow in ");
                sb5.append(this.g.getProcessName());
                sb5.append(" process after  ");
                sb5.append(j3);
                sb5.append(" mill because app is in background but curBackGroundInterval < showIntervalAfterBackgroundInMill");
                C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb5));
                this.a.sendMessageDelayed(messageObtainMessage, j3);
                return;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("redBadge  not tryShow in ");
            sb6.append(this.g.getProcessName());
            sb6.append(" process because cur redBadge need tryShow on backgroud but cur in foreground, add it to cache for next tryShow");
            C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb6));
            c451740Hgn.LJFF = c451740Hgn.LJFF;
            c451740Hgn.LJI = c451740Hgn.LJI;
            synchronized (this.f1592m) {
                ((ArrayList) this.f1592m).add(c451740Hgn);
            }
            InterfaceC451700Hgj interfaceC451700HgjLJ = ((C450450Hei) C450450Hei.LIZ()).LJ();
            if (((ArrayList) this.f1592m).size() <= 0) {
                z2 = false;
            }
            interfaceC451700HgjLJ.LJJIIZI(z2);
            return;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("redBadge tryShow in ");
        sb7.append(this.g.getProcessName());
        sb7.append(" process because app is in background and showIntervalAfterBackgroundInMill <= 0");
        C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb7));
        LJIIIZ(c451740Hgn, c451740Hgn.LJFF, c451740Hgn.LJI);
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        if (!this.q) {
            C450470Hek.LIZIZ("V2PullServiceImpl", "app ground status changed but cur is not main process,do nothing");
            return;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("app ground status changed , isInBackGround is ");
        sb.append(zBooleanValue);
        C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb));
        if (!this.c) {
            if (zBooleanValue) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                long j = jUptimeMillis - this.e;
                long j2 = ((C450450Hei) C450450Hei.LIZ()).LJ().LJJIII().LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("interval:");
                sb2.append(j);
                sb2.append(" backgroundMinIntervalInMill:");
                sb2.append(j2);
                C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb2));
                if (j > j2) {
                    C450470Hek.LIZIZ("V2PullServiceImpl", "app from foreground to background");
                    this.a.sendEmptyMessage(10071);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("app from foreground to background,but do nothing because curTime - mBackGroundTime=");
                    sb3.append(j);
                    sb3.append(" < backgroundMinIntervalInMill");
                    C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb3));
                }
                this.d = jUptimeMillis;
                this.e = jUptimeMillis;
                this.c = true;
                return;
            }
            return;
        }
        if (zBooleanValue) {
            return;
        }
        C450470Hek.LIZIZ("V2PullServiceImpl", "app from background to foreground");
        this.d = 0L;
        this.c = false;
        if (!this.k.get()) {
            this.a.sendEmptyMessage(10065);
            return;
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        long j3 = jUptimeMillis2 - this.f;
        long j4 = ((C450450Hei) C450450Hei.LIZ()).LJ().LJJIII().LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("interval:");
        sb4.append(j3);
        sb4.append(" foregroundMinIntervalInMill:");
        sb4.append(j4);
        C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb4));
        if (j3 > j4) {
            C450470Hek.LIZIZ("V2PullServiceImpl", "app from background to foreground");
            this.a.sendEmptyMessage(10073);
        } else {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("app from background to foreground,but do nothing because curTime - mLastForeGroundTime=");
            sb5.append(j3);
            sb5.append(" < foregroundMinIntervalInMill");
            C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb5));
        }
        this.f = jUptimeMillis2;
    }

    public final void LJIIIZ(C451740Hgn c451740Hgn, String str, String str2) {
        int i = c451740Hgn.LIZ;
        if (i <= 0) {
            if (i == -1) {
                c451740Hgn.LIZ = 0;
            } else {
                C450470Hek.LIZ("V2PullServiceImpl", "showRedBadgeInternalNow, redBadge.count < 0, do nothing");
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showRedBadgeInternalNow, ruleId is ");
        sb.append(c451740Hgn.LIZIZ);
        C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb));
        ((C450450Hei) C450450Hei.LIZ()).LJ().LJIIJJI();
        InterfaceC451830Hgw interfaceC451830HgwLIZIZ = ((C450450Hei) C450450Hei.LIZ()).LIZIZ();
        long j = this.h;
        long jOptLong = c451740Hgn.LJ.optLong("request_id");
        long j2 = c451740Hgn.LIZIZ;
        int i2 = c451740Hgn.LIZ;
        int i3 = !this.c ? 1 : 0;
        boolean zIsActive = this.g.isActive();
        interfaceC451830HgwLIZIZ.onRedBadgeShowEvent(j, jOptLong, 1, j2, i2, "request_v3", i3, zIsActive ? 1 : 0, this.g.getSceneId(), ((C450450Hei) C450450Hei.LIZ()).LJ().LIZIZ(), str, str2);
        PushServiceManager.get().getPushExternalService().getPushSdkMonitorService().onContentShow("post_compose", "badge", this.g.getSceneId());
        PushServiceManager.get().getIRedBadgeExternalService().applyCount(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication, c451740Hgn.LIZ);
    }

    public final synchronized Result LJII(String str, String str2, boolean z) {
        long jLJJI;
        long jLJJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[requestPullInternal]try requestPullInternal in ");
        sb.append(this.g.getProcessName());
        sb.append(" process,scene is ");
        sb.append(str);
        C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb));
        Result resultLJJIIJZLJL = ((C450450Hei) C450450Hei.LIZ()).LJ().LJJIIJZLJL(this.g.getSceneId(), str, str2);
        if (!resultLJJIIJZLJL.allowRequestPull() && !z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[requestPullInternal]not requestPullInternal in ");
            sb2.append(this.g.getProcessName());
            sb2.append(" process because ");
            sb2.append(resultLJJIIJZLJL.getMessage());
            C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb2));
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[requestPullInternal]actual requestPullInternal in ");
            sb3.append(this.g.getProcessName());
            sb3.append(" process");
            C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb3));
            if (!this.g.isActive()) {
                String strLIZ = C441120HBj.LIZIZ().LIZ();
                if (!TextUtils.isEmpty(strLIZ)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[requestPullInternal]: update isActive from false to true, and change did from ");
                    sb4.append(this.g.getDid());
                    sb4.append(" to ");
                    sb4.append(strLIZ);
                    C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb4));
                    this.g.setIsActive(true);
                    this.g.setDid(strLIZ);
                }
            }
            boolean zAllowRequestLocalPush = resultLJJIIJZLJL.allowRequestLocalPush();
            boolean zAllowRequestRedBadge = resultLJJIIJZLJL.allowRequestRedBadge();
            int iLJJIFFI = 0;
            if (zAllowRequestLocalPush || z) {
                iLJJIFFI = 0 | (((C450450Hei) C450450Hei.LIZ()).LJ().LJJIFFI() & 8224);
                jLJJI = ((C450450Hei) C450450Hei.LIZ()).LJ().LJJI(this.g.getSceneId(), str, str2);
                jLJJ = ((C450450Hei) C450450Hei.LIZ()).LJ().LJJ(this.g.getSceneId(), str, str2);
            } else {
                jLJJI = 0;
                jLJJ = 0;
            }
            if (zAllowRequestRedBadge || z) {
                iLJJIFFI |= ((C450450Hei) C450450Hei.LIZ()).LJ().LJJIFFI() & MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE;
                jLJJI = ((C450450Hei) C450450Hei.LIZ()).LJ().LJIL(this.g.getSceneId(), str, str2);
                jLJJ = ((C450450Hei) C450450Hei.LIZ()).LJ().LJIJJLI(this.g.getSceneId(), str, str2);
            }
            if (iLJJIFFI == 0) {
                resultLJJIIJZLJL.withCode(-1);
                resultLJJIIJZLJL.withMessage("[requestPullInternal]not request because needRequestLocalPush is false and needRequestRedBadge is false");
                return resultLJJIIJZLJL;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            resultLJJIIJZLJL.withRequestId(jCurrentTimeMillis);
            LJFF(str, str2, jCurrentTimeMillis, jLJJI, zAllowRequestRedBadge, zAllowRequestLocalPush, iLJJIFFI, jLJJ);
        }
        return resultLJJIIJZLJL;
    }

    public final void LJI(int i, long j, long j2, int i2, String str, String str2, String str3, int i3) {
        if (!this.l.compareAndSet(false, true)) {
            C450470Hek.LIZIZ("V2PullServiceImpl", "[onPullStart]not report pull start event because cur process has reported");
        } else {
            C450470Hek.LIZIZ("V2PullServiceImpl", "[onPullStart]report pull start event now");
            ((C450450Hei) C450450Hei.LIZ()).LIZIZ().onPullStartEvent(j, j2, i, i2, str, i3, str2, str3);
        }
    }

    public final void LJFF(final String str, final String str2, final long j, long j2, final boolean z, final boolean z2, final int i, long j3) {
        InterfaceC450510Heo interfaceC450510HeoLIZJ = ((C450450Hei) C450450Hei.LIZ()).LIZJ();
        final InterfaceC451700Hgj interfaceC451700HgjLJ = ((C450450Hei) C450450Hei.LIZ()).LJ();
        InterfaceC451830Hgw interfaceC451830HgwLIZIZ = ((C450450Hei) C450450Hei.LIZ()).LIZIZ();
        long j4 = this.h;
        String strValueOf = String.valueOf(j2);
        String strValueOf2 = String.valueOf(j3);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = !this.c ? 1 : 0;
        boolean zIsActive = this.g.isActive();
        interfaceC451830HgwLIZIZ.onPullRequestEvent(j4, j, strValueOf, strValueOf2, jCurrentTimeMillis, i2, zIsActive ? 1 : 0, this.g.getSceneId(), interfaceC451700HgjLJ.LIZIZ(), i, str, str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[doRequest]start doRequest,scene:");
        sb.append(str);
        sb.append(" branchScene:");
        sb.append(str2);
        C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb));
        ((C450410Hee) interfaceC450510HeoLIZJ).LIZIZ(j, this.c, i, str, str2, new ApiCallback<C451630Hgc>() { // from class: X.0Hgg
            @Override // com.bytedance.common.push.interfaze.ApiCallback
            public final void onFailed(Result result) {
                String strRelease;
                long jLJIL = interfaceC451700HgjLJ.LJIL(this.LJII.g.getSceneId(), str, str2);
                InterfaceC451830Hgw interfaceC451830HgwLIZIZ2 = ((C450450Hei) C450450Hei.LIZ()).LIZIZ();
                long j5 = this.LJII.h;
                long j6 = j;
                String strValueOf3 = String.valueOf(jLJIL);
                C451650Hge c451650Hge = this.LJII;
                int i3 = !c451650Hge.c ? 1 : 0;
                boolean zIsActive2 = c451650Hge.g.isActive();
                if (result == null) {
                    strRelease = "";
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("errorCode:");
                    sb2.append(result.getCode());
                    sb2.append(" errorMessage:");
                    sb2.append(result.getMessage());
                    strRelease = StringBuilderCache.release(sb2);
                }
                interfaceC451830HgwLIZIZ2.onPullRequestResultEvent(j5, j6, strValueOf3, i3, zIsActive2 ? 1 : 0, 0, strRelease, this.LJII.g.getSceneId(), interfaceC451700HgjLJ.LIZIZ(), i, str, str2);
                InterfaceC451700Hgj interfaceC451700Hgj = interfaceC451700HgjLJ;
                this.LJII.g.getSceneId();
                interfaceC451700Hgj.LJJJJJ();
                C451740Hgn c451740HgnLJIIZILJ = interfaceC451700HgjLJ.LJIIZILJ();
                if (c451740HgnLJIIZILJ != null) {
                    this.LJII.LJIIJJI(c451740HgnLJIIZILJ, true);
                }
            }

            @Override // com.bytedance.common.push.interfaze.ApiCallback
            public final void onSuccess(C451630Hgc c451630Hgc) throws JSONException {
                C451630Hgc c451630Hgc2 = c451630Hgc;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("doRequest success in ");
                sb2.append(this.LJII.g.getProcessName());
                sb2.append(" process , response is ");
                sb2.append(c451630Hgc2.LJIIIIZZ);
                C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb2));
                interfaceC451700HgjLJ.LJIJI(c451630Hgc2.LJIIIZ);
                long jLJIL = interfaceC451700HgjLJ.LJIL(this.LJII.g.getSceneId(), str, str2);
                InterfaceC451830Hgw interfaceC451830HgwLIZIZ2 = ((C450450Hei) C450450Hei.LIZ()).LIZIZ();
                long j5 = this.LJII.h;
                long j6 = j;
                String strValueOf3 = String.valueOf(jLJIL);
                C451650Hge c451650Hge = this.LJII;
                interfaceC451830HgwLIZIZ2.onPullRequestResultEvent(j5, j6, strValueOf3, !c451650Hge.c ? 1 : 0, c451650Hge.g.isActive() ? 1 : 0, 1, "success", this.LJII.g.getSceneId(), interfaceC451700HgjLJ.LIZIZ(), i, str, str2);
                interfaceC451700HgjLJ.LJFF(c451630Hgc2, z, z2, this.LJII.g.getSceneId(), str, str2);
                c451630Hgc2.LJIILIIL = str;
                c451630Hgc2.LJIILJJIL = str2;
                if (c451630Hgc2.LJFF > 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("try loop request because loopRequestIntervalInSecond:");
                    sb3.append(c451630Hgc2.LJFF);
                    C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb3));
                    C450480Hel c450480HelLJJIII = ((C450450Hei) C450450Hei.LIZ()).LJ().LJJIII();
                    if (c450480HelLJJIII.LIZJ.contains("loop") && c450480HelLJJIII.LJ.contains(str)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("try loop request because allowScene contains loop and allowLoopScene contains ");
                        sb4.append(str);
                        C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb4));
                        if (!TextUtils.isEmpty(str2) && !c450480HelLJJIII.LJFF.contains(str2)) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("not loop request because allowLoopBranchScene not contains ");
                            sb5.append(str2);
                            C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb5));
                        } else {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("start next request after ");
                            sb6.append(c451630Hgc2.LJFF);
                            sb6.append(" second");
                            C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb6));
                            this.LJII.a.sendMessageDelayed(this.LJII.a.obtainMessage(10074, new C451860Hgz(str, str2)), c451630Hgc2.LJFF * 1000);
                        }
                    } else {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("not loop request because allowLoopScene not contains ");
                        sb7.append(str);
                        C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb7));
                    }
                } else {
                    C450470Hek.LIZIZ("V2PullServiceImpl", "not loop request because loopRequestIntervalInSecond<=0");
                }
                C451650Hge c451650Hge2 = this.LJII;
                c451650Hge2.getClass();
                C451740Hgn c451740Hgn = c451630Hgc2.LIZLLL;
                if (c451740Hgn != null) {
                    c451740Hgn.LJFF = c451630Hgc2.LJIILIIL;
                    c451740Hgn.LJI = c451630Hgc2.LJIILJJIL;
                }
                c451650Hge2.LJIIJJI(c451740Hgn, false);
                if (!c451630Hgc2.LJIIL || !PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIsDebugMode) {
                    if (!TextUtils.isEmpty(c451630Hgc2.LIZIZ)) {
                        String str3 = c451630Hgc2.LIZIZ;
                        String str4 = c451630Hgc2.LJIIJ;
                        if (!PushServiceManager.get().getIAllianceService().verifySign(str3, str4)) {
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("verifySign failed,contentData is ");
                            sb8.append(str3);
                            sb8.append(" originPushStr is  signature is ");
                            sb8.append(str4);
                            C450470Hek.LIZ("V2PullServiceImpl", StringBuilderCache.release(sb8));
                        } else {
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("verifySign success,contentData is ");
                            sb9.append(str3);
                            sb9.append(" originPushStr is  signature is ");
                            sb9.append(str4);
                            C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb9));
                        }
                    }
                    C450470Hek.LIZ("V2PullServiceImpl", "discard cur push body because pullBody.originPushStr is empty");
                    return;
                }
                List<JSONObject> list = c451630Hgc2.LIZJ;
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("verifySign success , start parse push data , push count is  ");
                ArrayList arrayList = (ArrayList) list;
                sb10.append(arrayList.size());
                C450470Hek.LIZIZ("V2PullServiceImpl", StringBuilderCache.release(sb10));
                if (arrayList.size() <= 0) {
                    return;
                }
                int i3 = 0;
                while (i3 < arrayList.size() - 1) {
                    JSONObject jSONObject = (JSONObject) arrayList.get(i3);
                    i3++;
                    JSONObject jSONObject2 = (JSONObject) arrayList.get(i3);
                    C451630Hgc.LIZIZ(c451630Hgc2.LJIIJJI * 1000, jSONObject, jSONObject2);
                    ((HashMap) c451650Hge2.o).put(Long.valueOf(jSONObject2.optLong("id")), jSONObject2);
                }
                c451650Hge2.a.sendMessage(c451650Hge2.a.obtainMessage(10070, arrayList.get(0)));
            }
        });
    }
}
