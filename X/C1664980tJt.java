package X;

import android.util.LruCache;
import com.ss.android.ugc.aweme.horizon.utils.HorizonPhotoUrlSelector;

/* renamed from: X.0tJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664980tJt {
    public static final LruCache<String, String> LIZ;

    static {
        LruCache<String, String> lruCache;
        if (C158700cQ.LIZ) {
            lruCache = HorizonPhotoUrlSelector.LIZ;
        } else {
            lruCache = new LruCache<>(50);
        }
        LIZ = lruCache;
    }
}
