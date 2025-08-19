package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vZ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1751270vZ4 {
    public final String LIZ;
    public final C1751290vZ6 LIZIZ;

    public final C1751290vZ6 LIZ() {
        C1751290vZ6 c1751290vZ6 = this.LIZIZ;
        c1751290vZ6.LIZIZ = this.LIZ;
        return c1751290vZ6;
    }

    public final C1751420vZJ LIZJ() {
        C1751290vZ6 c1751290vZ6 = this.LIZIZ;
        if (c1751290vZ6.LJ == null) {
            c1751290vZ6.LJ = new C1751420vZJ();
        }
        C1751420vZJ c1751420vZJ = c1751290vZ6.LJ;
        Intrinsics.checkNotNull(c1751420vZJ);
        return c1751420vZJ;
    }

    public final void LIZIZ(String str) {
        C1751290vZ6 c1751290vZ6 = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ.LIZLLL);
        sb.append('_');
        sb.append(str);
        c1751290vZ6.LIZLLL = StringBuilderCache.release(sb);
    }

    public C1751270vZ4(AbstractC1751480vZP playType, String str) {
        Intrinsics.checkNotNullParameter(playType, "playType");
        this.LIZ = str;
        this.LIZIZ = new C1751290vZ6(playType);
    }
}
