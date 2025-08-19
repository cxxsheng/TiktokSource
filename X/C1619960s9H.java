package X;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s9H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619960s9H {
    public static final Map<String, C1620000s9L> LIZ = new LinkedHashMap();
    public static final List<InterfaceC1619950s9G> LIZIZ = new ArrayList();
    public static final List<InterfaceC1619980s9J> LIZJ;

    static {
        ArrayList arrayList = new ArrayList();
        LIZJ = arrayList;
        arrayList.add(new InterfaceC1619980s9J() { // from class: X.0s9I
            public final InterfaceC498100JYn LIZ;

            {
                C1619900s9B expressionExecutor = C1619900s9B.LIZ;
                Intrinsics.checkNotNullParameter(expressionExecutor, "expressionExecutor");
                this.LIZ = expressionExecutor;
            }

            @Override // X.InterfaceC1619980s9J
            public final boolean LIZ(C1620000s9L scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                return scene instanceof C1619990s9K;
            }

            @Override // X.InterfaceC1619980s9J
            public final boolean LIZIZ(C1620000s9L scene, Map<String, ? extends Object> stateMap) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(stateMap, "stateMap");
                if (!(scene instanceof C1619990s9K)) {
                    return scene.LIZ();
                }
                return Intrinsics.areEqual(this.LIZ.LIZ(((C1619990s9K) scene).LIZLLL(), stateMap), Boolean.TRUE);
            }
        });
    }

    @JvmStatic
    public static final boolean LIZ(C1620000s9L scene, Map<String, ? extends Object> stateMap) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(stateMap, "stateMap");
        for (InterfaceC1619980s9J interfaceC1619980s9J : LIZJ) {
            if (interfaceC1619980s9J.LIZ(scene)) {
                return interfaceC1619980s9J.LIZIZ(scene, stateMap);
            }
        }
        return scene.LIZ();
    }
}
