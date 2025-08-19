package X;

import android.content.Context;
import com.ss.ugc.android.ckresource.cache.CKCacheManager;

/* renamed from: X.1FbN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314141FbN {
    public final CKCacheManager LIZ(Context context) {
        if (CKCacheManager.LJI == null) {
            synchronized (this) {
                if (CKCacheManager.LJI == null) {
                    CKCacheManager.LJI = new CKCacheManager(context);
                }
            }
        }
        return CKCacheManager.LJI;
    }
}
