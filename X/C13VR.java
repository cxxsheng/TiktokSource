package X;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.13VR, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13VR {
    public final ConcurrentHashMap<String, C13VS> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, String> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, String> LIZJ = new ConcurrentHashMap<>();
    public final ConcurrentLinkedQueue<String> LIZLLL = new ConcurrentLinkedQueue<>();

    public static C13VR LIZIZ() {
        return C13VT.LIZ;
    }

    public final long LIZ(String str) {
        C13VS c13vs;
        if (str != null && this.LIZ.containsKey(str) && (c13vs = this.LIZ.get(str)) != null) {
            return c13vs.LIZ.get();
        }
        return 0L;
    }

    public final void LIZLLL(long j, String str) {
        C13VS c13vs;
        if (str == null) {
            return;
        }
        if (this.LIZ.containsKey(str)) {
            c13vs = this.LIZ.get(str);
            if (c13vs == null) {
                return;
            }
        } else {
            c13vs = new C13VS();
            this.LIZ.put(str, c13vs);
        }
        c13vs.LIZ.set(j);
    }

    public final void LIZJ(String str, String str2) {
        if (!this.LIZIZ.containsKey(str)) {
            this.LIZLLL.offer(str);
        }
        this.LIZIZ.put(str, str2);
        this.LIZJ.put(str2, str);
        int i = 0;
        while (this.LIZLLL.size() > 100) {
            String strPoll = this.LIZLLL.poll();
            if (strPoll != null) {
                String str3 = this.LIZIZ.get(strPoll);
                this.LIZ.remove(strPoll);
                this.LIZIZ.remove(strPoll);
                if (str3 != null) {
                    this.LIZJ.remove(str3);
                }
            }
            i++;
            if (i > 100 || strPoll == null) {
                return;
            }
        }
    }
}
