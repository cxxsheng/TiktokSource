package X;

import android.text.TextUtils;
import com.bytedance.frameworks.baselib.network.asynctask.NetworkAsyncTaskType;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.ttnet.priority.TTHttpCallPriorityControl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1A53, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A53 extends C1A54 {
    public final C1A55 LJ = new C1A55();
    public final Set<String> LJFF = new CopyOnWriteArraySet();
    public final Set<String> LJI = new CopyOnWriteArraySet();
    public final Set<String> LJII = new CopyOnWriteArraySet();
    public int LJIIIIZZ = 5000;
    public int LJIIIZ = 5000;
    public final AtomicLong LJIIJ = new AtomicLong(0);
    public final Set<Request> LJIIJJI = new CopyOnWriteArraySet();

    @Override // X.C1A54
    public final TTHttpCallPriorityControl.ModeType LIZLLL() {
        return TTHttpCallPriorityControl.ModeType.RUNTIME_DELAY;
    }

    @Override // X.C1A54
    public final void LIZJ() {
        super.LIZJ();
        this.LIZ.LIZJ();
    }

    @Override // X.C1A54, com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl
    public final void notifyRequestCompleted(final Request request) {
        C1A5C.LIZ(NetworkAsyncTaskType.NETWORK).LIZIZ(new C1A5D() { // from class: X.1A59
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (((CopyOnWriteArraySet) this.b.LJIIJJI).remove(request) && ((CopyOnWriteArraySet) this.b.LJIIJJI).size() == 0) {
                    this.b.LIZ.LIZJ();
                }
            }
        });
    }

    @Override // com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl
    public final void maybeDropRequestOrBlockingDelay(Request request) {
        if (LJ(request)) {
            this.LIZ.LJ(request, false, true, this.LJIIIZ);
        }
    }

    public final boolean LJ(Request request) {
        this.LJ.LIZIZ(request);
        boolean z = false;
        if (TTHttpCallPriorityControl.LIZLLL(request.getPath(), this.LJFF)) {
            this.LJIIJ.set(System.currentTimeMillis());
            ((CopyOnWriteArraySet) this.LJIIJJI).add(request);
            return false;
        }
        if (System.currentTimeMillis() - this.LJIIJ.get() <= this.LJIIIIZZ && !((CopyOnWriteArraySet) this.LJIIJJI).isEmpty()) {
            if (!((CopyOnWriteArraySet) this.LJI).isEmpty()) {
                return TTHttpCallPriorityControl.LIZLLL(request.getPath(), this.LJI);
            }
            z = true;
            if (!((CopyOnWriteArraySet) this.LJII).isEmpty()) {
                return !TTHttpCallPriorityControl.LIZLLL(request.getPath(), this.LJII);
            }
        }
        return z;
    }

    @Override // X.C1A54
    public final boolean LIZ(JSONObject jSONObject) {
        super.LIZ(jSONObject);
        this.LJ.LIZ(jSONObject);
        this.LIZ.LIZIZ(this.LIZIZ, jSONObject);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("p0");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    ((CopyOnWriteArraySet) this.LJFF).add(strOptString);
                }
            }
        }
        if (((CopyOnWriteArraySet) this.LJ.LIZ).size() <= 0 && ((CopyOnWriteArraySet) this.LJFF).isEmpty()) {
            return false;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("bl_for_runtime");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                if (!TextUtils.isEmpty(strOptString2)) {
                    ((CopyOnWriteArraySet) this.LJI).add(strOptString2);
                }
            }
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("wl_for_runtime");
        if (jSONArrayOptJSONArray3 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                String strOptString3 = jSONArrayOptJSONArray3.optString(i3);
                if (!TextUtils.isEmpty(strOptString3)) {
                    ((CopyOnWriteArraySet) this.LJII).add(strOptString3);
                }
            }
        }
        this.LJIIIIZZ = jSONObject.optInt("p0_check_max_ms", 5000);
        this.LJIIIZ = jSONObject.optInt("p1_wait_max_ms", 5000);
        return true;
    }

    @Override // com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl
    public final boolean maybeDropRequestOrAsyncDelay(Request request, Executor executor, Runnable runnable) {
        if (LJ(request)) {
            return this.LIZ.LIZLLL(request, false, this.LJIIIZ, runnable, executor);
        }
        return false;
    }
}
