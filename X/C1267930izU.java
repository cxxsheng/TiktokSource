package X;

import com.bytedance.scalpel.scenemanager.core.SceneInterface;

/* renamed from: X.0izU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267930izU {
    public static String LIZ(Object obj) {
        if (obj instanceof SceneInterface) {
            String sceneFullName = ((SceneInterface) obj).getSceneFullName();
            if (sceneFullName != null) {
                return sceneFullName.replace("/", ".");
            }
            return sceneFullName;
        }
        return obj.getClass().getName();
    }

    public static String LIZIZ(Object obj) {
        if (obj instanceof SceneInterface) {
            String sceneSimpleName = ((SceneInterface) obj).getSceneSimpleName();
            if (sceneSimpleName != null) {
                return sceneSimpleName.replace("/", ".");
            }
            return sceneSimpleName;
        }
        return obj.getClass().getSimpleName();
    }
}
