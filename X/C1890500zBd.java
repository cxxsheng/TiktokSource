package X;

import android.app.ActivityManager;
import com.facebook.common.internal.Supplier;
import com.facebook.imagepipeline.cache.MemoryCacheParams;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.0zBd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890500zBd implements Supplier<MemoryCacheParams> {
    public final ActivityManager LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    @Override // com.facebook.common.internal.Supplier
    public final MemoryCacheParams get() {
        int i = this.LIZIZ;
        if (i <= 0) {
            int iMin = Math.min(this.LIZ.getMemoryClass() * 1048576, UserPublishActiveness.INVALID_VALUE);
            if (iMin < 33554432) {
                i = 4194304;
            } else if (iMin < 67108864) {
                i = 6291456;
            } else {
                i = iMin / 4;
            }
        }
        int i2 = this.LIZJ;
        if (i2 <= 0) {
            i2 = 256;
        }
        int i3 = this.LIZLLL;
        if (i3 <= 0) {
            i3 = UserPublishActiveness.INVALID_VALUE;
        }
        MemoryCacheParams memoryCacheParams = new MemoryCacheParams(i, i2, i3, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE);
        memoryCacheParams.mCacheType = 5;
        return memoryCacheParams;
    }

    public C1890500zBd(ActivityManager activityManager, int i, int i2, int i3) {
        this.LIZ = activityManager;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
