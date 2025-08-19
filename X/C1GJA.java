package X;

import android.util.LruCache;

/* renamed from: X.1GJA, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GJA {
    public final C1GJ9 LIZ = new LruCache<String, C2334231GIo>() { // from class: X.1GJ9
        @Override // android.util.LruCache
        public final void entryRemoved(boolean z, String str, C2334231GIo c2334231GIo, C2334231GIo c2334231GIo2) {
            c2334231GIo.LIZIZ.release();
        }
    };
    public String LIZIZ;
    public int LIZJ;
}
