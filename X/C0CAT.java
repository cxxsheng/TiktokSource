package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CAT, reason: invalid class name */
/* loaded from: classes52.dex */
public class C0CAT {
    public final String LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Action{mName='");
        sb.append(this.LIZ);
        sb.append("'}");
        return StringBuilderCache.release(sb);
    }

    public C0CAT(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
    }

    public C0CAT(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
    }
}
