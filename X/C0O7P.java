package X;

import com.bytedance.android.ec.common.api.IListenerHandle;
import com.bytedance.android.ec.common.api.IPageStateListener;
import com.bytedance.android.ec.common.api.IPageStateService;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O7P, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O7P implements IPageStateService {
    public final AtomicInteger LIZ = new AtomicInteger(0);
    public final ConcurrentHashMap<String, WeakReference<IPageStateListener>> LIZIZ = new ConcurrentHashMap<>();

    @Override // com.bytedance.android.ec.common.api.IPageStateService
    public final IPageStateListener getPageStateListener(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        WeakReference<IPageStateListener> weakReference = this.LIZIZ.get(id);
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.bytedance.android.ec.common.api.IPageStateService
    public final IListenerHandle setPageStateListener(IPageStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        final String strValueOf = String.valueOf(this.LIZ.incrementAndGet());
        this.LIZIZ.put(strValueOf, new WeakReference<>(listener));
        return new IListenerHandle() { // from class: X.0O7R
            @Override // com.bytedance.android.ec.common.api.IListenerHandle
            public final String getId() {
                return strValueOf;
            }

            @Override // com.bytedance.android.ec.common.api.IListenerHandle
            public final void remove() {
                this.LIZIZ.remove(strValueOf);
            }
        };
    }
}
