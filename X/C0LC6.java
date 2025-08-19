package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LC6, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LC6 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Throwable LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorCode:");
        sb.append(this.LIZ);
        sb.append(" stage:");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C0LC6(String errorCode, String scene, String stage, Throwable th, boolean z) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.LIZ = errorCode;
        this.LIZIZ = scene;
        this.LIZJ = stage;
        this.LIZLLL = th;
    }
}
