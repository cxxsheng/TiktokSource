package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666790Pys {
    public final String LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLinkRegion(uid='");
        sb.append(this.LIZ);
        sb.append("', x=");
        sb.append(this.LIZIZ);
        sb.append(", y=");
        sb.append(this.LIZJ);
        sb.append(", width=");
        sb.append(this.LIZLLL);
        sb.append(", height=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C666790Pys(String uid, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = uid;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
    }
}
