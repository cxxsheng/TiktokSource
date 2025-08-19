package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NaU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600710NaU {
    public static final C600710NaU LIZ = new C600710NaU();
    public static final Map<LifecycleOwner, C600720NaV> LIZIZ = new LinkedHashMap();

    public final synchronized C600720NaV LIZ(final LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Map<LifecycleOwner, C600720NaV> map = LIZIZ;
        C600720NaV c600720NaV = (C600720NaV) ((LinkedHashMap) map).get(lifecycleOwner);
        if (c600720NaV != null) {
            return c600720NaV;
        }
        C600720NaV c600720NaV2 = new C600720NaV();
        map.put(lifecycleOwner, c600720NaV2);
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Nad
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestory();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestory() {
                C600710NaU.LIZIZ.remove(lifecycleOwner);
            }
        });
        return c600720NaV2;
    }
}
