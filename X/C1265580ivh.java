package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.monitor.EventMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.slardar.config.IConfigListener;
import com.bytedance.services.slardar.config.IConfigManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ivh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265580ivh extends RunnableC1265310ivG implements IConfigListener {
    public CallbackRunnable _d_p;
    public volatile int k;
    public IConfigManager l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC1266630ixO f3113m;
    public volatile boolean n;

    @Override // com.bytedance.services.slardar.config.IConfigListener
    public final void onReady() {
    }

    @Override // X.RunnableC1265310ivG
    public final void LIZIZ() throws IOException {
        if (!C442860HIb.LJ(C1264990iuk.LJ())) {
            super.LIZIZ();
            return;
        }
        try {
            IConfigManager iConfigManager = (IConfigManager) ServiceManager.getService(IConfigManager.class);
            this.l = iConfigManager;
            if (iConfigManager != null) {
                iConfigManager.registerConfigListener(this);
            }
            HandlerThreadC1252510iac.postDelayed(this.f3113m, 2000L);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.con1.InnerConfigManager", "incon", "java/lang/Throwable", ProfileManager.VERSION);
            super.LIZIZ();
        }
    }

    public final void LJIIIIZZ() throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryGetConfigFromApm isReady:");
        sb.append(this.n);
        StringBuilderCache.release(sb);
        if (this.n) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryGetConfigFromApm mTryCount:");
        sb2.append(this.k);
        StringBuilderCache.release(sb2);
        if (this.k >= 30) {
            HandlerThreadC1252510iac.removeCallbacks(this.f3113m);
            super.LIZIZ();
        } else {
            if (this.l == null) {
                IConfigManager iConfigManager = (IConfigManager) ServiceManager.getService(IConfigManager.class);
                this.l = iConfigManager;
                if (iConfigManager != null) {
                    iConfigManager.registerConfigListener(this);
                }
            }
            HandlerThreadC1252510iac.removeCallbacks(this.f3113m);
            HandlerThreadC1252510iac.postDelayed(this.f3113m, 2000L);
        }
        this.k++;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ixO] */
    public C1265580ivh(EventMonitor eventMonitor) {
        super(eventMonitor);
        this.f3113m = new Runnable() { // from class: X.0ixO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IOException {
                this.a.LJIIIIZZ();
            }
        };
    }

    @Override // com.bytedance.services.slardar.config.IConfigListener
    public final void onRefresh(final JSONObject jSONObject, boolean z) {
        this.n = true;
        HandlerThreadC1252510iac.removeCallbacks(this);
        HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0ix2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.b.LJFF(jSONObject);
            }
        });
    }
}
