package X;

import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oKq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473370oKq {
    public static final C1470080oFX LIZIZ(PerformanceScene scene) {
        Intrinsics.checkNotNullParameter(C1473400oKt.LIZ, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        String scene2 = scene.getValue();
        synchronized (C1473400oKt.class) {
            Intrinsics.checkNotNullParameter(scene2, "scene");
            HashMap<String, C1470080oFX> map = C1473400oKt.LIZIZ;
            C1470080oFX c1470080oFX = map.get(scene2);
            if (c1470080oFX != null) {
                return c1470080oFX;
            }
            InterfaceC1473460oKz interfaceC1473460oKz = C1473400oKt.LIZJ.get(scene2);
            if (interfaceC1473460oKz == null) {
                interfaceC1473460oKz = new InterfaceC1473460oKz() { // from class: X.0oKw
                    @Override // X.InterfaceC1473460oKz
                    public final C1470080oFX LIZ(String scene3) {
                        Intrinsics.checkNotNullParameter(scene3, "scene");
                        return new C1470080oFX(scene3);
                    }
                };
            }
            C1470080oFX c1470080oFXLIZ = interfaceC1473460oKz.LIZ(scene2);
            map.put(scene2, c1470080oFXLIZ);
            Intrinsics.checkNotNull(c1470080oFXLIZ, "null cannot be cast to non-null type T of com.bytedance.android.live.openplatform.impl.base.perf.TimelineManager.of");
            return c1470080oFXLIZ;
        }
    }

    public static final void LIZ(C1470080oFX c1470080oFX, String source) {
        Intrinsics.checkNotNullParameter(c1470080oFX, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        synchronized (c1470080oFX) {
            c1470080oFX.LIZJ.putString("click_source", source);
        }
    }
}
