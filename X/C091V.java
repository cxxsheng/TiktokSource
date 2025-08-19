package X;

import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.091V, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C091V {
    public static final HashMap<String, IAIGCLoraService.ICreateModelCallback> LIZ = new HashMap<>();

    public static IAIGCLoraService.ICreateModelCallback LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZ.get(key);
    }

    public static void LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C0GIK c0gik = C0GIK.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release=");
        sb.append(key);
        C1G59.LJIILJJIL(c0gik, "AIGCLoraCallbackStorage", StringBuilderCache.release(sb));
        LIZ.remove(key);
    }

    public static String LIZIZ(final ComponentActivity componentActivity, IAIGCLoraService.ICreateModelCallback callback) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String strLIZ = C500380Jd3.LIZ();
        if (componentActivity != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(new LifecycleEventObserver(componentActivity, strLIZ) { // from class: X.091K
                public final LifecycleOwner a;
                public final String b;

                {
                    Intrinsics.checkNotNullParameter(componentActivity, "lifecycleOwner");
                    Intrinsics.checkNotNullParameter(strLIZ, "key");
                    this.a = componentActivity;
                    this.b = strLIZ;
                }

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                        C091V.LIZJ(this.b);
                        this.a.getLifecycle().removeObserver(this);
                    }
                }
            });
        }
        LIZ.put(strLIZ, callback);
        C0GIK c0gik = C0GIK.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register=");
        sb.append(strLIZ);
        C1G59.LJIILJJIL(c0gik, "AIGCLoraCallbackStorage", StringBuilderCache.release(sb));
        return strLIZ;
    }
}
