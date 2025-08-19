package X;

import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AWW, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AWW {
    public static final LruCache<String, C1AWX> LIZ = new LruCache<>(50);

    static {
        new LruCache(10);
    }

    public static void LIZ() {
        ALog.i("GoldInteractionCache", "clearAllCanSendGold");
        LruCache<String, C1AWX> lruCache = LIZ;
        if (lruCache.size() > 0) {
            for (String str : lruCache.snapshot().keySet()) {
                Intrinsics.checkNotNull(str);
                LIZJ(str);
            }
        }
    }

    public static void LIZJ(String aid) {
        AwemeLiteStruct liteInfoV2;
        Intrinsics.checkNotNullParameter(aid, "aid");
        LruCache<String, C1AWX> lruCache = LIZ;
        C1AWX c1awx = lruCache.get(aid);
        if (c1awx != null) {
            lruCache.put(aid, new C1AWX(c1awx.LIZ, false));
        }
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(aid);
        if (awemeById != null && (liteInfoV2 = awemeById.getLiteInfoV2()) != null) {
            liteInfoV2.canDoneLiteVideoInteraction = false;
        }
    }

    public static void LIZIZ(String aid) {
        String str;
        Intrinsics.checkNotNullParameter(aid, "aid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearCanSendGoldByAuthor, authorId = ");
        sb.append(aid);
        ALog.i("GoldInteractionCache", StringBuilderCache.release(sb));
        LruCache<String, C1AWX> lruCache = LIZ;
        if (lruCache.size() > 0) {
            for (String str2 : lruCache.snapshot().keySet()) {
                C1AWX c1awx = LIZ.get(str2);
                if (c1awx != null) {
                    str = c1awx.LIZ;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(aid, str)) {
                    Intrinsics.checkNotNull(str2);
                    LIZJ(str2);
                }
            }
        }
    }
}
