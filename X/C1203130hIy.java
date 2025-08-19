package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0hIy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203130hIy extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public final NextLiveData<C1200890hFM> a = new NextLiveData<>();
    public final NextLiveData<Integer> b = new NextLiveData<>();
    public final NextLiveData<Pair<Boolean, String>> c = new NextLiveData<>();
    public Function0<String> d;

    public final boolean Zk1() {
        Pair<Boolean, String> value = this.c.getValue();
        if (value != null) {
            return value.getFirst().booleanValue();
        }
        return false;
    }

    public final void Yk1(String str, boolean z) {
        this.c.setValue(TuplesKt.to(Boolean.valueOf(z), str));
    }

    public static void al1(C1203130hIy c1203130hIy, int i, String str, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        c1203130hIy.a.setValue(new C1200890hFM(i, str, null));
    }
}
