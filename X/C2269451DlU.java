package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.als.ThreadUtility;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DlU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269451DlU {
    public static final C2269451DlU LIZ = new C2269451DlU();

    public final synchronized <T extends ViewModel> T LIZ(Scene scene, Class<T> modelClass) {
        T t2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene);
        sb.append(" ALSSceneViewModelProviders get ");
        sb.append(modelClass);
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(scene);
        sb2.append(" validateSceneViewModelProvidersMainThreadStrategy: ");
        sb2.append(false);
        C2269431DlS.LIZ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(scene);
        sb3.append(" isMainThread: ");
        sb3.append(ThreadUtility.LIZIZ());
        C2269431DlS.LIZ(StringBuilderCache.release(sb3));
        if (!ThreadUtility.LIZIZ()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(scene);
            sb4.append(" ALSSceneViewModelProviders get thread error");
            String msg = StringBuilderCache.release(sb4);
            Intrinsics.checkNotNullParameter(msg, "msg");
            C2269431DlS.LIZ.e(msg);
        }
        t2 = (T) C0R64.LIZ(scene).get(modelClass);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(scene);
        sb5.append(" viewModelStore ");
        sb5.append(scene.getViewModelStore());
        C2269431DlS.LIZ(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(scene);
        sb6.append(" scope ");
        sb6.append(scene.getScope());
        C2269431DlS.LIZ(StringBuilderCache.release(sb6));
        return t2;
    }
}
