package X;

import android.os.Bundle;

/* renamed from: X.0alz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C952040alz extends ViewOnAttachStateChangeListenerC952030aly {
    public boolean g;

    @Override // X.ViewOnAttachStateChangeListenerC952030aly, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/livecommerce/iron/ui/BaseLazyFragment";
    }

    @Override // X.ViewOnAttachStateChangeListenerC952030aly, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BaseLazyFragment";
    }

    @Override // X.ViewOnAttachStateChangeListenerC952030aly, X.InterfaceC952060am1
    public final void S2(boolean z) {
        if (!this.g && z) {
            this.g = true;
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC952030aly, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f.add(this);
    }
}
