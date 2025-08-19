package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "废弃，不要使用单例传参")
/* renamed from: X.0B0K, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B0K implements ByteXGenericLifecycleObserver {
    public static final C0B0K a = new C0B0K();
    public static final Map<String, Object> b = new LinkedHashMap();

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            release();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void release() {
        ((LinkedHashMap) b).clear();
    }

    public final <T> T LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) ((LinkedHashMap) b).get(key);
        if (t2 == null) {
            return null;
        }
        return t2;
    }
}
