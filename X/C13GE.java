package X;

import com.bytedance.dolphin_core.rerank.RankScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13GE, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13GE {
    public static final /* synthetic */ int LIZ = 0;

    public static C13GA LIZIZ(RankScene scene) {
        List listLIZIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C13GK<ORIGIN_MODEL> c13gk = scene.LIZJ.LIZLLL;
        if (c13gk != 0 && (listLIZIZ = c13gk.LIZIZ()) != null && !listLIZIZ.isEmpty()) {
            return LIZ(scene, listLIZIZ);
        }
        return LIZ(scene, (List) scene.LIZ.getValue());
    }

    public static C13GA LIZ(RankScene rankScene, List handlerList) {
        C20022813Fv<ORIGIN_MODEL> c20022813Fv = rankScene.LIZJ;
        C13GB c13gb = new C13GB(new C13G5(c20022813Fv.LJIIIZ, c20022813Fv));
        Intrinsics.checkNotNullParameter(handlerList, "handlerList");
        ((ArrayList) c13gb.LIZ).addAll(handlerList);
        c13gb.LIZIZ = rankScene.LJ;
        String sceneName = rankScene.LIZIZ;
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        c13gb.LIZJ = sceneName;
        return c13gb.LIZ();
    }
}
