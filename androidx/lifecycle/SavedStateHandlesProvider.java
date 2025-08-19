package androidx.lifecycle;

import X.C0XE3;
import X.InterfaceC1303250juS;
import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SavedStateHandlesProvider implements InterfaceC1303250juS {
    public final SavedStateRegistry a;
    public boolean b;
    public Bundle c;
    public final Lazy d;

    public final void LIZ() {
        if (!this.b) {
            Bundle bundleConsumeRestoredStateForKey = this.a.consumeRestoredStateForKey("androidx.lifecycle.internal.SavedStateHandlesProvider");
            Bundle bundle = new Bundle();
            Bundle bundle2 = this.c;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            if (bundleConsumeRestoredStateForKey != null) {
                bundle.putAll(bundleConsumeRestoredStateForKey);
            }
            this.c = bundle;
            this.b = true;
            this.d.getValue();
        }
    }

    @Override // X.InterfaceC1303250juS
    public final Bundle saveState() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((LinkedHashMap) ((C0XE3) this.d.getValue()).a).entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleSaveState = ((SavedStateHandle) entry.getValue()).LJ.saveState();
            if (!Intrinsics.areEqual(bundleSaveState, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleSaveState);
            }
        }
        this.b = false;
        return bundle;
    }

    public SavedStateHandlesProvider(SavedStateRegistry savedStateRegistry, ViewModelStoreOwner viewModelStoreOwner) {
        Intrinsics.checkNotNullParameter(savedStateRegistry, "savedStateRegistry");
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        this.a = savedStateRegistry;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(viewModelStoreOwner, 1));
    }
}
