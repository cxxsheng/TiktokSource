package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0gQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169420gQb {
    public static final Map<Integer, C1169240gQJ> LIZ = new LinkedHashMap();

    public static C1169240gQJ LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        Map<Integer, C1169240gQJ> map = LIZ;
        C1169240gQJ c1169240gQJ = (C1169240gQJ) ((LinkedHashMap) map).get(Integer.valueOf(fragmentActivity.hashCode()));
        if (c1169240gQJ == null) {
            final int iHashCode = fragmentActivity.hashCode();
            C1169240gQJ c1169240gQJ2 = new C1169240gQJ();
            map.put(Integer.valueOf(iHashCode), c1169240gQJ2);
            fragmentActivity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0gQh
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    C1169420gQb.LIZ.remove(Integer.valueOf(iHashCode));
                }
            });
            return c1169240gQJ2;
        }
        return c1169240gQJ;
    }
}
