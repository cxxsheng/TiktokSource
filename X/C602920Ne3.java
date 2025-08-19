package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ne3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602920Ne3 {
    public static final C602920Ne3 LIZ = new C602920Ne3();
    public static final Map<LifecycleOwner, C602900Ne1> LIZIZ = new LinkedHashMap();

    public final synchronized C602900Ne1 LIZ(final FragmentActivity lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Map<LifecycleOwner, C602900Ne1> map = LIZIZ;
        C602900Ne1 c602900Ne1 = (C602900Ne1) ((LinkedHashMap) map).get(lifecycleOwner);
        if (c602900Ne1 != null) {
            return c602900Ne1;
        }
        C602900Ne1 c602900Ne12 = new C602900Ne1();
        map.put(lifecycleOwner, c602900Ne12);
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Ne4
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestory();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestory() {
                C602920Ne3.LIZIZ.remove(lifecycleOwner);
            }
        });
        return c602900Ne12;
    }
}
