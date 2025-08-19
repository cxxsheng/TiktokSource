package X;

import android.app.Fragment;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.1DrZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class FragmentC2273221DrZ extends Fragment implements LifecycleOwner {
    public final Map<Integer, View> b = new LinkedHashMap();
    public final LifecycleRegistry a = new LifecycleRegistry(this);

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.a;
    }

    @Override // android.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((LinkedHashMap) this.b).clear();
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "fragment");
        super.onDestroy();
        this.a.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onPause() {
        boolean zPush = SceneContextTracker.push(this, "onPause", "fragment");
        super.onPause();
        this.a.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        boolean zPush = SceneContextTracker.push(this, "onResume", "fragment");
        super.onResume();
        this.a.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        boolean zPush = SceneContextTracker.push(this, "onStart", "fragment");
        super.onStart();
        this.a.handleLifecycleEvent(Lifecycle.Event.ON_START);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        boolean zPush = SceneContextTracker.push(this, "onStop", "fragment");
        super.onStop();
        this.a.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onActivityCreated", "fragment");
        super.onActivityCreated(bundle);
        this.a.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        SceneContextTracker.pop(zPush);
    }
}
