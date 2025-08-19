package X;

import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.0F6W, reason: invalid class name */
/* loaded from: classes54.dex */
public class C0F6W implements ViewModelStoreOwner {
    public final InterfaceC388170F3s a;
    public final ViewModelStore b;
    public final C0F6W c;
    public final boolean d;
    public final Map<KClass<?>, ViewModelProvider.Factory> e;

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return this.b;
    }

    public final C0F6W LIZIZ() {
        if (this.d) {
            return this;
        }
        C0F6W c0f6w = this.c;
        if (c0f6w != null) {
            return c0f6w.LIZIZ();
        }
        return null;
    }

    public final C0F6W LIZ(InterfaceC388170F3s key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(this.a, key)) {
            return this;
        }
        C0F6W c0f6w = this.c;
        if (c0f6w != null) {
            return c0f6w.LIZ(key);
        }
        return null;
    }

    public C0F6W(InterfaceC388170F3s key, ViewModelStore vmStore, C0F6W c0f6w) {
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(vmStore, "vmStore");
        this.a = key;
        this.b = vmStore;
        this.c = c0f6w;
        if (c0f6w == null) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        new Object() { // from class: X.0F6X
            public final MutableSharedFlow<Object> LIZ = SharedFlowKt.MutableSharedFlow(0, 64, BufferOverflow.DROP_OLDEST);

            {
                new LinkedHashMap();
                new ReentrantLock();
            }
        };
        this.e = new LinkedHashMap();
    }
}
