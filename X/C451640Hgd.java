package X;

import android.app.Application;
import android.content.Context;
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
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hgd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451640Hgd implements InterfaceC450500Hen, WeakHandler.IHandler {
    public WeakHandler a;
    public PthreadHandlerThreadV2 b;
    public boolean c;
    public long d;
    public PullConfiguration e;
    public long f;
    public boolean i;
    public Map<Long, JSONObject> l;
    public final AtomicBoolean g = new AtomicBoolean(false);
    public final AtomicBoolean h = new AtomicBoolean(false);
    public final List<C451740Hgn> j = new ArrayList();
    public final List<JSONObject> k = new ArrayList();

    @Override // X.InterfaceC450500Hen
    public final /* synthetic */ void LIZLLL(Context context, int i, PullScene pullScene) {
        C451820Hgv.LIZ(i, pullScene);
    }

    @Override // X.InterfaceC450500Hen
    public final PullConfiguration LIZ() {
        return this.e;
    }

    @Override // X.InterfaceC450500Hen
    public final long LIZIZ() {
        return this.f;
    }

    @Override // X.InterfaceC450500Hen
    public final void LIZJ() {
        LJ(((C450450Hei) C450450Hei.LIZ()).LJ().LJJIFFI() & 4112, System.currentTimeMillis(), ((C450450Hei) C450450Hei.LIZ()).LJ().LJIIL(), ((C450450Hei) C450450Hei.LIZ()).LJ().LJIIIIZZ(), false, true);
    }

    @Override // X.InterfaceC450500Hen
    public final void initOnApplication() {
        final boolean zCurIsWorkerProcess;
        boolean z = false;
        if (this.h.compareAndSet(false, true)) {
            PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
            String strLJIIIIZZ = ToolUtils.LJIIIIZZ(pushCommonConfiguration.mApplication);
            final boolean zLJJIIZ = ToolUtils.LJJIIZ(pushCommonConfiguration.mApplication);
            if (!zLJJIIZ) {
                zCurIsWorkerProcess = PushServiceManager.get().getPushExternalService().curIsWorkerProcess(pushCommonConfiguration.mApplication);
                if (!zCurIsWorkerProcess) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("init for ");
                    sb.append(strLJIIIIZZ);
                    sb.append(" process, not worker or smp , do nothing");
                    C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb));
                    return;
                }
            } else {
                zCurIsWorkerProcess = false;
            }
            final ProcessEnum processEnumLJII = ToolUtils.LJII(pushCommonConfiguration.mApplication);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initOnApplication on ");
            sb2.append(processEnumLJII.processSuffix);
            sb2.append(" process");
            C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb2));
            if (C443610HKy.LIZLLL == null) {
                synchronized (C443610HKy.class) {
                    if (C443610HKy.LIZLLL == null) {
                        C443610HKy.LIZLLL = new C443610HKy();
                    }
                }
            }
            C443610HKy c443610HKy = C443610HKy.LIZLLL;
            Application application = pushCommonConfiguration.mApplication;
            c443610HKy.getClass();
            try {
                if (c443610HKy.LIZ) {
                    z = c443610HKy.LIZIZ;
                } else {
                    c443610HKy.LIZ = true;
                    File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application), "pull_process.lock");
                    if (file.isDirectory()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    c443610HKy.LIZIZ = c443610HKy.LIZ(file);
                    if (C0HZA.LIZ) {
                        C0HZA.LIZIZ("FileLockHelper", "isFirstLockFile: sIsFirst = " + c443610HKy.LIZIZ + "  process = " + ToolUtils.LJIIIIZZ(application) + file.getPath());
                    }
                    z = c443610HKy.LIZIZ;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.pul.h.FileLockHelper", "trloc2", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                c443610HKy.LIZIZ = false;
            }
            this.i = z;
            if (z) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("lock success on ");
                sb3.append(processEnumLJII.processSuffix);
                sb3.append(" process");
                C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("start: process name is  ");
                sb4.append(processEnumLJII.processSuffix);
                sb4.append(" process");
                C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb4));
                C0HD7.LIZ(new Runnable() { // from class: X.0Heq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        String strLIZ = C441120HBj.LIZIZ().LIZ();
                        if (!TextUtils.isEmpty(strLIZ) && zCurIsWorkerProcess) {
                            String str = processEnumLJII.processSuffix;
                            if (zLJJIIZ) {
                                i = 2;
                            } else {
                                i = 1;
                            }
                            PullConfiguration pullConfiguration = new PullConfiguration(str, i, strLIZ);
                            pullConfiguration.setIsActive(true);
                            this.d.start(pullConfiguration);
                        }
                    }
                });
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("lock failed on ");
            sb5.append(strLJIIIIZZ);
            sb5.append(" process");
            C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb5));
        }
    }

    @Override // X.InterfaceC450500Hen
    public final void requestAndShowContent(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[requestAndShowContent]error because cur is not v2 pull Service,scene:");
        sb.append(str);
        C450470Hek.LIZJ("PullService", StringBuilderCache.release(sb));
    }

    public final void LJIIIIZZ(C451740Hgn c451740Hgn) {
        int i = c451740Hgn.LIZ;
        if (i <= 0) {
            if (i == -1) {
                c451740Hgn.LIZ = 0;
            } else {
                C450470Hek.LIZ("PullServiceImpl", "showRedBadgeInternalNow, redBadge.count < 0, do nothing");
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showRedBadgeInternalNow, ruleId is ");
        sb.append(c451740Hgn.LIZIZ);
        C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb));
        ((C450450Hei) C450450Hei.LIZ()).LJ().LJIIJJI();
        InterfaceC451830Hgw interfaceC451830HgwLIZIZ = ((C450450Hei) C450450Hei.LIZ()).LIZIZ();
        long j = this.f;
        long jOptLong = c451740Hgn.LJ.optLong("request_id");
        long j2 = c451740Hgn.LIZIZ;
        int i2 = c451740Hgn.LIZ;
        int i3 = !this.c ? 1 : 0;
        boolean zIsActive = this.e.isActive();
        interfaceC451830HgwLIZIZ.onRedBadgeShowEvent(j, jOptLong, 1, j2, i2, "request_v2", i3, zIsActive ? 1 : 0, this.e.getSceneId(), ((C450450Hei) C450450Hei.LIZ()).LJ().LIZIZ());
        PushServiceManager.get().getPushExternalService().getPushSdkMonitorService().onContentShow("post_compose", "badge", this.e.getSceneId());
        PushServiceManager.get().getIRedBadgeExternalService().applyCount(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication, c451740Hgn.LIZ);
    }

    public final Result LJFF(boolean z) {
        boolean z2;
        long jLIZJ;
        long jLJI;
        int iLJJIFFI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try requestPullInternal in ");
        sb.append(this.e.getProcessName());
        sb.append(" process");
        C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb));
        Result resultLJIILIIL = ((C450450Hei) C450450Hei.LIZ()).LJ().LJIILIIL();
        if (!resultLJIILIIL.allowRequestPull() && !z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("not requestPullInternal in ");
            sb2.append(this.e.getProcessName());
            sb2.append(" process because ");
            sb2.append(resultLJIILIIL.getMessage());
            C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb2));
            LJI(!resultLJIILIIL.allowRequestRedBadge(), !resultLJIILIIL.allowRequestLocalPush());
            return resultLJIILIIL;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("requestPullInternal in ");
        sb3.append(this.e.getProcessName());
        sb3.append(" process");
        C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb3));
        if (!this.e.isActive()) {
            String strLIZ = C441120HBj.LIZIZ().LIZ();
            if (!TextUtils.isEmpty(strLIZ)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("requestPullInternal in ");
                sb4.append(this.e.getProcessName());
                sb4.append(" process: update isActive from false to true , and change did from ");
                sb4.append(this.e.getDid());
                sb4.append(" to ");
                sb4.append(strLIZ);
                C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb4));
                this.e.setIsActive(true);
                this.e.setDid(strLIZ);
            }
        }
        int iLJJIFFI2 = 0;
        if (resultLJIILIIL.allowRequestLocalPush()) {
            InterfaceC450400Hed interfaceC450400HedLIZ = C450450Hei.LIZ();
            if (C450450Hei.LJI == null) {
                synchronized (interfaceC450400HedLIZ) {
                    if (C450450Hei.LJI == null) {
                        C450450Hei.LJI = new C450490Hem();
                    }
                }
            } else {
                interfaceC450400HedLIZ.getClass();
            }
            C450490Hem c450490Hem = C450450Hei.LJI;
            if (!c450490Hem.a.a) {
                C450470Hek.LIZIZ("ClientIntelligenceLocalPushServiceImpl", "allow request local push because enableClientIntelligenceLocalPush is false");
            } else if (c450490Hem.b.curIsHighCtr()) {
                C450470Hek.LIZIZ("ClientIntelligenceLocalPushServiceImpl", "allow request local push because cur is High Ctr");
            } else {
                int i = c450490Hem.c;
                if (i > 0) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("not allow request local push because cur is not  High Ctr,and not check client status because mHasTryCheckClientStatusTimes is   ");
                    sb5.append(c450490Hem.c);
                    C450470Hek.LIZIZ("ClientIntelligenceLocalPushServiceImpl", StringBuilderCache.release(sb5));
                } else {
                    c450490Hem.c = i + 1;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("not allow request local push because cur is not  High Ctr, check client status after ");
                    sb6.append(c450490Hem.a.c);
                    sb6.append(" mill");
                    C450470Hek.LIZIZ("ClientIntelligenceLocalPushServiceImpl", StringBuilderCache.release(sb6));
                    QmiHandler.removeMessages2(c450490Hem.d, 2091561);
                    c450490Hem.d.sendEmptyMessageDelayed(2091561, c450490Hem.a.c);
                }
                z2 = false;
            }
            z2 = true;
        } else {
            z2 = false;
        }
        boolean zAllowRequestRedBadge = resultLJIILIIL.allowRequestRedBadge();
        if (z2) {
            iLJJIFFI2 = 0 | (((C450450Hei) C450450Hei.LIZ()).LJ().LJJIFFI() & 4112);
            jLIZJ = ((C450450Hei) C450450Hei.LIZ()).LJ().LJIIL();
            jLJI = ((C450450Hei) C450450Hei.LIZ()).LJ().LJIIIIZZ();
        } else {
            jLIZJ = 0;
            jLJI = 0;
        }
        if (zAllowRequestRedBadge) {
            iLJJIFFI = (((C450450Hei) C450450Hei.LIZ()).LJ().LJJIFFI() & 257) | iLJJIFFI2;
            jLIZJ = ((C450450Hei) C450450Hei.LIZ()).LJ().LIZJ();
            jLJI = ((C450450Hei) C450450Hei.LIZ()).LJ().LJI();
        } else {
            iLJJIFFI = iLJJIFFI2;
        }
        if (iLJJIFFI == 0) {
            resultLJIILIIL.withCode(-1);
            resultLJIILIIL.withMessage("not request because needRequestLocalPush is false and needRequestRedBadge is false");
            return resultLJIILIIL;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        resultLJIILIIL.withRequestId(jCurrentTimeMillis);
        LJ(iLJJIFFI, jCurrentTimeMillis, jLIZJ, jLJI, zAllowRequestRedBadge, z2);
        return resultLJIILIIL;
    }

    public final void LJII(JSONObject jSONObject) throws JSONException {
        long jOptLong = jSONObject.optLong("arrive_time");
        int iOptInt = jSONObject.optInt("valid_interval_in_second") * 1000;
        if (iOptInt + jOptLong < System.currentTimeMillis()) {
            C450470Hek.LIZ("PullServiceImpl", "localPush  not show in " + this.e.getProcessName() + " process because cur message is expired! arriveTimeForLocalPush is " + jOptLong + " validIntervalInMill is " + iOptInt);
        } else {
            if (this.e.getSceneId() == 2) {
                String strOptString = jSONObject.optString("notify_channel");
                String strCheckAndGetValidChannelId = PushServiceManager.get().getPushExternalService().checkAndGetValidChannelId(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication, strOptString);
                if (!TextUtils.equals(strCheckAndGetValidChannelId, strOptString)) {
                    C450470Hek.LIZ("PullServiceImpl", "update local push channel id from " + strOptString + " to " + strCheckAndGetValidChannelId);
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
                jSONObject2.put("pull_id", this.f);
                jSONObject2.put("request_id", jSONObject.optLong("request_id"));
                jSONObject2.put("ab_version", ((C450450Hei) C450450Hei.LIZ()).LJ().getAbVersion());
                C450470Hek.LIZIZ("PullServiceImpl", "showLocalPushInternalNow in " + this.e.getProcessName() + " process , pushBodyJsonObject is " + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                C451630Hgc.LIZ(jSONObject, jSONObject2);
                PushServiceManager.get().getPushExternalService().getPushSdkMonitorService().onContentShow("post_compose", "local_push", this.e.getSceneId());
                PushServiceManager.get().getPushExternalService().showPush(jSONObject, 2, null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.pul.sup.im.v1p", "slocpusint1now", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        long jOptLong2 = jSONObject.optLong("next_rule_id");
        long jOptLong3 = jSONObject.optLong("next_push_show_interval");
        JSONObject jSONObject3 = (JSONObject) ((HashMap) this.l).get(Long.valueOf(jOptLong2));
        if (jSONObject3 == null) {
            return;
        }
        Message messageObtainMessage = this.a.obtainMessage(10070, jSONObject3);
        C450470Hek.LIZIZ("PullServiceImpl", "show local push in " + this.e.getProcessName() + " process after " + jOptLong3 + " mill for " + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        this.a.sendMessageDelayed(messageObtainMessage, jOptLong3);
    }

    public final void LJIIIZ(JSONObject jSONObject) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try showLocalPush in ");
        sb.append(this.e.getProcessName());
        sb.append(" process ,pushBodyJsonObject is  ");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb));
        int iOptInt = jSONObject.optInt("show_interval_after_background_in_second");
        if (iOptInt == -1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("localPush tryShow in ");
            sb2.append(this.e.getProcessName());
            sb2.append(" process because cur localPush allow tryShow on foreground");
            C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb2));
            LJII(jSONObject);
            return;
        }
        long j = iOptInt * 1000;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("localPush tryShow in ");
        sb3.append(this.e.getProcessName());
        sb3.append(" process, showIntervalAfterBackgroundInMill is ");
        sb3.append(j);
        sb3.append(" mill , mIsInBackGround is ");
        sb3.append(this.c);
        C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb3));
        if (j >= 0) {
            if (this.c) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.d;
                if (jUptimeMillis >= j) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("localPush tryShow in ");
                    sb4.append(this.e.getProcessName());
                    sb4.append(" process because app is in background and curBackGroundInterval >= showIntervalAfterBackgroundInMill");
                    C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb4));
                    LJII(jSONObject);
                    return;
                }
                long j2 = j - jUptimeMillis;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("localPush  will tryShow in ");
                sb5.append(this.e.getProcessName());
                sb5.append(" process after  ");
                sb5.append(j2);
                sb5.append(" mill because app is in background but curBackGroundInterval < showIntervalAfterBackgroundInMill");
                C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb5));
                this.a.sendMessageDelayed(this.a.obtainMessage(10070, jSONObject), j2);
                return;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("localPush  not tryShow in ");
            sb6.append(this.e.getProcessName());
            sb6.append(" process because cur localPush need tryShow on backgroud but cur in foreground, add it to cache for next tryShow");
            C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb6));
            synchronized (this.k) {
                ((ArrayList) this.k).add(jSONObject);
            }
            return;
        }
        LJII(jSONObject);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) throws JSONException {
        Object[] array;
        Object[] array2;
        switch (message.what) {
            case 10065:
                if (PushServiceManager.get().getPushExternalService().curIsWorkerProcess(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication)) {
                    C0HBG.LIZ();
                    this.c = C0HBG.LIZLLL();
                    this.d = C0HBG.LIZ().a;
                } else {
                    this.c = true;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start for ");
                sb.append(this.e.getProcessName());
                sb.append(" process, register observer to ActivityLifecycleObserver , mIsInBackGround:");
                sb.append(this.c);
                sb.append(" mBackGroundTime:");
                sb.append(this.d);
                C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb));
                C0HBG.LIZ().addObserver(new Observer() { // from class: X.0Hgs
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object obj) {
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("app ground status changed , isInBackGround is ");
                        sb2.append(zBooleanValue);
                        C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb2));
                        if (!this.a.c) {
                            if (zBooleanValue) {
                                C450470Hek.LIZIZ("PullServiceImpl", "app from foreground to background");
                                this.a.d = SystemClock.uptimeMillis();
                                this.a.a.sendEmptyMessage(10071);
                            }
                        } else if (!zBooleanValue) {
                            C450470Hek.LIZIZ("PullServiceImpl", "app from background to foreground");
                            this.a.d = 0L;
                        }
                        this.a.c = zBooleanValue;
                    }
                });
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start for ");
                sb2.append(this.e.getProcessName());
                sb2.append(" process, try lock success, start pull");
                C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb2));
                this.f = System.currentTimeMillis();
                PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
                if (this.e.getSceneId() == 2) {
                    PushServiceManager.get().getPushExternalService().createDefaultChannel(pushCommonConfiguration.mApplication);
                }
                boolean zLIZ = ((C450450Hei) C450450Hei.LIZ()).LJ().LIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("start for ");
                sb3.append(this.e.getProcessName());
                sb3.append(" process, hasNotShownRedBadge is ");
                sb3.append(zLIZ);
                C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb3));
                if (zLIZ) {
                    ((C450450Hei) C450450Hei.LIZ()).LIZIZ().onRedBadgeNotShownEvent(((C450450Hei) C450450Hei.LIZ()).LJ().LJJIIZ());
                    ((C450450Hei) C450450Hei.LIZ()).LJ().LJJIIZI(false);
                }
                Result resultLJFF = LJFF(false);
                ((C450450Hei) C450450Hei.LIZ()).LIZIZ().onPullStartEvent(this.f, resultLJFF.getRequestId(), this.e.getSceneId(), resultLJFF.allowRequestPull() ? 1 : 0, resultLJFF.getMessage(), this.e.isActive() ? 1 : 0);
                return;
            case 10066:
            case 10067:
            case 10068:
                LJFF(true);
                return;
            case 10069:
                LJIIJ((C451740Hgn) message.obj, false);
                return;
            case 10070:
                LJIIIZ((JSONObject) message.obj);
                return;
            case 10071:
                synchronized (this.j) {
                    array = ((ArrayList) this.j).toArray();
                    ((ArrayList) this.j).clear();
                }
                for (Object obj : array) {
                    LJIIJ((C451740Hgn) obj, false);
                }
                ((C450450Hei) C450450Hei.LIZ()).LJ().LJJIIZI(false);
                synchronized (this.k) {
                    array2 = ((ArrayList) this.k).toArray();
                    ((ArrayList) this.k).clear();
                }
                for (Object obj2 : array2) {
                    LJIIIZ((JSONObject) obj2);
                }
                return;
            default:
                return;
        }
    }

    @Override // X.InterfaceC450500Hen
    public final void start(PullConfiguration pullConfiguration) {
        if (!this.g.compareAndSet(false, true)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start for ");
            sb.append(pullConfiguration.getProcessName());
            sb.append(" process, has started , do nothing");
            C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb));
            return;
        }
        if (ToolUtils.LJJIIZ(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication)) {
            initOnApplication();
        }
        if (this.i) {
            ((C450450Hei) C450450Hei.LIZ()).LJ().LIZLLL(pullConfiguration.getSceneId());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LockEdSuccess in ");
            sb2.append(pullConfiguration.getProcessName());
            sb2.append(" process, try start");
            C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb2));
            ((C450450Hei) C450450Hei.LIZ()).LJ().updateSettings(pullConfiguration.getSettingsFromCompose());
            if (!((C450450Hei) C450450Hei.LIZ()).LJ().LJII(pullConfiguration.getSceneId())) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("start for ");
                sb3.append(pullConfiguration.getProcessName());
                sb3.append(" process, isAllowUseNewApi is false, do nothing");
                C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb3));
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("start on ");
            sb4.append(pullConfiguration.getProcessName());
            sb4.append(" process success");
            C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb4));
            this.e = pullConfiguration;
            this.l = new HashMap();
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("pullThread");
            this.b = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            WeakHandler weakHandler = new WeakHandler(this.b.getLooper(), this);
            QmiHandler.setName2(weakHandler, "V1PullServiceImpl_start_mHandler");
            WeakHandler weakHandler2 = weakHandler;
            this.a = weakHandler2;
            weakHandler2.sendEmptyMessage(10065);
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("start for ");
        sb5.append(pullConfiguration.getProcessName());
        sb5.append(" process, LockEd failed, do nothing");
        C450470Hek.LIZ("PullServiceImpl", StringBuilderCache.release(sb5));
        ((C450450Hei) C450450Hei.LIZ()).LJ().LIZLLL(pullConfiguration.getSceneId());
    }

    public final void LJI(boolean z, boolean z2) {
        long jLJIILLIIL;
        long jLJIJ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC451700Hgj interfaceC451700HgjLJ = ((C450450Hei) C450450Hei.LIZ()).LJ();
        if (z) {
            jLJIILLIIL = interfaceC451700HgjLJ.LJIILLIIL(jCurrentTimeMillis);
        } else {
            jLJIILLIIL = 0;
        }
        if (z2) {
            jLJIJ = interfaceC451700HgjLJ.LJIJ(jCurrentTimeMillis);
        } else {
            jLJIJ = 0;
        }
        if (jLJIILLIIL > 0) {
            if (jLJIJ > 0 && jLJIILLIIL / 10 == jLJIJ / 10) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start next request task in ");
                sb.append(this.e.getProcessName());
                sb.append(" process after ");
                sb.append(jLJIILLIIL);
                sb.append(" mill because expectNextRequestRedBadgeInterval == expectNextRequestLocalPushInterval");
                C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb));
                this.a.sendEmptyMessageDelayed(10066, jLJIILLIIL);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start next request task in ");
            sb2.append(this.e.getProcessName());
            sb2.append(" process after ");
            sb2.append(jLJIILLIIL);
            sb2.append(" mill for RedBadge");
            C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb2));
            this.a.sendEmptyMessageDelayed(10067, jLJIILLIIL);
        }
        if (jLJIJ <= 0) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("start next request task in ");
        sb3.append(this.e.getProcessName());
        sb3.append(" process after ");
        sb3.append(jLJIJ);
        sb3.append(" mill for LocalPush");
        C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb3));
        this.a.sendEmptyMessageDelayed(10068, jLJIJ);
    }

    public final void LJIIJ(C451740Hgn c451740Hgn, boolean z) {
        if (c451740Hgn == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("redBadge will not be show in ");
            sb.append(this.e.getProcessName());
            sb.append(" process because redBadgeBody is null");
            C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("try tryShowRedBadge in ");
        sb2.append(this.e.getProcessName());
        sb2.append(" process ,redBadgeBody.allowReUse is  ");
        sb2.append(c451740Hgn.LIZLLL);
        C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb2));
        boolean z2 = true;
        if (!z && c451740Hgn.LIZLLL == 1) {
            ((C450450Hei) C450450Hei.LIZ()).LJ().LJIIJ(c451740Hgn);
        }
        long j = c451740Hgn.LIZJ;
        if (j == -1) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("redBadge tryShow in ");
            sb3.append(this.e.getProcessName());
            sb3.append(" process because cur redBadge allow tryShow on foreground");
            C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb3));
            LJIIIIZZ(c451740Hgn);
            return;
        }
        long j2 = j * 1000;
        if (j2 > 0) {
            if (this.c) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.d;
                if (jUptimeMillis >= j2) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("redBadge tryShow in ");
                    sb4.append(this.e.getProcessName());
                    sb4.append(" process because app is in background and curBackGroundInterval >= showIntervalAfterBackgroundInMill");
                    C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb4));
                    LJIIIIZZ(c451740Hgn);
                    return;
                }
                Message messageObtainMessage = this.a.obtainMessage(10069, c451740Hgn);
                long j3 = j2 - jUptimeMillis;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("redBadge  will tryShow in ");
                sb5.append(this.e.getProcessName());
                sb5.append(" process after  ");
                sb5.append(j3);
                sb5.append(" mill because app is in background but curBackGroundInterval < showIntervalAfterBackgroundInMill");
                C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb5));
                this.a.sendMessageDelayed(messageObtainMessage, j3);
                return;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("redBadge  not tryShow in ");
            sb6.append(this.e.getProcessName());
            sb6.append(" process because cur redBadge need tryShow on backgroud but cur in foreground, add it to cache for next tryShow");
            C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb6));
            synchronized (this.j) {
                ((ArrayList) this.j).add(c451740Hgn);
            }
            InterfaceC451700Hgj interfaceC451700HgjLJ = ((C450450Hei) C450450Hei.LIZ()).LJ();
            if (((ArrayList) this.j).size() <= 0) {
                z2 = false;
            }
            interfaceC451700HgjLJ.LJJIIZI(z2);
            return;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("redBadge tryShow in ");
        sb7.append(this.e.getProcessName());
        sb7.append(" process because app is in background and showIntervalAfterBackgroundInMill <= 0");
        C450470Hek.LIZIZ("PullServiceImpl", StringBuilderCache.release(sb7));
        LJIIIIZZ(c451740Hgn);
    }

    public final void LJ(final int i, final long j, long j2, long j3, final boolean z, final boolean z2) {
        InterfaceC450510Heo interfaceC450510HeoLIZJ = ((C450450Hei) C450450Hei.LIZ()).LIZJ();
        final InterfaceC451700Hgj interfaceC451700HgjLJ = ((C450450Hei) C450450Hei.LIZ()).LJ();
        InterfaceC451830Hgw interfaceC451830HgwLIZIZ = ((C450450Hei) C450450Hei.LIZ()).LIZIZ();
        long j4 = this.f;
        String strValueOf = String.valueOf(j2);
        String strValueOf2 = String.valueOf(j3);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = !this.c ? 1 : 0;
        boolean zIsActive = this.e.isActive();
        interfaceC451830HgwLIZIZ.onPullRequestEvent(j4, j, strValueOf, strValueOf2, jCurrentTimeMillis, i2, zIsActive ? 1 : 0, this.e.getSceneId(), interfaceC451700HgjLJ.LIZIZ(), i);
        ((C450410Hee) interfaceC450510HeoLIZJ).LIZIZ(j, this.c, i, null, null, new ApiCallback<C451630Hgc>() { // from class: X.0Hgh
            @Override // com.bytedance.common.push.interfaze.ApiCallback
            public final void onFailed(Result result) {
                String strRelease;
                long jLIZJ = interfaceC451700HgjLJ.LIZJ();
                InterfaceC451830Hgw interfaceC451830HgwLIZIZ2 = ((C450450Hei) C450450Hei.LIZ()).LIZIZ();
                long j5 = this.LJFF.f;
                long j6 = j;
                String strValueOf3 = String.valueOf(jLIZJ);
                C451640Hgd c451640Hgd = this.LJFF;
                int i3 = !c451640Hgd.c ? 1 : 0;
                boolean zIsActive2 = c451640Hgd.e.isActive();
                if (result == null) {
                    strRelease = "";
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("errorCode:");
                    sb.append(result.getCode());
                    sb.append(" errorMessage:");
                    sb.append(result.getMessage());
                    strRelease = StringBuilderCache.release(sb);
                }
                interfaceC451830HgwLIZIZ2.onPullRequestResultEvent(j5, j6, strValueOf3, i3, zIsActive2 ? 1 : 0, 0, strRelease, this.LJFF.e.getSceneId(), interfaceC451700HgjLJ.LIZIZ(), i);
                interfaceC451700HgjLJ.LJIJJ(z, z2);
                C451740Hgn c451740HgnLJIIZILJ = interfaceC451700HgjLJ.LJIIZILJ();
                if (c451740HgnLJIIZILJ != null) {
                    this.LJFF.LJIIJ(c451740HgnLJIIZILJ, true);
                }
                C450470Hek.LIZIZ("PullServiceImpl", "request failed, sendDelayTask  for retry");
                this.LJFF.LJI(z, z2);
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x011c  */
            @Override // com.bytedance.common.push.interfaze.ApiCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(X.C451630Hgc r20) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 352
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C451680Hgh.onSuccess(java.lang.Object):void");
            }
        });
    }
}
