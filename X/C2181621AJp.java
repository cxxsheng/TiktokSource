package X;

import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AJp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181621AJp implements InterfaceC1303250juS {
    public final Set<String> a;

    @Override // X.InterfaceC1303250juS
    public final Bundle saveState() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }

    public C2181621AJp(SavedStateRegistry registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.a = new LinkedHashSet();
        registry.LIZIZ("androidx.savedstate.Restarter", this);
    }
}
