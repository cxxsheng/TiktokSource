package X;

import android.app.Application;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0So3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736520So3 {
    public static C736530So4 LIZ(String from, Application app2, InterfaceC736660SoH strategy) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        C736460Snx c736460Snx = C736460Snx.LJIIIIZZ;
        C736530So4 c736530So4 = new C736530So4(app2, from, c736460Snx, c736460Snx);
        C736530So4 c736530So4LIZ = C736530So4.LIZ(c736530So4, strategy.LIZ(c736530So4), null, 11);
        C736530So4 c736530So4LIZ2 = C736530So4.LIZ(c736530So4LIZ, null, strategy.LIZIZ(c736530So4LIZ), 7);
        C732700Sht tag = C732700Sht.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calculatePreviewWindowViewSize | from=");
        sb.append(from);
        sb.append(" | strategy=");
        sb.append(strategy.getClass().getSimpleName());
        sb.append("\n                surfaceViewSize=");
        sb.append(c736530So4LIZ2.LIZLLL);
        sb.append("\n                dealerViewSize=");
        sb.append(c736530So4LIZ2.LIZJ);
        sb.append("\n            ");
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        return c736530So4LIZ2;
    }
}
