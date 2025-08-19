package Y;

import X.C2214071BeM;
import X.C2231941CHd;
import X.C2387521IRn;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.common.widget.RTViewPager;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes43.dex */
public class AObjectS524S0100000_47 implements Function0 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS524S0100000_47 aObjectS524S0100000_47) {
        C2231941CHd.LIZIZ((TagLayout) aObjectS524S0100000_47.l0);
        return null;
    }

    public static final Object invoke$1(AObjectS524S0100000_47 aObjectS524S0100000_47) {
        RuntimeException runtimeException = (RuntimeException) aObjectS524S0100000_47.l0;
        int i = RTViewPager.e5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTViewPageronTouchEvent->");
        sb.append(runtimeException);
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$2(AObjectS524S0100000_47 aObjectS524S0100000_47) {
        C2387521IRn c2387521IRn = (C2387521IRn) aObjectS524S0100000_47.l0;
        return new C2214071BeM(c2387521IRn.b, c2387521IRn.c, new LinkedHashMap());
    }

    public AObjectS524S0100000_47(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
