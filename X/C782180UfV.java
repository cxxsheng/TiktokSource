package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UfV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782180UfV extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();

    public final int Yk1() {
        Boolean value = this.c.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            return 0;
        }
        if (Intrinsics.areEqual(this.a.getValue(), bool)) {
            return 1;
        }
        if (!Intrinsics.areEqual(this.b.getValue(), bool)) {
            return 0;
        }
        return 2;
    }
}
