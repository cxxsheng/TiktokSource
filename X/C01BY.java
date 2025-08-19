package X;

import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.IFileCacheManagerService;

@ABKey("default_max_disk_cache_size")
/* renamed from: X.01BY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01BY {
    public static final int LIZ;

    static {
        boolean z;
        IFileCacheManagerService iFileCacheManagerServiceLJIIJ = FileCacheManagerServiceImpl.LJIIJ();
        if (iFileCacheManagerServiceLJIIJ != null && iFileCacheManagerServiceLJIIJ.ultraLowAvailStorage()) {
            z = true;
        } else {
            z = false;
        }
        int intValue = 40;
        if (!z) {
            intValue = ABManager.getInstance().getIntValue(true, "default_max_disk_cache_size", 31744, 40);
        }
        LIZ = intValue;
    }
}
