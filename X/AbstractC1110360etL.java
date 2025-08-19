package X;

import X.C1110520etb;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0etL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1110360etL<T extends C1110520etb> {
    public final String LIZ;
    public final String LIZIZ;

    public abstract T LIZ(C1110350etK c1110350etK, C1110520etb c1110520etb);

    public void LIZIZ(SceneStrategyData sceneStrategyData) {
        Intrinsics.checkNotNullParameter(sceneStrategyData, "sceneStrategyData");
    }

    public abstract void LIZJ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110280etD c1110280etD);

    public AbstractC1110360etL(String guideStyleType) {
        Intrinsics.checkNotNullParameter(guideStyleType, "guideStyleType");
        this.LIZ = guideStyleType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DesktopGuide_");
        sb.append(getClass().getSimpleName());
        this.LIZIZ = StringBuilderCache.release(sb);
    }
}
