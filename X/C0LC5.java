package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LC5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LC5 {
    public final String LIZ;
    public final String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorCode:");
        sb.append(this.LIZ);
        sb.append(" stage:");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C0LC5(String errorCode, String scene, String stage) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.LIZ = errorCode;
        this.LIZIZ = stage;
    }
}
