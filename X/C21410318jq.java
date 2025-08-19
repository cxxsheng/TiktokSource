package X;

import X.C0H2B;
import X.C21410318jq;
import X.C21410518js;
import android.os.SystemClock;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "use AVPerformanceManager")
/* renamed from: X.18jq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21410318jq {
    public final String LIZ;
    public final C21410518js LIZIZ;
    public C21410518js LIZJ;
    public LinkedList<C21410518js> LIZLLL;
    public final RunnableC21388418gJ LJ;
    public boolean LJFF;
    public boolean LJI;
    public long LJII;
    public int LJIIIIZZ;

    public final void LIZ() {
        synchronized (this) {
        }
    }

    public final void LIZIZ() {
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        this.LJII = SystemClock.uptimeMillis();
        this.LIZLLL.clear();
        if (C21410418jr.c == null) {
            synchronized (C21410418jr.class) {
                if (C21410418jr.c == null) {
                    C21410418jr.c = new C21410418jr();
                }
            }
        }
        C21410418jr c21410418jr = C21410418jr.c;
        ((ArrayList) c21410418jr.a).add(this);
        if (!c21410418jr.b) {
            MainThreadMonitor mainThreadMonitor = MainThreadMonitor.LJJII;
            if (!mainThreadMonitor.LJJIFFI) {
                c21410418jr.b = false;
            } else {
                mainThreadMonitor.LIZLLL(c21410418jr);
                c21410418jr.b = true;
            }
        }
    }

    public final void LIZJ() throws NoSuchFieldException, SecurityException {
        if (!this.LJFF) {
            return;
        }
        this.LJFF = false;
        if (this.LJI) {
            QmiHandler.removeCallbacks2(ThreadUtils.getMainThreadHandler(), this.LJ);
        }
        this.LJI = false;
        if (C21410418jr.c == null) {
            synchronized (C21410418jr.class) {
                if (C21410418jr.c == null) {
                    C21410418jr.c = new C21410418jr();
                }
            }
        }
        C21410418jr c21410418jr = C21410418jr.c;
        ((ArrayList) c21410418jr.a).remove(this);
        if (((ArrayList) c21410418jr.a).isEmpty() && c21410418jr.b) {
            MainThreadMonitor mainThreadMonitor = MainThreadMonitor.LJJII;
            if (!mainThreadMonitor.LJJIFFI) {
                c21410418jr.b = false;
            } else {
                mainThreadMonitor.LJIIJJI(c21410418jr);
                c21410418jr.b = false;
            }
        }
        final LinkedList<C21410518js> linkedList = this.LIZLLL;
        this.LIZLLL = new LinkedList<>();
        final long jUptimeMillis = SystemClock.uptimeMillis() - this.LJII;
        AsyncEventManager.getInstance().post(new Runnable() { // from class: com.ss.android.ugc.aweme.performance.CreativeBlockMonitor$handleBlockData$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Iterator<C21410518js> it = linkedList.iterator();
                long j = 0;
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                while (it.hasNext()) {
                    C21410518js next = it.next();
                    j += next.LIZJ - next.LIZ;
                    if (next.LJFF) {
                        i++;
                    }
                    if (next.LJ) {
                        i2++;
                    }
                    if (next.LIZLLL) {
                        i3++;
                    }
                }
                final JSONObject jSONObject = new JSONObject();
                C21410318jq c21410318jq = this;
                long j2 = jUptimeMillis;
                LinkedList<C21410518js> linkedList2 = linkedList;
                jSONObject.put(Scene.SCENE_SERVICE, c21410318jq.LIZ);
                jSONObject.put("duration", j2);
                jSONObject.put("block_count", linkedList2.size());
                jSONObject.put("block_duration", j);
                jSONObject.put("block_count_on_frame", i);
                jSONObject.put("delay_doFrame_count", i2);
                jSONObject.put("delay_input_count", i3);
                C21410318jq c21410318jq2 = this;
                synchronized (c21410318jq2) {
                    c21410318jq2.getClass();
                }
                C0H2B.LJI().post(new Runnable() { // from class: com.ss.android.ugc.aweme.performance.CreativeBlockMonitor$handleBlockData$1.3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CreativeMonitorExperiment.LJII("tool_performance_fps_info", new ALambdaS896S0100000_12(jSONObject, 672));
                    }
                });
            }
        });
        this.LJII = 0L;
        C21410518js c21410518js = this.LIZIZ;
        c21410518js.LIZ = -1L;
        c21410518js.LIZIZ = null;
        c21410518js.LIZJ = -1L;
        c21410518js.LIZLLL = false;
        c21410518js.LJ = false;
        c21410518js.LJFF = false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.18gJ] */
    public C21410318jq(String mScene) {
        Intrinsics.checkNotNullParameter(mScene, "mScene");
        this.LIZ = mScene;
        this.LIZIZ = new C21410518js(-1L, null);
        this.LIZLLL = new LinkedList<>();
        this.LJ = new Runnable() { // from class: X.18gJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NoSuchFieldException, SecurityException {
                this.a.LIZJ();
            }
        };
        this.LJIIIIZZ = 1000;
    }
}
