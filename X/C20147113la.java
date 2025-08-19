package X;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.13la, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20147113la {
    public final ConcurrentLinkedQueue<String> LIZ = new ConcurrentLinkedQueue<>();
    public final ConcurrentHashMap<String, C20118113gu> LIZIZ = new ConcurrentHashMap<>();

    public final void LIZ(String str, C20118113gu c20118113gu) {
        if (str != null && !this.LIZIZ.containsKey(str)) {
            this.LIZIZ.put(str, c20118113gu);
            this.LIZ.offer(str);
            int i = 0;
            while (this.LIZ.size() > 30) {
                String strPoll = this.LIZ.poll();
                if (strPoll != null) {
                    this.LIZIZ.remove(strPoll);
                }
                i++;
                if (i > 30 || strPoll == null) {
                    return;
                }
            }
        }
    }
}
