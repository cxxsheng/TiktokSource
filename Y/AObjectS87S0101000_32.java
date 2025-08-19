package Y;

import X.AbstractC1587520rIx;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes27.dex */
public class AObjectS87S0101000_32 implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS87S0101000_32 aObjectS87S0101000_32) {
        Context context = (Context) aObjectS87S0101000_32.l0;
        return context.getResources().getString(aObjectS87S0101000_32.i1);
    }

    public static final Object invoke$1(AObjectS87S0101000_32 aObjectS87S0101000_32) {
        int i = aObjectS87S0101000_32.i1;
        AbstractC1587520rIx abstractC1587520rIx = (AbstractC1587520rIx) aObjectS87S0101000_32.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showType=");
        sb.append(i);
        sb.append(" messageType=");
        sb.append(abstractC1587520rIx.getClass().getName());
        return StringBuilderCache.release(sb);
    }

    public AObjectS87S0101000_32(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
