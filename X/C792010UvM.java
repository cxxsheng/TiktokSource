package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.flux.exp.FluxLifecycleBugFix;
import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0UvM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792010UvM extends FluxComponentLifecycle implements LifecycleOwner {
    public final boolean a;
    public FluxComponentLifecycle.State b;
    public final Lifecycle.State c;
    public final C792090UvU d;
    public final Map<Integer, C792030UvO> e;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.d;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0UvU] */
    public C792010UvM() {
        boolean z;
        if (FluxLifecycleBugFix.LIZ() == 3) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.b = FluxComponentLifecycle.State.DESTROYED;
        this.c = Lifecycle.State.INITIALIZED;
        this.d = new AbstractC797740VAz() { // from class: X.0UvU
            @Override // androidx.lifecycle.Lifecycle
            public final Lifecycle.State getCurrentState() {
                return this.a.c;
            }
        };
        this.e = new LinkedHashMap();
    }
}
