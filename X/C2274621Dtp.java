package X;

import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.scene.logger.LoggerManager;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.scene.utlity.SceneInternalException;
import java.util.List;

/* renamed from: X.1Dtp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2274621Dtp {
    public static int LIZ(NavigationScene navigationScene, C2274671Dtu c2274671Dtu, Scene scene) {
        if (!c2274671Dtu.LJFF) {
            LoggerManager.getInstance().LIZ("NavigationSceneViewUtility#targetViewIndexOfScene", "onlyRestoreVisibleScene false, targetViewIndex: -1");
            return -1;
        }
        if (navigationScene.LLJZIJLIL() == scene) {
            LoggerManager.getInstance().LIZ("NavigationSceneViewUtility#targetViewIndexOfScene", "this scene is top scene, targetViewIndex: -1");
            return -1;
        }
        List<Scene> sceneList = navigationScene.getSceneList();
        int iIndexOf = sceneList.indexOf(scene);
        if (iIndexOf != -1) {
            if (iIndexOf != sceneList.size() - 1) {
                FrameLayout frameLayout = navigationScene.e;
                if (frameLayout != null) {
                    View view = sceneList.get(iIndexOf + 1).getView();
                    if (view != null) {
                        if (view.getParent() == frameLayout) {
                            int iIndexOfChild = frameLayout.indexOfChild(view);
                            LoggerManager loggerManager = LoggerManager.getInstance();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("find above scene, targetViewIndex: ");
                            sb.append(iIndexOfChild);
                            loggerManager.LIZ("NavigationSceneViewUtility#targetViewIndexOfScene", StringBuilderCache.release(sb));
                            return iIndexOfChild;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Above Scene ");
                        sb2.append(scene.toString());
                        sb2.append(" is not in parent scene container, impossible!");
                        throw new SceneInternalException(StringBuilderCache.release(sb2));
                    }
                    if (iIndexOf == 0) {
                        LoggerManager.getInstance().LIZ("NavigationSceneViewUtility#targetViewIndexOfScene", "above scene is not created, targetViewIndex: -1");
                        return -1;
                    }
                    View view2 = sceneList.get(iIndexOf - 1).getView();
                    if (view2 != null) {
                        if (view2.getParent() == frameLayout) {
                            int iIndexOfChild2 = frameLayout.indexOfChild(view2) + 1;
                            LoggerManager loggerManager2 = LoggerManager.getInstance();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("find below scene, targetViewIndex: ");
                            sb3.append(iIndexOfChild2);
                            loggerManager2.LIZ("NavigationSceneViewUtility#targetViewIndexOfScene", StringBuilderCache.release(sb3));
                            return iIndexOfChild2;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Below Scene ");
                        sb4.append(scene.toString());
                        sb4.append(" is not in parent scene container, impossible!");
                        throw new SceneInternalException(StringBuilderCache.release(sb4));
                    }
                    LoggerManager.getInstance().LIZ("NavigationSceneViewUtility#targetViewIndexOfScene", "above scene and below scene all not created, targetViewIndex: -1");
                    return -1;
                }
                throw new SceneInternalException("Why NavigationScene SceneContainer not found, impossible!");
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Target Scene ");
            sb5.append(scene.toString());
            sb5.append(" is the top Scene, impossible!");
            throw new SceneInternalException(StringBuilderCache.release(sb5));
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("Can't find target Scene ");
        sb6.append(scene.toString());
        throw new SceneInternalException(StringBuilderCache.release(sb6));
    }
}
