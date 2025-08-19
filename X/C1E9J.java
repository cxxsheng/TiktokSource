package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;

/* renamed from: X.1E9J, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1E9J implements FragmentResultListener {
    public final Lifecycle LIZ;
    public final FragmentResultListener LIZIZ;
    public final LifecycleEventObserver LIZJ;

    @Override // androidx.fragment.app.FragmentResultListener
    public final void LIZ(Bundle bundle, String str) {
        this.LIZIZ.LIZ(bundle, str);
    }

    public C1E9J(Lifecycle lifecycle, FragmentResultListener fragmentResultListener, C1E99 c1e99) {
        this.LIZ = lifecycle;
        this.LIZIZ = fragmentResultListener;
        this.LIZJ = c1e99;
    }
}
