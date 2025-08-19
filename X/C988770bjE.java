package X;

import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0bjE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988770bjE {
    public static final LruCache<String, C989620bkb> LIZ = new LruCache<>(5);
    public static final LruCache<String, C989620bkb> LIZIZ = new LruCache<>(5);

    static {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "DiamondSyncDataCacheManager_<clinit>_handler");
    }

    public static boolean LIZ(String str) {
        if (str != null && str.length() != 0 && LIZIZ.get(str) != null) {
            return true;
        }
        return false;
    }

    public static C989620bkb LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            LruCache<String, C989620bkb> lruCache = LIZ;
            C989620bkb c989620bkb = lruCache.get(str);
            if (c989620bkb != null) {
                lruCache.remove(str);
                LIZIZ.put(str, c989620bkb);
            }
            return c989620bkb;
        }
        return null;
    }
}
