package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361731HQi {
    public final String LIZ;

    public C2361731HQi(String TAG) {
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        this.LIZ = TAG;
    }

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C2361801HQp c2361801HQp = C2361801HQp.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(' ');
        sb.append(msg);
        String strRelease = StringBuilderCache.release(sb);
        c2361801HQp.getClass();
        C2361801HQp.LIZ(strRelease, 1);
    }

    public final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C2361801HQp c2361801HQp = C2361801HQp.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(' ');
        sb.append(msg);
        String strRelease = StringBuilderCache.release(sb);
        c2361801HQp.getClass();
        C2361801HQp.LIZ(strRelease, 2);
    }
}
