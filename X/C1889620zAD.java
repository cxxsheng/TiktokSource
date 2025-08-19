package X;

import android.app.ActivityManager;
import com.facebook.common.internal.Supplier;
import com.facebook.imagepipeline.cache.MemoryCacheParams;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.0zAD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1889620zAD implements Supplier<MemoryCacheParams> {
    public final ActivityManager LIZ;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.facebook.common.internal.Supplier
    public MemoryCacheParams get() {
        int i;
        int iMin = Math.min(this.LIZ.getMemoryClass() * 1048576, UserPublishActiveness.INVALID_VALUE);
        if (iMin < 33554432) {
            i = 4194304;
        } else if (iMin < 67108864) {
            i = 6291456;
        } else {
            i = iMin / 4;
        }
        return new MemoryCacheParams(i, 256, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE);
    }

    public C1889620zAD(ActivityManager activityManager) {
        this.LIZ = activityManager;
    }
}
