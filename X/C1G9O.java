package X;

import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import java.util.List;

/* renamed from: X.1G9O, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G9O {
    public final List<SharePrefCacheItem> LIZ;
    public SharePrefCacheItem<String> LIZIZ;

    public static C1G9O LIZ() {
        return SharePrefCache.inst().helper;
    }

    public C1G9O(List<SharePrefCacheItem> list) {
        this.LIZ = list;
    }
}
