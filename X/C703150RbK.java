package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RbK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703150RbK {
    public static final Activity LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return C421590GYg.LIZ(context);
    }

    public static final boolean LIZ(NavigationScene navigationScene, Scene scene) {
        Intrinsics.checkNotNullParameter(navigationScene, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        List<Scene> sceneList = navigationScene.getSceneList();
        Intrinsics.checkNotNullExpressionValue(sceneList, "getSceneList(...)");
        for (Object obj : sceneList) {
            if (Intrinsics.areEqual(obj, scene)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public static final boolean LIZIZ(NavigationScene navigationScene, Class<? extends Scene> clazz) {
        Intrinsics.checkNotNullParameter(navigationScene, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        List<Scene> sceneList = navigationScene.getSceneList();
        Intrinsics.checkNotNullExpressionValue(sceneList, "getSceneList(...)");
        Iterator<T> it = sceneList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getClass(), clazz)) {
                return true;
            }
        }
        return false;
    }
}
