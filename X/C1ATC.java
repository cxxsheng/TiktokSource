package X;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.SavedStateHandlesProvider;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.savedstate.SavedStateRegistryOwner;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ATC, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ATC {
    public static final C1ATD LIZ = new C0F7N<SavedStateRegistryOwner>() { // from class: X.1ATD
    };
    public static final C1ATE LIZIZ = new C0F7N<ViewModelStoreOwner>() { // from class: X.1ATE
    };
    public static final C1ATF LIZJ = new C0F7N<Bundle>() { // from class: X.1ATF
    };

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends SavedStateRegistryOwner & ViewModelStoreOwner> void LIZIZ(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Lifecycle.State currentState = t2.getLifecycle().getCurrentState();
        if (currentState != Lifecycle.State.INITIALIZED && currentState != Lifecycle.State.CREATED) {
            "Failed requirement.".toString();
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (t2.getSavedStateRegistry().LIZ() == null) {
            final SavedStateHandlesProvider savedStateHandlesProvider = new SavedStateHandlesProvider(t2.getSavedStateRegistry(), t2);
            t2.getSavedStateRegistry().LIZIZ("androidx.lifecycle.internal.SavedStateHandlesProvider", savedStateHandlesProvider);
            t2.getLifecycle().addObserver(new LifecycleEventObserver(savedStateHandlesProvider) { // from class: X.0AxW
                public final SavedStateHandlesProvider a;

                {
                    Intrinsics.checkNotNullParameter(savedStateHandlesProvider, "provider");
                    this.a = savedStateHandlesProvider;
                }

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_CREATE) {
                        source.getLifecycle().removeObserver(this);
                        this.a.LIZ();
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Next event must be ON_CREATE, it was ");
                    sb.append(event);
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
            });
        }
    }

    public static final SavedStateHandle LIZ(CreationExtras creationExtras) {
        SavedStateHandlesProvider savedStateHandlesProvider;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(creationExtras, "<this>");
        SavedStateRegistryOwner savedStateRegistryOwner = (SavedStateRegistryOwner) creationExtras.LIZ(LIZ);
        if (savedStateRegistryOwner != null) {
            ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) creationExtras.LIZ(LIZIZ);
            if (viewModelStoreOwner != null) {
                Bundle bundle2 = (Bundle) creationExtras.LIZ(LIZJ);
                String str = (String) creationExtras.LIZ(ViewModelProvider.NewInstanceFactory.VIEW_MODEL_KEY);
                if (str != null) {
                    InterfaceC1303250juS interfaceC1303250juSLIZ = savedStateRegistryOwner.getSavedStateRegistry().LIZ();
                    if ((interfaceC1303250juSLIZ instanceof SavedStateHandlesProvider) && (savedStateHandlesProvider = (SavedStateHandlesProvider) interfaceC1303250juSLIZ) != null) {
                        C0XE3 c0xe3 = (C0XE3) new ViewModelProvider(viewModelStoreOwner, new C0XE2()).get("androidx.lifecycle.internal.SavedStateHandlesVM", C0XE3.class);
                        SavedStateHandle savedStateHandle = (SavedStateHandle) ((LinkedHashMap) c0xe3.a).get(str);
                        if (savedStateHandle == null) {
                            savedStateHandlesProvider.LIZ();
                            Bundle bundle3 = savedStateHandlesProvider.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = savedStateHandlesProvider.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = savedStateHandlesProvider.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                savedStateHandlesProvider.c = null;
                            }
                            SavedStateHandle savedStateHandleLIZ = C0H96.LIZ(bundle, bundle2);
                            c0xe3.a.put(str, savedStateHandleLIZ);
                            return savedStateHandleLIZ;
                        }
                        return savedStateHandle;
                    }
                    throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                }
                throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            }
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
    }
}
