package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.experiment.HomeOptimizeTopTabVisibilityExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BTm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209671BTm extends ViewModel {
    public final MutableLiveData<Boolean> a;
    public final MutableLiveData<Boolean> b;
    public final MutableLiveData<Boolean> c;
    public final MutableLiveData<Boolean> d;
    public final MutableLiveData<String> e;
    public boolean f;
    public final MutableLiveData<Integer> g;
    public final C904530ZTs<Boolean> h;
    public final C904530ZTs<Float> i;
    public final MutableLiveData<Float> j;
    public final MutableLiveData<Integer> k;

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0ZTs, X.0ZTs<java.lang.Boolean>] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0ZTs, X.0ZTs<java.lang.Float>] */
    public C2209671BTm() {
        Boolean bool = Boolean.FALSE;
        this.a = new MutableLiveData<>(bool);
        final Boolean bool2 = Boolean.TRUE;
        this.b = new MutableLiveData<>(bool2);
        this.c = new MutableLiveData<>(bool);
        this.d = new MutableLiveData<>(bool);
        this.e = new MutableLiveData<>();
        new MutableLiveData(bool);
        new MutableLiveData(bool);
        this.g = new MutableLiveData<>(1);
        this.h = new MutableLiveData<T>(bool2) { // from class: X.0ZTs
            public boolean a;

            @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
            public final void setValue(T t2) {
                if (!this.a) {
                    super.setValue(t2);
                    this.a = true;
                    return;
                }
                T value = getValue();
                if (((Boolean) HomeOptimizeTopTabVisibilityExp.LIZ.getValue()).booleanValue()) {
                    if (Intrinsics.areEqual(value, t2)) {
                        return;
                    }
                } else if (!Intrinsics.areEqual(value, t2)) {
                    return;
                }
                super.setValue(t2);
            }
        };
        final Float fValueOf = Float.valueOf(1.0f);
        this.i = new MutableLiveData<T>(fValueOf) { // from class: X.0ZTs
            public boolean a;

            @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
            public final void setValue(T t2) {
                if (!this.a) {
                    super.setValue(t2);
                    this.a = true;
                    return;
                }
                T value = getValue();
                if (((Boolean) HomeOptimizeTopTabVisibilityExp.LIZ.getValue()).booleanValue()) {
                    if (Intrinsics.areEqual(value, t2)) {
                        return;
                    }
                } else if (!Intrinsics.areEqual(value, t2)) {
                    return;
                }
                super.setValue(t2);
            }
        };
        this.j = new MutableLiveData<>(fValueOf);
        this.k = new MutableLiveData<>(0);
    }
}
