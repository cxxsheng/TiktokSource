package X;

import com.ss.android.ugc.aweme.rank.impl.common.PitayaTaskDepend;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13FH, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13FH {
    public static final Set<String> LIZ = new LinkedHashSet();

    public static void LIZ(C13FG scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Set<String> set = LIZ;
        scene.LIZJ();
        if (set.contains("feed")) {
            return;
        }
        C20022813Fv c20022813FvLIZIZ = scene.LIZIZ();
        c20022813FvLIZIZ.LJ = PitayaTaskDepend.LIZ;
        scene.LIZJ();
        set.add("feed");
        C13G9 c13g9 = C13G9.LIZIZ;
        scene.LIZJ();
        c13g9.registerScene("feed", c20022813FvLIZIZ);
    }
}
