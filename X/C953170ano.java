package X;

import bytekn.foundation.logger.Log;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ano, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953170ano {
    public final String LIZ = "PausableMobTag";
    public volatile boolean LIZIZ;
    public ConcurrentLinkedQueue<C502790Jgw> LIZJ;
    public ConcurrentLinkedQueue<C502790Jgw> LIZLLL;
    public final ReentrantLock LJ;

    public C953170ano() {
        ConcurrentLinkedQueue<C502790Jgw> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        ConcurrentLinkedQueue<C502790Jgw> concurrentLinkedQueue2 = new ConcurrentLinkedQueue<>();
        this.LIZJ = concurrentLinkedQueue;
        this.LIZLLL = concurrentLinkedQueue2;
        this.LJ = new ReentrantLock();
    }

    public final void LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Log log = Log.INSTANCE;
        log.d(this.LIZ, "resume scene:" + scene + " thread:" + ThreadMethodProxy.currentThread().getName());
        ReentrantLock reentrantLock = this.LJ;
        reentrantLock.lock();
        try {
            if (!this.LIZIZ) {
                return;
            }
            this.LIZIZ = false;
            ConcurrentLinkedQueue<C502790Jgw> concurrentLinkedQueue = this.LIZJ;
            this.LIZJ = this.LIZLLL;
            this.LIZLLL = concurrentLinkedQueue;
            reentrantLock.unlock();
            log.d(this.LIZ, "resume scene:" + scene + " size:" + this.LIZLLL.size());
            while (!this.LIZLLL.isEmpty()) {
                C502790Jgw c502790JgwPoll = this.LIZLLL.poll();
                if (c502790JgwPoll != null) {
                    Map<String, String> map = c502790JgwPoll.LIZIZ;
                    if (map != null) {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(c502790JgwPoll.LIZ, map, "com.ss.android.ugc.aweme.shortvideo.monitor.PausableMob", "com.ss.android.ugc.aweme.shortvideo.monitor.PausableMob", "resume", "(Ljava/lang/String;)V", "0");
                    } else {
                        JSONObject jSONObject = c502790JgwPoll.LIZJ;
                        if (jSONObject != null) {
                            TrackerAttributionWrapper.mobClickHelperOnEventV3(c502790JgwPoll.LIZ, jSONObject, "com.ss.android.ugc.aweme.shortvideo.monitor.PausableMob", "com.ss.android.ugc.aweme.shortvideo.monitor.PausableMob", "resume", "(Ljava/lang/String;)V", "0");
                        }
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void LIZ(String name, Map<String, String> map, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.LIZIZ) {
            ReentrantLock reentrantLock = this.LJ;
            reentrantLock.lock();
            try {
                this.LIZJ.add(new C502790Jgw(name, map, jSONObject));
                return;
            } finally {
                reentrantLock.unlock();
            }
        }
        if (map != null) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3(name, map, "com.ss.android.ugc.aweme.shortvideo.monitor.PausableMob", "com.ss.android.ugc.aweme.shortvideo.monitor.PausableMob", "mob", "(Ljava/lang/String;Ljava/util/Map;Lorg/json/JSONObject;)V", "0");
        } else {
            if (jSONObject == null) {
                return;
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(name, jSONObject, "com.ss.android.ugc.aweme.shortvideo.monitor.PausableMob", "com.ss.android.ugc.aweme.shortvideo.monitor.PausableMob", "mob", "(Ljava/lang/String;Ljava/util/Map;Lorg/json/JSONObject;)V", "0");
        }
    }
}
