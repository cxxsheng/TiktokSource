package X;

import Y.AObjectS163S0100000_25;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.pendant.atom.impl.setting.PendantVideoInfoThreadPool;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0egn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102580egn implements InterfaceC1102510egg {
    public InterfaceC1107040enz LIZ;
    public final CopyOnWriteArrayList<InterfaceC1102540egj> LIZIZ = new CopyOnWriteArrayList<>();
    public final ExecutorService LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();

    public final void LIZJ() {
        if (this.LIZ == null) {
            C1039703vE.LIZ.getClass();
            Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
            if (obj == null) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inject not found: ");
                sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
            }
            C1104270ejW value = null;
            if (!(obj instanceof InterfaceC1107040enz)) {
                obj = null;
            }
            InterfaceC1107040enz interfaceC1107040enz = (InterfaceC1107040enz) obj;
            this.LIZ = interfaceC1107040enz;
            if (interfaceC1107040enz != null) {
                interfaceC1107040enz.LJIIL(ProcessLifecycleOwner.Companion.get(), new AObjectS163S0100000_25(this, 42));
            }
            InterfaceC1107040enz interfaceC1107040enz2 = this.LIZ;
            if (interfaceC1107040enz2 != null) {
                value = interfaceC1107040enz2.getValue();
            }
            LIZLLL(value);
            if (!EventBusWrapper.isRegistered(this)) {
                EventBusWrapper.register(this);
                return;
            }
            return;
        }
        C1102220egD.LIZ("VideoInfoAtomService", "already init");
    }

    @Override // X.InterfaceC1102510egg
    public final C1102960ehP getCurrentVideoInfo() {
        C1104270ejW c1104270ejW;
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1107040enz)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 == null || (c1104270ejW = (C1104270ejW) interfaceC1103330ei0.getValue()) == null) {
            return null;
        }
        return new C1102960ehP(c1104270ejW.LIZ, c1104270ejW.LIZIZ, c1104270ejW.LIZLLL, c1104270ejW.LJ);
    }

    @Override // X.InterfaceC1102510egg
    public final void LIZ(InterfaceC1102540egj listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZJ();
        this.LIZIZ.add(listener);
    }

    @Override // X.InterfaceC1102510egg
    public final void LIZIZ(InterfaceC1102540egj listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.remove(listener);
    }

    @Subscribe
    public final void onServiceReplace(C1106150emY event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1102220egD.LIZ("VideoInfoAtomService", "onServiceReplace");
        this.LIZ = null;
        LIZJ();
    }

    public final void LIZLLL(C1104270ejW c1104270ejW) {
        final C1102960ehP c1102960ehP;
        String str = null;
        if (c1104270ejW == null) {
            c1102960ehP = null;
        } else {
            c1102960ehP = new C1102960ehP(c1104270ejW.LIZ, c1104270ejW.LIZIZ, c1104270ejW.LIZLLL, c1104270ejW.LJ);
        }
        boolean z = true;
        if (((Number) PendantVideoInfoThreadPool.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onVideoInfoChangeInnerWithThreadPool：");
            if (c1102960ehP != null) {
                str = c1102960ehP.LIZIZ;
            }
            sb.append(str);
            ALog.i("VideoInfoAtomService", StringBuilderCache.release(sb));
            this.LIZJ.submit(new Runnable() { // from class: X.0egl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator<InterfaceC1102540egj> it = this.a.LIZIZ.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        try {
                            it.next().LIZ(c1102960ehP);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.ato.im.VideoInfoAtomService$onVideoInfoChangeInnerWithThreadPool$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            });
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onVideoInfoChange：");
        if (c1102960ehP != null) {
            str = c1102960ehP.LIZIZ;
        }
        sb2.append(str);
        ALog.i("VideoInfoAtomService", StringBuilderCache.release(sb2));
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0egk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<InterfaceC1102540egj> it = this.a.LIZIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    try {
                        it.next().LIZ(c1102960ehP);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.ato.im.VideoInfoAtomService$onVideoInfoChangeInner$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }));
    }
}
