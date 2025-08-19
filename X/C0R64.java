package X;

import android.app.Activity;
import android.app.Application;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;

/* renamed from: X.0R64, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R64 {
    public static ViewModelProvider LIZ(Scene scene) {
        Activity activity = scene.getActivity();
        if (activity == null) {
            Scene parentScene = scene.getParentScene();
            if (parentScene != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can't create ViewModelProvider for scene, current scene state: ");
                sb.append(scene.getLifecycle().getCurrentState());
                sb.append(" parent scene state: ");
                sb.append(parentScene.getLifecycle().getCurrentState());
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Can't create ViewModelProvider for scene, current scene state: ");
            sb2.append(scene.getLifecycle().getCurrentState());
            sb2.append(" don't have parent scene");
            throw new IllegalStateException(StringBuilderCache.release(sb2));
        }
        Application application = activity.getApplication();
        if (application != null) {
            return new ViewModelProvider(scene.getViewModelStore(), ViewModelProvider.AndroidViewModelFactory.getInstance(application));
        }
        throw new IllegalStateException("Your activity is not yet attached to Application. You can't request ViewModel before onCreate call.");
    }
}
