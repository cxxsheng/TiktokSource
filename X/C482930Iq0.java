package X;

import android.util.LruCache;

/* renamed from: X.0Iq0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C482930Iq0 {
    public static final C482920Ipz LIZ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Ipz] */
    static {
        if (LIZ == null) {
            LIZ = new LruCache<String, C482910Ipy>() { // from class: X.0Ipz
                @Override // android.util.LruCache
                public final /* bridge */ /* synthetic */ int sizeOf(String str, C482910Ipy c482910Ipy) {
                    return 1;
                }
            };
        }
    }
}
