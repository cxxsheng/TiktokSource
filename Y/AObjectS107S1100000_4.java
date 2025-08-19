package Y;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeMixActivityVM;
import kotlin.TuplesKt;

/* loaded from: classes45.dex */
public class AObjectS107S1100000_4 implements Observer {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS107S1100000_4 aObjectS107S1100000_4, Object obj) {
        ((LandscapeMixActivityVM) aObjectS107S1100000_4.l1).b.postValue(TuplesKt.to(aObjectS107S1100000_4.s0, Boolean.FALSE));
    }

    public static final void onChanged$1(AObjectS107S1100000_4 aObjectS107S1100000_4, Object obj) {
        ((LandscapeMixActivityVM) aObjectS107S1100000_4.l1).b.postValue(TuplesKt.to(aObjectS107S1100000_4.s0, Boolean.TRUE));
    }

    public AObjectS107S1100000_4(LandscapeMixActivityVM landscapeMixActivityVM, String str, int i) {
        this.$t = i;
        this.l1 = landscapeMixActivityVM;
        this.s0 = str;
    }
}
