package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZTD, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZTD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailLivePreviewContainer");
        sb.append('_');
        sb.append(msg);
        C1EWD.LIZJ(3, "DetailLiveALogger", StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append('_');
        sb.append(msg);
        C1EWD.LIZJ(4, "DetailLiveALogger", StringBuilderCache.release(sb));
    }
}
