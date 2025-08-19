package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oP6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1476010oP6 {
    public static final /* synthetic */ int LIZLLL = 0;
    public final int LIZ;
    public final C1476030oP8 LIZIZ;
    public String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errNo: ");
        sb.append(this.LIZ);
        sb.append(", errMsg: ");
        sb.append(this.LIZJ);
        sb.append(", \ndata: {");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1476010oP6(int i, C1476030oP8 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = i;
        this.LIZIZ = data;
    }
}
