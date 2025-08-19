package X;

import android.content.res.Configuration;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Xv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1666806Xv extends Fragment implements SceneInterface {
    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/FeedLiveItemFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FeedLiveItemFragment";
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C1666706Xu c1666706Xu = (C1666706Xu) uV(C1666706Xu.class);
        if (c1666706Xu != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1666706Xu.c.LIZ(c1666706Xu, C1666706Xu.d[1])) != null) {
            interfaceC1162304Zu.setValue(newConfig);
        }
    }

    public final <T extends C1627510sLS> T uV(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        T t2 = null;
        if (isDetached()) {
            return null;
        }
        try {
            t2 = (T) C183P.LIZIZ(this, null).LIZ(modelClass);
            return t2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.fee184", "gsh", "java/lang/Exception", ProfileManager.VERSION);
            C1EWD.LIZJ(6, "FeedLiveItemFragment", e.getMessage());
            return t2;
        }
    }
}
