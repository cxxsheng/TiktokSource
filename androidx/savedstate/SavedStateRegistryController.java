package androidx.savedstate;

import X.C1899780zQb;
import X.InterfaceC1303250juS;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SavedStateRegistryController {
    public final SavedStateRegistryOwner LIZ;
    public final SavedStateRegistry LIZIZ = new SavedStateRegistry();
    public boolean LIZJ;

    public final SavedStateRegistry getSavedStateRegistry() {
        return this.LIZIZ;
    }

    public final void LIZ() {
        Lifecycle lifecycle = this.LIZ.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "owner.lifecycle");
        if (lifecycle.getCurrentState() == Lifecycle.State.INITIALIZED) {
            final SavedStateRegistryOwner savedStateRegistryOwner = this.LIZ;
            lifecycle.addObserver(new LifecycleEventObserver(savedStateRegistryOwner) { // from class: X.1AJn
                public final SavedStateRegistryOwner a;

                {
                    Intrinsics.checkNotNullParameter(savedStateRegistryOwner, "owner");
                    this.a = savedStateRegistryOwner;
                }

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_CREATE) {
                        source.getLifecycle().removeObserver(this);
                        Bundle bundleConsumeRestoredStateForKey = this.a.getSavedStateRegistry().consumeRestoredStateForKey("androidx.savedstate.Restarter");
                        if (bundleConsumeRestoredStateForKey == null) {
                            return;
                        }
                        ArrayList<String> stringArrayList = bundleConsumeRestoredStateForKey.getStringArrayList("classes_to_restore");
                        if (stringArrayList != null) {
                            Iterator<String> it = stringArrayList.iterator();
                            while (it.hasNext()) {
                                String next = it.next();
                                try {
                                    Class clsAsSubclass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(next, false, C2181601AJn.class.getClassLoader()).asSubclass(InterfaceC2181611AJo.class);
                                    Intrinsics.checkNotNullExpressionValue(clsAsSubclass, "{\n                Class.…class.java)\n            }");
                                    try {
                                        Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(new Class[0]);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
                                            Intrinsics.checkNotNullExpressionValue(objNewInstance, "{\n                constr…wInstance()\n            }");
                                            ((InterfaceC2181611AJo) objNewInstance).LIZ(this.a);
                                        } catch (Exception e) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("Failed to instantiate ");
                                            sb.append(next);
                                            throw new RuntimeException(StringBuilderCache.release(sb), e);
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("Class ");
                                        sb2.append(clsAsSubclass.getSimpleName());
                                        sb2.append(" must have default constructor in order to be automatically recreated");
                                        throw new IllegalStateException(StringBuilderCache.release(sb2), e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("Class ");
                                    sb3.append(next);
                                    sb3.append(" wasn't found");
                                    throw new RuntimeException(StringBuilderCache.release(sb3), e3);
                                }
                            }
                            return;
                        }
                        throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                    }
                    throw new AssertionError("Next event must be ON_CREATE");
                }
            });
            final SavedStateRegistry savedStateRegistry = this.LIZIZ;
            savedStateRegistry.getClass();
            if (!savedStateRegistry.LIZIZ) {
                lifecycle.addObserver(new LifecycleEventObserver() { // from class: X.1AJu
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        SavedStateRegistry this$0 = savedStateRegistry;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(lifecycleOwner, "<anonymous parameter 0>");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event == Lifecycle.Event.ON_START) {
                            this$0.LJFF = true;
                        } else {
                            if (event != Lifecycle.Event.ON_STOP) {
                                return;
                            }
                            this$0.LJFF = false;
                        }
                    }
                });
                savedStateRegistry.LIZIZ = true;
                this.LIZJ = true;
                return;
            }
            "SavedStateRegistry was already attached.".toString();
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        "Restarter must be created only during owner's initialization stage".toString();
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    public SavedStateRegistryController(SavedStateRegistryOwner savedStateRegistryOwner) {
        this.LIZ = savedStateRegistryOwner;
    }

    @JvmStatic
    public static final SavedStateRegistryController create(SavedStateRegistryOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new SavedStateRegistryController(owner);
    }

    public final void performRestore(Bundle bundle) {
        Bundle bundle2;
        if (!this.LIZJ) {
            LIZ();
        }
        Lifecycle lifecycle = this.LIZ.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "owner.lifecycle");
        if (!lifecycle.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            SavedStateRegistry savedStateRegistry = this.LIZIZ;
            if (savedStateRegistry.LIZIZ) {
                if (!savedStateRegistry.LIZLLL) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    savedStateRegistry.LIZJ = bundle2;
                    savedStateRegistry.LIZLLL = true;
                    return;
                }
                "SavedStateRegistry was already restored.".toString();
                throw new IllegalStateException("SavedStateRegistry was already restored.");
            }
            "You must call performAttach() before calling performRestore(Bundle).".toString();
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("performRestore cannot be called when owner is ");
        sb.append(lifecycle.getCurrentState());
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public final void performSave(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        SavedStateRegistry savedStateRegistry = this.LIZIZ;
        savedStateRegistry.getClass();
        Bundle bundle = new Bundle();
        Bundle bundle2 = savedStateRegistry.LIZJ;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        C1899780zQb<String, InterfaceC1303250juS>.d dVarIteratorWithAdditions = savedStateRegistry.LIZ.iteratorWithAdditions();
        Intrinsics.checkNotNullExpressionValue(dVarIteratorWithAdditions, "this.components.iteratorWithAdditions()");
        while (dVarIteratorWithAdditions.hasNext()) {
            Map.Entry entry = (Map.Entry) dVarIteratorWithAdditions.next();
            bundle.putBundle((String) entry.getKey(), ((InterfaceC1303250juS) entry.getValue()).saveState());
        }
        if (!bundle.isEmpty()) {
            outBundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
        }
    }
}
