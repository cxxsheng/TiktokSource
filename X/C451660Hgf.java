package X;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.service.manager.pull.PullConfiguration;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.model.Result;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.pull.PullScene;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Observable;
import java.util.Observer;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0Hgf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451660Hgf implements InterfaceC450500Hen, WeakHandler.IHandler, Observer {
    public WeakHandler a;
    public PthreadHandlerThreadV2 b;
    public boolean c;
    public long d;
    public long e;
    public PullConfiguration f;
    public long g;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1593m;
    public C450480Hel o;
    public final AtomicBoolean h = new AtomicBoolean(false);
    public final AtomicBoolean i = new AtomicBoolean(false);
    public final AtomicBoolean j = new AtomicBoolean(false);
    public final AtomicBoolean k = new AtomicBoolean(false);
    public final Set<InterfaceC451870Hh0> n = new HashSet();

    @Override // X.InterfaceC450500Hen
    public final PullConfiguration LIZ() {
        return this.f;
    }

    @Override // X.InterfaceC450500Hen
    public final long LIZIZ() {
        return this.g;
    }

    @Override // X.InterfaceC450500Hen
    public final void LIZJ() {
        C450470Hek.LIZIZ("V3PullServiceImpl", "[requestLocalPush]do nothing  because v2 pull not support");
    }

    @Override // X.InterfaceC450500Hen
    public final void initOnApplication() {
        if (this.i.compareAndSet(false, true)) {
            PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
            String strLJIIIIZZ = ToolUtils.LJIIIIZZ(pushCommonConfiguration.mApplication);
            this.l = ToolUtils.LJJIIZ(pushCommonConfiguration.mApplication);
            boolean zLJJIFFI = ToolUtils.LJJIFFI(pushCommonConfiguration.mApplication);
            this.f1593m = zLJJIFFI;
            if (!this.l && !zLJJIFFI) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init for ");
                sb.append(strLJIIIIZZ);
                sb.append(" process, not worker or smp , do nothing");
                C450470Hek.LIZIZ("V3PullServiceImpl", StringBuilderCache.release(sb));
                return;
            }
            final ProcessEnum processEnumLJII = ToolUtils.LJII(pushCommonConfiguration.mApplication);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initOnApplication on ");
            sb2.append(processEnumLJII.processSuffix);
            sb2.append(" process");
            C450470Hek.LIZIZ("V3PullServiceImpl", StringBuilderCache.release(sb2));
            C0HD7.LIZ(new Runnable() { // from class: X.0Hf0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    String strLIZ = C441120HBj.LIZIZ().LIZ();
                    if (!TextUtils.isEmpty(strLIZ)) {
                        C451660Hgf c451660Hgf = this.b;
                        if (c451660Hgf.f1593m) {
                            String str = processEnumLJII.processSuffix;
                            if (c451660Hgf.l) {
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

    @Override // X.InterfaceC450500Hen
    public final void requestAndShowContent(final String str) {
        InterfaceC451870Hh0 interfaceC451870Hh0 = new InterfaceC451870Hh0() { // from class: X.0Hgu
            @Override // X.InterfaceC451870Hh0
            public final void onResult(boolean z) {
                C451660Hgf c451660Hgf = this.LIZ;
                String str2 = str;
                c451660Hgf.getClass();
                if (z) {
                    C450470Hek.LIZIZ("V3PullServiceImpl", "[requestAndShowContent]init success");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[requestAndShowContent]send MSG_TRIGGER_PULL_FROM_HOST for ");
                    sb.append(str2);
                    C450470Hek.LIZIZ("V3PullServiceImpl", StringBuilderCache.release(sb));
                    c451660Hgf.a.sendMessage(c451660Hgf.a.obtainMessage(10072, str2));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[requestAndShowContent]can't start pull for ");
                sb2.append(str2);
                sb2.append(" because pullService init failed");
                C450470Hek.LIZIZ("V3PullServiceImpl", StringBuilderCache.release(sb2));
            }
        };
        if (this.a != null) {
            interfaceC451870Hh0.onResult(true);
            return;
        }
        synchronized (this.n) {
            ((HashSet) this.n).add(interfaceC451870Hh0);
        }
    }

    public final void LJ(boolean z) {
        synchronized (this.n) {
            Iterator it = ((HashSet) this.n).iterator();
            while (it.hasNext()) {
                ((InterfaceC451870Hh0) it.next()).onResult(z);
            }
            ((HashSet) this.n).clear();
        }
    }

    @Override // X.InterfaceC450500Hen
    public final void start(PullConfiguration pullConfiguration) {
        if (!this.h.compareAndSet(false, true)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start for ");
            sb.append(pullConfiguration.getProcessName());
            sb.append(" process, has started , do nothing");
            C450470Hek.LIZIZ("V3PullServiceImpl", StringBuilderCache.release(sb));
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
            sb2.append(" process, isAllowUseNewV3Api is false, do nothing");
            C450470Hek.LIZIZ("V3PullServiceImpl", StringBuilderCache.release(sb2));
            LJ(false);
            return;
        }
        this.f = pullConfiguration;
        this.g = System.currentTimeMillis();
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("pullThread");
        this.b = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        WeakHandler weakHandler = new WeakHandler(this.b.getLooper(), this);
        QmiHandler.setName2(weakHandler, "V3PullServiceImpl_start_mHandler");
        this.a = weakHandler;
        this.c = C0HBG.LIZLLL();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("start on ");
        sb3.append(pullConfiguration.getProcessName());
        sb3.append(" process success,mIsInBackGround:");
        sb3.append(this.c);
        sb3.append(" mHasColdLaunch:");
        sb3.append(this.j.get());
        C450470Hek.LIZIZ("V3PullServiceImpl", StringBuilderCache.release(sb3));
        if (this.f1593m) {
            this.o = ((C450450Hei) C450450Hei.LIZ()).LJ().LJJIII();
            ActivityLifecycleObserver.getIns().addObserver(this);
            if (!this.j.get() && !this.c) {
                this.a.sendEmptyMessage(10065);
            }
        } else if (this.l) {
            this.a.sendEmptyMessage(10064);
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("start pull failed because cur process is not target process:");
            sb4.append(this.f.getProcessName());
            C450470Hek.LIZ("V3PullServiceImpl", StringBuilderCache.release(sb4));
        }
        LJ(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x051b  */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMsg(android.os.Message r23) {
        /*
            Method dump skipped, instructions count: 1360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C451660Hgf.handleMsg(android.os.Message):void");
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        if (!this.f1593m) {
            C450470Hek.LIZIZ("V3PullServiceImpl", "app ground status changed but cur is not main process,do nothing");
            return;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("app ground status changed , isInBackGround is ");
        sb.append(zBooleanValue);
        C450470Hek.LIZIZ("V3PullServiceImpl", StringBuilderCache.release(sb));
        if (!this.c) {
            if (zBooleanValue) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                long j = jUptimeMillis - this.d;
                long j2 = this.o.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("interval:");
                sb2.append(j);
                sb2.append(" backgroundMinIntervalInMill:");
                sb2.append(j2);
                C450470Hek.LIZIZ("V3PullServiceImpl", StringBuilderCache.release(sb2));
                if (j > j2) {
                    C450470Hek.LIZIZ("V3PullServiceImpl", "app from foreground to background");
                    this.a.sendEmptyMessage(10071);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("app from foreground to background,but do nothing because curTime - mBackGroundTime=");
                    sb3.append(j);
                    sb3.append(" < backgroundMinIntervalInMill");
                    C450470Hek.LIZIZ("V3PullServiceImpl", StringBuilderCache.release(sb3));
                }
                this.d = jUptimeMillis;
                this.c = true;
                return;
            }
            return;
        }
        if (zBooleanValue) {
            return;
        }
        C450470Hek.LIZIZ("V3PullServiceImpl", "app from background to foreground");
        this.c = false;
        if (!this.j.get()) {
            this.a.sendEmptyMessage(10065);
            return;
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        long j3 = jUptimeMillis2 - this.e;
        long j4 = this.o.LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("interval:");
        sb4.append(j3);
        sb4.append(" foregroundMinIntervalInMill:");
        sb4.append(j4);
        C450470Hek.LIZIZ("V3PullServiceImpl", StringBuilderCache.release(sb4));
        if (j3 > j4) {
            C450470Hek.LIZIZ("V3PullServiceImpl", "app from background to foreground");
            this.a.sendEmptyMessage(10073);
        } else {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("app from background to foreground,but do nothing because curTime - mLastForeGroundTime=");
            sb5.append(j3);
            sb5.append(" < foregroundMinIntervalInMill");
            C450470Hek.LIZIZ("V3PullServiceImpl", StringBuilderCache.release(sb5));
        }
        this.e = jUptimeMillis2;
    }

    @Override // X.InterfaceC450500Hen
    public final void LIZLLL(Context context, int i, final PullScene pullScene) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setBadgeNumberFromHost]badgeNumber:");
        sb.append(i);
        sb.append(" scene:");
        sb.append(pullScene.sceneStr);
        C450470Hek.LIZIZ("V3PullServiceImpl", StringBuilderCache.release(sb));
        if (!ToolUtils.LJJIFFI(context)) {
            C450470Hek.LIZJ("V3PullServiceImpl", "[setBadgeNumberFromHost]do nothing because cur is not main process");
            return;
        }
        initOnApplication();
        C451730Hgm c451730Hgm = (C451730Hgm) ((C450450Hei) C450450Hei.LIZ()).LJFF();
        c451730Hgm.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[setHostBadgeNumber]badgeNumber:");
        sb2.append(i);
        C450470Hek.LIZIZ("PullStrategyRequestServiceImpl", StringBuilderCache.release(sb2));
        c451730Hgm.LIZ = i;
        InterfaceC451870Hh0 interfaceC451870Hh0 = new InterfaceC451870Hh0() { // from class: X.0Hgi
            @Override // X.InterfaceC451870Hh0
            public final void onResult(boolean z) {
                int i2;
                int i3;
                C451660Hgf c451660Hgf = this.LIZ;
                PullScene pullScene2 = pullScene;
                c451660Hgf.getClass();
                if (z) {
                    C450470Hek.LIZIZ("V3PullServiceImpl", "[setBadgeNumberFromHost]init success");
                    C451720Hgl c451720HglLJJII = ((C450450Hei) C450450Hei.LIZ()).LJ().LJJII();
                    if (c451720HglLJJII != null) {
                        int i4 = C451890Hh2.LIZ[pullScene2.ordinal()];
                        if (i4 != 1) {
                            if (i4 != 2) {
                                if (i4 == 3) {
                                    i2 = c451720HglLJJII.LIZJ;
                                }
                            } else {
                                i2 = c451720HglLJJII.LIZIZ;
                            }
                        } else {
                            i2 = c451720HglLJJII.LIZ;
                        }
                        if (i2 == 1) {
                            InterfaceC450520Hep interfaceC450520HepLJFF = ((C450450Hei) C450450Hei.LIZ()).LJFF();
                            long j = c451660Hgf.g;
                            boolean z2 = !c451660Hgf.c;
                            boolean zIsActive = c451660Hgf.f.isActive();
                            int sceneId = c451660Hgf.f.getSceneId();
                            int iLIZIZ = ((C450450Hei) C450450Hei.LIZ()).LJ().LIZIZ();
                            int iLJJIFFI = ((C450450Hei) C450450Hei.LIZ()).LJ().LJJIFFI();
                            String str = pullScene2.sceneStr;
                            C451730Hgm c451730Hgm2 = (C451730Hgm) interfaceC450520HepLJFF;
                            c451730Hgm2.getClass();
                            Result result = new Result();
                            C451720Hgl c451720HglLJJII2 = ((C450450Hei) C450450Hei.LIZ()).LJ().LJJII();
                            int i5 = C451880Hh1.LIZ[pullScene2.ordinal()];
                            if (i5 != 1) {
                                if (i5 != 2) {
                                    if (i5 != 3) {
                                        result.withCode(0);
                                        result.withDetailCode(105);
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("invalid scene:");
                                        sb3.append(str);
                                        result.withMessage(StringBuilderCache.release(sb3));
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("[setBadgeNumberFromHost]request result:");
                                        sb4.append(result);
                                        C450470Hek.LIZIZ("V3PullServiceImpl", StringBuilderCache.release(sb4));
                                        long j2 = c451660Hgf.g;
                                        long requestId = result.getRequestId();
                                        c451660Hgf.LJFF(c451660Hgf.f.getSceneId(), j2, requestId, result.allowRequestPull() ? 1 : 0, result.getMessage(), "switch_to_background", null, c451660Hgf.f.isActive() ? 1 : 0);
                                        return;
                                    }
                                    i3 = c451720HglLJJII2.LIZJ;
                                } else {
                                    i3 = c451720HglLJJII2.LIZIZ;
                                }
                            } else {
                                i3 = c451720HglLJJII2.LIZ;
                            }
                            result = c451730Hgm2.LIZ(j, str, null, i3, sceneId, iLIZIZ, iLJJIFFI, z2, zIsActive);
                            StringBuilder sb42 = StringBuilderCache.get();
                            sb42.append("[setBadgeNumberFromHost]request result:");
                            sb42.append(result);
                            C450470Hek.LIZIZ("V3PullServiceImpl", StringBuilderCache.release(sb42));
                            long j22 = c451660Hgf.g;
                            long requestId2 = result.getRequestId();
                            c451660Hgf.LJFF(c451660Hgf.f.getSceneId(), j22, requestId2, result.allowRequestPull() ? 1 : 0, result.getMessage(), "switch_to_background", null, c451660Hgf.f.isActive() ? 1 : 0);
                            return;
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("[setBadgeNumberFromHost]cur scene strategy is ");
                        sb5.append(i2);
                        sb5.append(" so not execute STRATEGY_VERSION_MESSAGE_TAB PullStrategy");
                        C450470Hek.LIZIZ("V3PullServiceImpl", StringBuilderCache.release(sb5));
                        return;
                    }
                    C450470Hek.LIZJ("V3PullServiceImpl", "[setBadgeNumberFromHost]pullStrategyFromCache is null");
                    i2 = -1;
                    StringBuilder sb52 = StringBuilderCache.get();
                    sb52.append("[setBadgeNumberFromHost]cur scene strategy is ");
                    sb52.append(i2);
                    sb52.append(" so not execute STRATEGY_VERSION_MESSAGE_TAB PullStrategy");
                    C450470Hek.LIZIZ("V3PullServiceImpl", StringBuilderCache.release(sb52));
                    return;
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("[setBadgeNumberFromHost]can't start pull for ");
                sb6.append(pullScene2);
                sb6.append(" because pullService init failed");
                C450470Hek.LIZIZ("V3PullServiceImpl", StringBuilderCache.release(sb6));
            }
        };
        if (this.a != null) {
            interfaceC451870Hh0.onResult(true);
            return;
        }
        synchronized (this.n) {
            ((HashSet) this.n).add(interfaceC451870Hh0);
        }
    }

    public final void LJFF(int i, long j, long j2, int i2, String str, String str2, String str3, int i3) {
        if (!this.k.compareAndSet(false, true)) {
            C450470Hek.LIZIZ("V3PullServiceImpl", "[onPullStart]not report pull start event because cur process has reported");
        } else {
            C450470Hek.LIZIZ("V3PullServiceImpl", "[onPullStart]report pull start event now");
            ((C450450Hei) C450450Hei.LIZ()).LIZIZ().onPullStartEvent(j, j2, i, i2, str, i3, str2, str3);
        }
    }
}
