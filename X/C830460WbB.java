package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WbB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830460WbB {
    public final Keva LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final void LIZ() {
        this.LIZ.storeLong(this.LIZIZ, this.LIZ.getLong(this.LIZIZ, 0L) + 1);
    }

    public final boolean LIZIZ() {
        if (this.LIZ.getLong(this.LIZIZ, 0L) >= this.LIZJ) {
            return true;
        }
        return false;
    }

    public C830460WbB(long j, Keva keva, String key) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = keva;
        this.LIZIZ = key;
        this.LIZJ = j;
    }
}
