package androidx.lifecycle;

import X.C2273171DrU;
import X.InterfaceC2273231Dra;
import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class ReportFragment extends Fragment {
    public static final /* synthetic */ int b = 0;
    public InterfaceC2273231Dra a;

    @Override // android.app.Fragment
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "fragment");
        super.onDestroy();
        LIZ(Lifecycle.Event.ON_DESTROY);
        this.a = null;
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onPause() {
        boolean zPush = SceneContextTracker.push(this, "onPause", "fragment");
        super.onPause();
        LIZ(Lifecycle.Event.ON_PAUSE);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        boolean zPush = SceneContextTracker.push(this, "onResume", "fragment");
        super.onResume();
        InterfaceC2273231Dra interfaceC2273231Dra = this.a;
        if (interfaceC2273231Dra != null) {
            interfaceC2273231Dra.onResume();
        }
        LIZ(Lifecycle.Event.ON_RESUME);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        boolean zPush = SceneContextTracker.push(this, "onStart", "fragment");
        super.onStart();
        InterfaceC2273231Dra interfaceC2273231Dra = this.a;
        if (interfaceC2273231Dra != null) {
            interfaceC2273231Dra.onStart();
        }
        LIZ(Lifecycle.Event.ON_START);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        boolean zPush = SceneContextTracker.push(this, "onStop", "fragment");
        super.onStop();
        LIZ(Lifecycle.Event.ON_STOP);
        SceneContextTracker.pop(zPush);
    }

    public final void LIZ(Lifecycle.Event event) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            C2273171DrU.LIZ(activity, event);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onActivityCreated", "fragment");
        super.onActivityCreated(bundle);
        InterfaceC2273231Dra interfaceC2273231Dra = this.a;
        if (interfaceC2273231Dra != null) {
            interfaceC2273231Dra.onCreate();
        }
        LIZ(Lifecycle.Event.ON_CREATE);
        SceneContextTracker.pop(zPush);
    }
}
