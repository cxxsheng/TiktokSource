package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Deprecated;

/* renamed from: X.0Vub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817020Vub extends ViewModelProvider {
    public static final ViewModelStore LIZJ = new ViewModelStore();
    public static final HashMap<String, Set<Lifecycle>> LIZLLL = new HashMap<>();
    public final ViewModelStore LIZ;
    public final HashMap<String, Set<Lifecycle>> LIZIZ;

    public /* synthetic */ C817020Vub() {
        this(new ViewModelProvider.NewInstanceFactory());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C817020Vub(ViewModelProvider.Factory factory) {
        ViewModelStore viewModelStore = LIZJ;
        super(viewModelStore, factory);
        this.LIZ = viewModelStore;
        this.LIZIZ = LIZLLL;
    }

    @Override // androidx.lifecycle.ViewModelProvider
    @Deprecated(message = "Unsupport get viewmodel without lifecycle, please use method get(Lifecycle,Class) or get(Lifecycle,String,Class) instead")
    public final <T extends ViewModel> T get(Class<T> cls) throws IllegalAccessException {
        throw new IllegalAccessException("Unsupport get viewmodel without lifecycle, please use method get(Lifecycle,Class) or get(Lifecycle,String,Class) instead");
    }

    @Override // androidx.lifecycle.ViewModelProvider
    public final <T extends ViewModel> T get(String str, Class<T> cls) throws IllegalAccessException {
        throw new IllegalAccessException("Unsupport get viewmodel without lifecycle, please use method get(Lifecycle,Class) or get(Lifecycle,String,Class) instead");
    }

    public final <T extends ViewModel> T LIZ(final Lifecycle lifecycle, final String str, Class<T> cls) {
        if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
            T t2 = (T) super.get(str, cls);
            Set<Lifecycle> linkedHashSet = this.LIZIZ.get(str);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>();
            }
            Set<Lifecycle> set = linkedHashSet;
            this.LIZIZ.put(str, set);
            if (!set.contains(lifecycle)) {
                set.add(lifecycle);
                final ViewModelStore viewModelStore = this.LIZ;
                final HashMap<String, Set<Lifecycle>> map = this.LIZIZ;
                lifecycle.addObserver(new LifecycleEventObserver(lifecycle, str, viewModelStore, map) { // from class: X.0UqC
                    public final Lifecycle a;
                    public final String b;
                    public final ViewModelStore c;
                    public final HashMap<String, Set<Lifecycle>> d;

                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            Set<Lifecycle> linkedHashSet2 = this.d.get(this.b);
                            if (linkedHashSet2 == null) {
                                linkedHashSet2 = new LinkedHashSet<>();
                            }
                            Set<Lifecycle> set2 = linkedHashSet2;
                            set2.remove(this.a);
                            if (set2.isEmpty()) {
                                this.c.put(this.b, new ViewModel() { // from class: X.0UGy
                                });
                                this.d.remove(this.b);
                            }
                        }
                    }

                    {
                        this.a = lifecycle;
                        this.b = str;
                        this.c = viewModelStore;
                        this.d = map;
                    }
                });
            }
            return t2;
        }
        throw new IllegalStateException("Could not get viewmodel when lifecycle was destroyed");
    }
}
