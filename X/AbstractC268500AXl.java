package X;

import X.InterfaceC268520AXn;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.liveinteract.component.MultiComponentManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AXl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public abstract class AbstractC268500AXl<T extends InterfaceC268520AXn> {
    public final LifecycleOwner LIZ;
    public T LIZIZ;

    public abstract T LIZ();

    public AbstractC268500AXl(MultiComponentManager lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = lifecycleOwner;
    }
}
