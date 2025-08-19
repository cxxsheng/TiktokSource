package X;

import com.bytedance.android.livesdk.gift.platform.core.utils.recorder.ErrorNo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sgF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640400sgF {
    public final ErrorNo LIZ;
    public final String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.LIZ);
        sb.append("]:");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C1640400sgF(ErrorNo errCode, String errTitle) {
        Intrinsics.checkNotNullParameter(errCode, "errCode");
        Intrinsics.checkNotNullParameter(errTitle, "errTitle");
        this.LIZ = errCode;
        this.LIZIZ = errTitle;
    }
}
