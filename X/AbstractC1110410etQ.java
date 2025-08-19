package X;

import X.C1110340etJ;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0etQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1110410etQ<T extends C1110340etJ> {
    public final String LIZ;
    public final String LIZIZ;

    public abstract T LIZ(C1110350etK c1110350etK, C1110340etJ c1110340etJ);

    public abstract void LIZIZ(C1110350etK c1110350etK, C1110340etJ c1110340etJ, C1110290etE c1110290etE);

    public AbstractC1110410etQ(String installType, String installStyleType) {
        Intrinsics.checkNotNullParameter(installType, "installType");
        Intrinsics.checkNotNullParameter(installStyleType, "installStyleType");
        this.LIZ = installStyleType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DesktopInstall_");
        sb.append(getClass().getSimpleName());
        this.LIZIZ = StringBuilderCache.release(sb);
    }
}
