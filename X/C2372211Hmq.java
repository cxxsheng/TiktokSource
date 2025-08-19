package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimerTask;

/* renamed from: X.1Hmq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372211Hmq {
    public InterfaceC20052713Ri LJ;
    public PthreadTimer LJFF;
    public C2372231Hms LJI;
    public List<Integer> LIZ = Collections.emptyList();
    public List<Integer> LIZIZ = Collections.emptyList();
    public List<String> LIZJ = Collections.emptyList();
    public Map<Long, Float> LIZLLL = Collections.emptyMap();
    public volatile int LJII = 100;
    public volatile int LJIIIIZZ = 0;
    public volatile int LJIIIZ = 120000;

    public final synchronized void LIZJ() {
        if (this.LJIIIIZZ <= 0) {
            TTVideoEngineLog.e("NetworkPortraitData", "invalid parameter");
            return;
        }
        List<Integer> list = this.LIZ;
        List<Integer> list2 = Collections.EMPTY_LIST;
        if (list == list2) {
            this.LIZ = new ArrayList();
        }
        if (this.LIZIZ == list2) {
            this.LIZIZ = new ArrayList();
        }
        if (this.LIZJ == list2) {
            this.LIZJ = new ArrayList();
        }
        if (this.LIZLLL == Collections.EMPTY_MAP) {
            this.LIZLLL = new LinkedHashMap();
        }
        C2372231Hms c2372231Hms = this.LJI;
        if (c2372231Hms != null) {
            c2372231Hms.cancel();
        }
        if (this.LJFF == null) {
            this.LJFF = new PthreadTimer("net-portrait-data");
        }
        C2372231Hms c2372231Hms2 = new C2372231Hms(this);
        this.LJI = c2372231Hms2;
        this.LJFF.schedule(c2372231Hms2, 500L, this.LJIIIIZZ);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("network timer task scheduled, interval ");
            sb.append(this.LJIIIIZZ);
            TTVideoEngineLog.d("NetworkPortraitData", StringBuilderCache.release(sb));
        }
    }

    public final List LIZ(List list) {
        if (this.LJIIIIZZ == 0) {
            return new ArrayList();
        }
        int i = this.LJIIIZ / this.LJIIIIZZ;
        if (i <= 0) {
            return new ArrayList();
        }
        if (i > list.size()) {
            return new ArrayList(list);
        }
        return list.subList(list.size() - i, list.size());
    }

    public final synchronized void LIZIZ(TimerTask timerTask, int i) {
        if (this.LJFF == null) {
            this.LJFF = new PthreadTimer("net-portrait-data");
        }
        PthreadTimer pthreadTimer = this.LJFF;
        if (i <= 0) {
            i = this.LJIIIIZZ;
        }
        pthreadTimer.schedule(timerTask, 1000L, i);
        if (this.LJI == null) {
            C2372231Hms c2372231Hms = new C2372231Hms(this);
            this.LJI = c2372231Hms;
            this.LJFF.schedule(c2372231Hms, 1000L, this.LJIIIIZZ);
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("network timer task scheduled, interval ");
            sb.append(this.LJIIIIZZ);
            TTVideoEngineLog.d("NetworkPortraitData", StringBuilderCache.release(sb));
        }
    }
}
