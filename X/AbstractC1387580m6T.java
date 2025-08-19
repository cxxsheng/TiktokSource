package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m6T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1387580m6T implements InterfaceC1387610m6W {
    public final InterfaceC1387610m6W LIZ;

    public abstract String LIZIZ();

    public abstract int LIZJ(int i);

    @Override // X.InterfaceC1387610m6W
    public final int LIZ() {
        int iLIZ = this.LIZ.LIZ();
        int iLIZJ = LIZJ(iLIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("explainer:");
        sb.append(LIZIZ());
        sb.append(" preResult:");
        sb.append(iLIZ);
        sb.append(" newResult:");
        sb.append(iLIZJ);
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        return iLIZJ;
    }

    public AbstractC1387580m6T(InterfaceC1387610m6W dependencyExplainer) {
        Intrinsics.checkNotNullParameter(dependencyExplainer, "dependencyExplainer");
        this.LIZ = dependencyExplainer;
    }
}
