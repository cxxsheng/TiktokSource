package Y;

import X.C1149740fur;
import X.C1730050v0q;
import X.C1860330yOy;
import X.C535600Ksl;
import X.InterfaceC1237800iCt;
import com.aweme.im.platform.host.basic.performance.wrapper.TriggerTypeStub;
import com.aweme.im.platform.host.basic.performance.wrapper.WorkTypeStub;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.im.core.api.client.RefreshStrangerSource;
import com.bytedance.ies.im.core.api.exp.IMServiceInitOptAB;
import com.bytedance.ies.im.core.opt.SDKMessagePuller;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.model.cache.LIRSCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.consult.IMConsultMsgManager;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.task.IMTaskManager;
import com.ss.android.ugc.aweme.im.sdk.core.task2.IMTaskTrigger;
import com.ss.android.ugc.aweme.im.sdk.monitor.IMGlobalMemoryMonitorAB;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.LinkedHashMap;
import java.util.Random;
import java.util.concurrent.Callable;

/* loaded from: classes31.dex */
public class ARunnableS161S0000000_36 implements Runnable {
    public final int $t;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS161S0000000_36(int i) {
        this.$t = i;
    }

    public static final void run$1(ARunnableS161S0000000_36 aRunnableS161S0000000_36) {
        C1149740fur.LIZIZ.clear();
        PlatformAbility.LIZIZ.getGlobalPlane().LIZ();
    }

