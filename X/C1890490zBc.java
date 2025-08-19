package X;

import com.facebook.common.internal.Supplier;
import com.facebook.imagepipeline.cache.MemoryCacheParams;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.0zBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890490zBc implements Supplier<MemoryCacheParams> {
    public final int LIZ;

    @Override // com.facebook.common.internal.Supplier
    public final MemoryCacheParams get() {
        int i = this.LIZ;
        if (i <= 0) {
            int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
            if (iMin < 16777216) {
                i = 1048576;
            } else if (iMin < 33554432) {
                i = 2097152;
            } else {
                i = 4194304;
            }
        }
        MemoryCacheParams memoryCacheParams = new MemoryCacheParams(i, UserPublishActiveness.INVALID_VALUE, i, UserPublishActiveness.INVALID_VALUE, i / 8);
        memoryCacheParams.mCacheType = 1;
        return memoryCacheParams;
    }

    public C1890490zBc(int i) {
        this.LIZ = i;
    }
}
