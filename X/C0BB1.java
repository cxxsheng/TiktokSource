package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BB1, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BB1 {
    public final LifecycleOwner LIZ;
    public final C0BB4 LIZIZ;
    public Disposable LIZJ;
    public int LIZLLL;

    public C0BB1(FragmentActivity lifecycleOwner, C0BB4 callback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = callback;
    }
}