    public static final void run$0(ARunnableS161S0000000_36 aRunnableS161S0000000_36) {
        if (IMServiceInitOptAB.LJFF()) {
            IMTaskTrigger.LIZ(2);
            return;
        }
        if (IMServiceInitOptAB.LJI()) {
            IMTaskTrigger.LIZ(2);
        }
        IMTaskManager.LIZ(C535600Ksl.LIZ);
        PlatformAbility.LIZIZ.getLego().LJ(new InterfaceC1237800iCt() { // from class: X.0yYj
            @Override // X.InterfaceC1237800iCt
            public final TriggerTypeStub triggerType() {
                return TriggerTypeStub.TASK_BOOT_FINISH;
            }

            @Override // X.InterfaceC1237800iCt
            public final WorkTypeStub type() {
                return WorkTypeStub.BOOT_FINISH;
            }

            @Override // X.InterfaceC1237800iCt
            public final int targetProcess() {
                C1748310vUI.LIZ();
                return 233832311;
            }

            @Override // X.InterfaceC1237800iCt
            public final void run() {
                IMTaskManager.LIZ(C535590Ksk.LIZ);
                ImTask.callInBackground("IMInitAfterBootFinishTask_run", new Callable() { // from class: X.0yUX
                    /* JADX WARN: Can't wrap try/catch for region: R(34:0|2|(1:4)|5|(1:7)|8|(1:10)|11|(1:13)|14|(21:(0)|40|91|41|44|(4:93|46|(4:48|(3:50|(2:52|109)(2:53|(2:55|108)(1:110))|56)|107|57)|58)|61|95|62|(3:64|(2:66|(1:105)(2:70|102))(1:103)|71)|101|72|(2:75|73)|106|76|79|(2:81|(1:83))|84|(1:88)|89|90)(1:39)|17|(4:20|(4:22|(1:26)|27|98)(2:29|(1:99)(4:31|(1:37)|38|100))|28|18)|97|40|91|41|44|(0)|61|95|62|(0)|101|72|(1:73)|106|76|79|(0)|84|(2:86|88)|89|90) */
                    /* JADX WARN: Code restructure failed: missing block: B:42:0x0213, code lost:
                    
                        r5 = move-exception;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:43:0x0214, code lost:
                    
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, "c.s.a.u.aw.i.bu.filepreviewpage.biz.fil11", "cletem1fol8", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r5));
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:77:0x02fb, code lost:
                    
                        r2 = move-exception;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:78:0x02fc, code lost:
                    
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.s.a.u.aw.i.bu.desktopfriendpage.ut.imr3", "cleanExpiredRes", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r2));
                     */
                    /* JADX WARN: Removed duplicated region for block: B:64:0x027b A[Catch: all -> 0x02fb, TryCatch #2 {all -> 0x02fb, blocks: (B:62:0x026e, B:64:0x027b, B:66:0x028d, B:68:0x02af, B:70:0x02c3, B:71:0x02c6, B:72:0x02c9, B:73:0x02cd, B:75:0x02d3, B:76:0x02f5), top: B:95:0x026e }] */
                    /* JADX WARN: Removed duplicated region for block: B:75:0x02d3 A[Catch: all -> 0x02fb, LOOP:2: B:73:0x02cd->B:75:0x02d3, LOOP_END, TryCatch #2 {all -> 0x02fb, blocks: (B:62:0x026e, B:64:0x027b, B:66:0x028d, B:68:0x02af, B:70:0x02c3, B:71:0x02c6, B:72:0x02c9, B:73:0x02cd, B:75:0x02d3, B:76:0x02f5), top: B:95:0x026e }] */
                    /* JADX WARN: Removed duplicated region for block: B:81:0x030e  */
                    /* JADX WARN: Removed duplicated region for block: B:93:0x022b A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    @Override // java.util.concurrent.Callable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object call() {
                        /*
                            Method dump skipped, instructions count: 859
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.CallableC1863780yUX.call():java.lang.Object");
                    }
                });
                final C1866420yYn c1866420yYn = (C1866420yYn) ABManager.getInstance().getValueSafely(true, "im_global_memory_setting", 31744, C1866420yYn.class, IMGlobalMemoryMonitorAB.LIZ);
                if (c1866420yYn != null && c1866420yYn.LIZ() && new Random().nextFloat() <= c1866420yYn.LJ()) {
                    long j = 60;
                    long j2 = 1000;
                    new PthreadTimer("ImGlobalMemoryMonitor").schedule(new TransmitTimerTask() { // from class: X.0yYl
                        public CallbackRunnable _d_p;

                        @Override // java.util.TimerTask, java.lang.Runnable
                        public final void run() {
                            try {
                                StackCarrier.replay(this);
                                LIZ();
                            } finally {
                                StackCarrier.restore(this);
                            }
                        }

                        public final void LIZ() {
                            String strValueOf = String.valueOf(!ActivityLifeObserver.getInstance().isForeground());
                            String strValueOf2 = String.valueOf((c1866420yYn.LJFF() + (C1866500yYv.LIZ * c1866420yYn.LIZIZ())) * 60 * 1000);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.putAll(((LIRSCache) C1723450uqC.LIZ().LJIILIIL()).LIZ());
                            linkedHashMap.put("is_background", strValueOf);
                            linkedHashMap.put("collect_time_point", strValueOf2);
                            C1866710yZG.LJFF("im_memory_info_conv", linkedHashMap);
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            IMUserRepository.LIZ.getClass();
                            linkedHashMap2.putAll(IMUserRepository.LJIILIIL().LIZ());
                            linkedHashMap2.put("is_background", strValueOf);
                            linkedHashMap2.put("collect_time_point", strValueOf2);
                            C1866710yZG.LJFF("im_memory_info_user", linkedHashMap2);
                            C1866500yYv.LIZ++;
                        }
                    }, c1866420yYn.LJFF() * j * j2, c1866420yYn.LIZIZ() * j * j2);
                }
            }
        });
    }

    public static final void run$2(ARunnableS161S0000000_36 aRunnableS161S0000000_36) {
        C1730050v0q.LIZ().getClass();
        IMTaskTrigger.LIZ(32);
        SDKManager.o.onSessionListTabShow();
        C1730050v0q.LIZ().getClass();
        SDKMessagePuller.LIZ.LIZLLL(4, "onSessionListTabShow");
        C1860330yOy.LIZ().LIZ(RefreshStrangerSource.MESSAGE_TAB);
        IMConsultMsgManager.LIZJ();
        C1730050v0q.LIZ().getClass();
        SDKManager.LJIILJJIL("enter_session_list");
    }
}
