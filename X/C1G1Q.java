package X;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.1G1Q, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G1Q {
    public final C1G1P LIZ;
    public final Map<String, AutoCloseable> LIZIZ;
    public final Set<AutoCloseable> LIZJ;
    public volatile boolean LIZLLL;

    public C1G1Q() {
        this.LIZ = new C1G1P();
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashSet();
    }

    public static void LIZJ(AutoCloseable autoCloseable) throws Exception {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public final void LIZ(AutoCloseable closeable) {
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        if (this.LIZLLL) {
            LIZJ(closeable);
            return;
        }
        synchronized (this.LIZ) {
            this.LIZJ.add(closeable);
        }
    }

    public C1G1Q(AutoCloseable... closeables) {
        Intrinsics.checkNotNullParameter(closeables, "closeables");
        this.LIZ = new C1G1P();
        this.LIZIZ = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.LIZJ = linkedHashSet;
        CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, closeables);
    }

    public C1G1Q(CoroutineScope viewModelScope) {
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        this.LIZ = new C1G1P();
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashSet();
        LIZIZ("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", new C1G1O(viewModelScope.getCoroutineContext()));
    }

    public final void LIZIZ(String key, AutoCloseable closeable) {
        AutoCloseable autoCloseablePut;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        if (this.LIZLLL) {
            LIZJ(closeable);
            return;
        }
        synchronized (this.LIZ) {
            autoCloseablePut = this.LIZIZ.put(key, closeable);
        }
        LIZJ(autoCloseablePut);
    }

    public C1G1Q(CoroutineScope viewModelScope, AutoCloseable... closeables) {
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        Intrinsics.checkNotNullParameter(closeables, "closeables");
        this.LIZ = new C1G1P();
        this.LIZIZ = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.LIZJ = linkedHashSet;
        LIZIZ("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", new C1G1O(viewModelScope.getCoroutineContext()));
        CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, closeables);
    }
}
