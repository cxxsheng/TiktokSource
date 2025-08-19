package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.tabguide.IndicatorSetColorFrom;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gb4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175910gb4 extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public final NextLiveData<Integer> a = new NextLiveData<>();
    public int b;
    public int c;

    public final void Yk1(int i, IndicatorSetColorFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        int i2 = C1175920gb5.LIZ[from.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                this.a.setValue(Integer.valueOf(i));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        Integer value = this.a.getValue();
        int i3 = this.b;
        if (value == null || value.intValue() != i3) {
            Integer value2 = this.a.getValue();
            int i4 = this.c;
            if ((value2 == null || value2.intValue() != i4) && this.a.getValue() != null && i != this.c) {
                return;
            }
        }
        this.a.setValue(Integer.valueOf(i));
    }
}
