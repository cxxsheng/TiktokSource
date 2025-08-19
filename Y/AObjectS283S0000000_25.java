package Y;

import X.C1025390cgI;
import X.C1109240erX;
import X.C1128280fMF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* loaded from: classes19.dex */
public class AObjectS283S0000000_25 implements Observer {
    public final int $t;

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

    public AObjectS283S0000000_25(int i) {
        this.$t = i;
    }

    public static final void onChanged$1(AObjectS283S0000000_25 aObjectS283S0000000_25, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 3) {
            EventBusWrapper.post(new C1128280fMF(""));
        }
    }

    public static final void onChanged$0(AObjectS283S0000000_25 aObjectS283S0000000_25, Object obj) {
        C1025390cgI c1025390cgI = (C1025390cgI) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChanged() called with: t = ");
        sb.append(c1025390cgI);
        CrashlyticsWrapper.log(4, "UGUndertakeBizShower", StringBuilderCache.release(sb));
        C1109240erX.LIZJ = c1025390cgI;
        C1109240erX.LIZ.getClass();
        C1109240erX.LIZ();
    }
}
