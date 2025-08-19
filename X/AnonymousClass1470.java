package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1470, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1470 extends ViewModel implements AnonymousClass1475 {
    public static final /* synthetic */ int e = 0;
    public final LifecycleOwner a;
    public final MutableLiveData<C19273710Ls> b;
    public final MutableLiveData<C403450Fl6> c;
    public final MutableLiveData<C778830Ua6> d;

    public AnonymousClass1470(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
    }

    public static void Yk1(AnonymousClass1470 anonymousClass1470, int i, int i2) {
        if (i2 != 1) {
            if (i2 == 2) {
                C147Q.LIZIZ = false;
            }
        } else {
            C147Q.LIZIZ = true;
        }
        anonymousClass1470.c.postValue(new C403450Fl6(Integer.valueOf(i), Integer.valueOf(i2), true));
    }
}
