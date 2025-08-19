package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;

/* renamed from: X.0QiM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682030QiM {
    public static NavigationScene LIZ(Scene scene) {
        C20342614c1.LIZ();
        while (scene != null) {
            scene = scene.getParentScene();
            if (scene instanceof NavigationScene) {
                return (NavigationScene) scene;
            }
        }
        return null;
    }

    public static NavigationScene LIZIZ(Scene scene) {
        C20342614c1.LIZ();
        NavigationScene navigationSceneLIZ = LIZ(scene);
        if (navigationSceneLIZ == null) {
            if (scene.getApplicationContext() != null) {
                if (scene instanceof NavigationScene) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Scene ");
                    sb.append(scene);
                    sb.append(" is root Scene");
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
                throw new IllegalStateException("The root of the Scene hierarchy is not NavigationScene");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Scene ");
            sb2.append(scene);
            sb2.append(" is not attached to any Scene");
            throw new IllegalStateException(StringBuilderCache.release(sb2));
        }
        return navigationSceneLIZ;
    }
}
