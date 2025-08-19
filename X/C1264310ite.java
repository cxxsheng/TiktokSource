package X;

import com.bytedance.crash.monitor.EventMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ite, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1264310ite implements InterfaceC1264400itn {
    public final EventMonitor LIZ;
    public C2048007tT LIZIZ;
    public C1264080itH LIZJ;
    public final RunnableC1265310ivG LIZLLL;

    public RunnableC1265310ivG LIZIZ() {
        return new RunnableC1265310ivG(this.LIZ);
    }

    public final void LIZJ() {
        RunnableC1265310ivG runnableC1265310ivG = this.LIZLLL;
        synchronized (runnableC1265310ivG) {
            if (runnableC1265310ivG.e) {
                return;
            }
            runnableC1265310ivG.e = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init：");
            sb.append(runnableC1265310ivG.d.getAppId());
            StringBuilderCache.release(sb);
            HandlerThreadC1252510iac.post(runnableC1265310ivG);
        }
    }

    public C1264310ite(EventMonitor eventMonitor) {
        this.LIZ = eventMonitor;
        RunnableC1265310ivG runnableC1265310ivGLIZIZ = LIZIZ();
        this.LIZLLL = runnableC1265310ivGLIZIZ;
        if (runnableC1265310ivGLIZIZ.h == null) {
            runnableC1265310ivGLIZIZ.h = new CopyOnWriteArrayList();
        }
        if (!((CopyOnWriteArrayList) runnableC1265310ivGLIZIZ.h).contains(this)) {
            ((CopyOnWriteArrayList) runnableC1265310ivGLIZIZ.h).add(this);
        }
        if (runnableC1265310ivGLIZIZ.f) {
            LIZ(runnableC1265310ivGLIZIZ.b);
        }
    }

    public void LJ(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("custom_event_settings");
        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("allow_service_name")) != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObjectOptJSONObject.optInt(next) == 1) {
                    hashSet.add(next);
                }
            }
        }
        this.LIZIZ = new C2048007tT(hashSet);
    }

    @Override // X.InterfaceC1264400itn
    public void LIZ(JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigChanged:");
        sb.append(this.LIZ.getAppId());
        StringBuilderCache.release(sb);
        C1264610iu8.LIZ();
        if (jSONObject == null) {
            return;
        }
        LIZLLL(jSONObject);
        LJ(jSONObject);
        final RunnableC1264070itG ensureDeliver = this.LIZ.getEnsureDeliver();
        C1264080itH c1264080itH = this.LIZJ;
        ensureDeliver.getClass();
        if (c1264080itH != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateConfig :");
            sb2.append(ensureDeliver.d.getAppId());
            sb2.append(" :");
            sb2.append(c1264080itH);
            StringBuilderCache.release(sb2);
            ensureDeliver.a = c1264080itH;
            HandlerThreadC1252510iac.removeCallbacks(ensureDeliver);
            HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0itJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    RunnableC1264070itG runnableC1264070itG = ensureDeliver;
                    runnableC1264070itG.LIZ();
                    if (runnableC1264070itG.c.size() >= RunnableC1264070itG.f) {
                        runnableC1264070itG.LJIIJ();
                    }
                }
            });
            HandlerThreadC1252510iac.postDelayed(ensureDeliver, 30000L);
        }
        C1264000it9 eventDeliverer = this.LIZ.getEventDeliverer();
        C2048007tT c2048007tT = this.LIZIZ;
        if (c2048007tT == null) {
            eventDeliverer.getClass();
            return;
        }
        while (!eventDeliverer.LIZJ.isEmpty()) {
            C1263620isX c1263620isXPoll = eventDeliverer.LIZJ.poll();
            C1264000it9.LJII.decrementAndGet();
            if (c2048007tT.LIZ(c1263620isXPoll.LIZJ)) {
                eventDeliverer.LIZIZ.add(c1263620isXPoll);
                C1264000it9.LJI.addAndGet(1);
            }
        }
        if (!C1264000it9.LJIIIIZZ) {
            RunnableC1263990it8 runnableC1263990it8 = RunnableC1263990it8.b;
            if (!runnableC1263990it8.a) {
                runnableC1263990it8.a = true;
                C1264000it9.LJIIIIZZ = true;
                HandlerThreadC1252510iac.removeCallbacks(runnableC1263990it8);
                HandlerThreadC1252510iac.postDelayed(runnableC1263990it8, 30000L);
            }
        }
        eventDeliverer.LIZ = c2048007tT;
    }

    public void LIZLLL(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (jSONObject == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("custom_event_settings");
        if (jSONObjectOptJSONObject3 != null) {
            jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("allow_log_type");
        } else {
            jSONObjectOptJSONObject = null;
        }
        boolean z = true;
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObjectOptJSONObject.optInt(next) == 1) {
                    hashSet.add(next);
                }
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("exception_modules");
        boolean z2 = false;
        if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject4.optJSONObject(BgAudioManagerClient.API_CALLBACK_EXCEPTION)) != null) {
            if (jSONObjectOptJSONObject2.optInt("enable_upload") != 1) {
                z = false;
            }
            jSONObject2 = jSONObjectOptJSONObject2.optJSONObject("metric_sampling");
            z2 = z;
        }
        this.LIZJ = new C1264080itH(hashSet, jSONObject2, z2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parseEnsureConfig:");
        sb.append(this.LIZ.mAppId);
        sb.append(" ");
        sb.append(this.LIZJ);
        StringBuilderCache.release(sb);
        C1264610iu8.LIZ();
    }
}
