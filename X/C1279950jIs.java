package X;

import java.util.LinkedList;

/* renamed from: X.0jIs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279950jIs {
    public final LinkedList<C1279960jIt> LIZ = new LinkedList<>();
    public volatile boolean LIZIZ = false;

    public final void LIZ(String str, String str2) {
        if (this.LIZIZ) {
            return;
        }
        synchronized (this.LIZ) {
            if (this.LIZ.size() > 40) {
                this.LIZ.poll();
            }
            this.LIZ.add(new C1279960jIt(str, str2));
        }
    }
}
