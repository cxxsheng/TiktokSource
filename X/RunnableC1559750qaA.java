package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.iesgurd.IESGurdKit;
import com.bytedance.iesgurd.meta.PrepareMeta;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0qaA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1559750qaA implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1560370qbA a;
    public final /* synthetic */ PrepareMeta b;

    public RunnableC1559750qaA(C1560370qbA c1560370qbA, PrepareMeta prepareMeta) {
        this.a = c1560370qbA;
        this.b = prepareMeta;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long version = this.b.getVersion();
        try {
            GeckoUpdateListener geckoUpdateListener = this.a.LIZLLL;
            if (geckoUpdateListener != null) {
                geckoUpdateListener.onActivateSuccess(this.b.getPack());
                geckoUpdateListener.onUpdateSuccess(this.b.getPack(), version);
                geckoUpdateListener.onUpdateSuccess(this.b.getChannel(), version);
            }
            Iterator it = ((CopyOnWriteArraySet) C1531890prE.LIZ).iterator();
            while (it.hasNext()) {
                GeckoUpdateListener geckoUpdateListener2 = (GeckoUpdateListener) it.next();
                geckoUpdateListener2.onActivateSuccess(this.b.getPack());
                geckoUpdateListener2.onUpdateSuccess(this.b.getPack(), version);
                geckoUpdateListener2.onUpdateSuccess(this.b.getChannel(), version);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.iesgurd.upd.Updater$onEventUpdateSuccess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEventUpdateSuccess exception: ");
            sb.append(th.getMessage());
            GeckoLogger.LJFF(StringBuilderCache.release(sb));
        }
        C1559740qa9 c1559740qa9 = this.a.LJFF;
        String channel = this.b.getChannel();
        if (c1559740qa9.LJIIJJI != null) {
            c1559740qa9.LIZJ(channel, new C404600Fmx(true, version, null));
        }
        this.b.getAccessKey();
        this.b.getChannel();
        this.b.getLocalVersion();
        Iterator it2 = ((ConcurrentHashMap) IESGurdKit.LIZ).entrySet().iterator();
        while (it2.hasNext()) {
            ((InterfaceC1557390qWM) ((Map.Entry) it2.next()).getValue()).LIZJ();
        }
    }
}
