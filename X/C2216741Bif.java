package X;

import java.util.Collection;

/* renamed from: X.1Bif, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216741Bif {
    public static final Collection LIZ(C2216731Bie c2216731Bie) {
        Collection<C2216661BiX> collectionValues;
        synchronized (c2216731Bie) {
            collectionValues = c2216731Bie.snapshot().values();
            c2216731Bie.evictAll();
        }
        return collectionValues;
    }
}
