package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jlf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297800jlf extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public final LifecycleOwner a;
    public final MutableLiveData<Boolean> b;
    public MutableLiveData<Integer> c;
    public final MutableLiveData<Boolean> d;

    public C1297800jlf(LifecycleOwner fg) {
        Intrinsics.checkNotNullParameter(fg, "fg");
        this.a = fg;
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
    }
}
