package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ejf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377080Ejf {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(scene:");
        sb.append(this.LIZ);
        sb.append(", method: ");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C377080Ejf(String scene, String localUid) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(localUid, "localUid");
        this.LIZ = scene;
        this.LIZIZ = localUid;
        this.LIZJ = "fetch";
    }
}
