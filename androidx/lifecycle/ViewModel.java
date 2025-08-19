package androidx.lifecycle;

import X.C1G1Q;
import java.io.Closeable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes47.dex */
public abstract class ViewModel {
    public final C1G1Q impl;

    public void onCleared() {
    }

    public ViewModel() {
        this.impl = new C1G1Q();
    }

    public final void clear$lifecycle_viewmodel_release() {
        C1G1Q c1g1q = this.impl;
        if (c1g1q != null && !c1g1q.LIZLLL) {
            c1g1q.LIZLLL = true;
            synchronized (c1g1q.LIZ) {
                Iterator it = ((LinkedHashMap) c1g1q.LIZIZ).values().iterator();
                while (it.hasNext()) {
                    C1G1Q.LIZJ((AutoCloseable) it.next());
                }
                Iterator<AutoCloseable> it2 = c1g1q.LIZJ.iterator();
                while (it2.hasNext()) {
                    C1G1Q.LIZJ(it2.next());
                }
                c1g1q.LIZJ.clear();
            }
        }
        onCleared();
    }

    public void addCloseable(AutoCloseable closeable) {
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        C1G1Q c1g1q = this.impl;
        if (c1g1q != null) {
            c1g1q.LIZ(closeable);
        }
    }

    public ViewModel(CoroutineScope viewModelScope) {
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        this.impl = new C1G1Q(viewModelScope);
    }

    public final <T extends AutoCloseable> T getCloseable(String key) {
        T t2;
        Intrinsics.checkNotNullParameter(key, "key");
        C1G1Q c1g1q = this.impl;
        if (c1g1q != null) {
            synchronized (c1g1q.LIZ) {
                t2 = (T) c1g1q.LIZIZ.get(key);
            }
            return t2;
        }
        return null;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced by `AutoCloseable` overload.")
    public /* synthetic */ void addCloseable(Closeable closeable) {
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        C1G1Q c1g1q = this.impl;
        if (c1g1q != null) {
            c1g1q.LIZ(closeable);
        }
    }

    public ViewModel(AutoCloseable... closeables) {
        Intrinsics.checkNotNullParameter(closeables, "closeables");
        this.impl = new C1G1Q((AutoCloseable[]) Arrays.copyOf(closeables, closeables.length));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced by `AutoCloseable` overload.")
    public /* synthetic */ ViewModel(Closeable... closeables) {
        Intrinsics.checkNotNullParameter(closeables, "closeables");
        this.impl = new C1G1Q((AutoCloseable[]) Arrays.copyOf(closeables, closeables.length));
    }

    public final void addCloseable(String key, AutoCloseable closeable) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        C1G1Q c1g1q = this.impl;
        if (c1g1q != null) {
            c1g1q.LIZIZ(key, closeable);
        }
    }

    public ViewModel(CoroutineScope viewModelScope, AutoCloseable... closeables) {
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        Intrinsics.checkNotNullParameter(closeables, "closeables");
        this.impl = new C1G1Q(viewModelScope, (AutoCloseable[]) Arrays.copyOf(closeables, closeables.length));
    }
}
