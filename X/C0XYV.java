package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XYV, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XYV extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public String b;
    public String d;
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> e = new MutableLiveData<>();
    public final NextLiveData<C1021710caM> f = new NextLiveData<>();

    public final boolean Yk1() {
        Boolean value = this.c.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    public final boolean Zk1() {
        Boolean value = this.a.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    public final void al1(String str, boolean z) {
        if (!Intrinsics.areEqual(Boolean.valueOf(z), this.c.getValue())) {
            this.c.setValue(Boolean.valueOf(z));
            this.d = str;
        }
    }

    public final void bl1(String str, boolean z) {
        if (!Intrinsics.areEqual(Boolean.valueOf(z), this.a.getValue())) {
            this.a.setValue(Boolean.valueOf(z));
            this.b = str;
        }
    }
}
