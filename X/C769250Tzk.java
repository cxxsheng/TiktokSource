package X;

import android.graphics.Path;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tzk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769250Tzk {
    public final Path LIZ;
    public final Path LIZIZ;
    public final Path LIZJ;
    public final Path LIZLLL;

    public C769250Tzk(Path leftTop, Path rightTop, Path rightBottom, Path leftBottom) {
        Intrinsics.checkNotNullParameter(leftTop, "leftTop");
        Intrinsics.checkNotNullParameter(rightTop, "rightTop");
        Intrinsics.checkNotNullParameter(rightBottom, "rightBottom");
        Intrinsics.checkNotNullParameter(leftBottom, "leftBottom");
        this.LIZ = leftTop;
        this.LIZIZ = rightTop;
        this.LIZJ = rightBottom;
        this.LIZLLL = leftBottom;
    }
}
