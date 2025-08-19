package X;

import android.app.ActivityManager;
import com.facebook.common.internal.Supplier;
import com.facebook.imagepipeline.cache.MemoryCacheParams;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.0zBa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890470zBa implements Supplier<MemoryCacheParams> {
    public final ActivityManager LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final int LJ;

    public final int LIZ() {
        int i = this.LIZIZ;
        if (i > 0) {
            return i;
        }
        int iMin = Math.min(this.LIZ.getMemoryClass() * 1048576, UserPublishActiveness.INVALID_VALUE);
        if (iMin < 33554432) {
            return 4194304;
        }
        if (iMin < 67108864) {
            return 6291456;
        }
        return iMin / 8;
    }

    @Override // com.facebook.common.internal.Supplier
    public final MemoryCacheParams get() {
        C1888470z8M.setOptReuseBitmapCache(this.LIZLLL);
        if (this.LIZJ > 0) {
            return new MemoryCacheParams(this.LJ, LIZ(), 256, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, true, this.LIZJ, this.LIZLLL);
        }
        return new MemoryCacheParams(this.LJ, LIZ(), 256, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, false, 0, this.LIZLLL);
    }

    public C1890470zBa(ActivityManager activityManager, int i, int i2, boolean z, int i3) {
        this.LIZ = activityManager;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = i3;
    }
}
