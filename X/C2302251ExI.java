package X;

import android.util.LruCache;
import java.util.List;

/* renamed from: X.1ExI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302251ExI {
    public final LruCache<String, List<InterfaceC2302191ExC>> LIZ;

    public C2302251ExI(int i) {
        if (i > 0) {
            this.LIZ = new LruCache<>(i);
        }
    }
}
