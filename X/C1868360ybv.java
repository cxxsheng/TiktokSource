package X;

import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.cache.CacheController;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;

/* renamed from: X.0ybv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868360ybv {
    public static final void LIZ(Card card) {
        if (card != null) {
            C1868540ycD c1868540ycD = card.LJIIJ;
            if (c1868540ycD.LJI != null) {
                EvilEngine evilEngine = c1868540ycD.LJFF;
                evilEngine.getClass();
                CacheController cacheController = evilEngine.LIZ;
                cacheController.getClass();
                String str = card.LJIIIZ;
                if (cacheController.LIZ.get(str) == null) {
                    cacheController.LIZ.put(str, card);
                }
            }
        }
    }
}
