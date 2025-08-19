package X;

import android.content.Context;
import com.ss.ugc.effectplatform.cache.KNCKCacheManager;

/* renamed from: X.1Fbk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314371Fbk {
    public static KNCKCacheManager LIZ(Object obj) {
        if (KNCKCacheManager.LIZJ == null && obj != null && (obj instanceof Context)) {
            synchronized (KNCKCacheManager.LIZIZ) {
                if (KNCKCacheManager.LIZJ == null) {
                    KNCKCacheManager.LIZJ = new KNCKCacheManager(obj);
                }
            }
        }
        return KNCKCacheManager.LIZJ;
    }
}
