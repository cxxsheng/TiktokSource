package X;

import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oE9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469220oE9 {
    public static final HashMap<String, C1469210oE8> LIZ = new HashMap<>();

    @JvmStatic
    public static final C1469210oE8 LIZ(PerformanceScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        HashMap<String, C1469210oE8> map = LIZ;
        C1469210oE8 c1469210oE8 = map.get(scene.getValue());
        if (c1469210oE8 != null) {
            return c1469210oE8;
        }
        C1469210oE8 c1469210oE82 = new C1469210oE8(scene);
        map.put(scene.getValue(), c1469210oE82);
        return c1469210oE82;
    }
}
