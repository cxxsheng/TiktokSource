package Y;

import X.C986290bfE;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* loaded from: classes17.dex */
public class AObjectS333S0200000_23 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final Object invoke$0(AObjectS333S0200000_23 aObjectS333S0200000_23) {
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) aObjectS333S0200000_23.l0;
        C986290bfE c986290bfE = (C986290bfE) aObjectS333S0200000_23.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewHolder[");
        sb.append(viewHolder.getAdapterPosition());
        sb.append("]被收回了，卡片类型为");
        sb.append(c986290bfE.toString());
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$1(AObjectS333S0200000_23 aObjectS333S0200000_23) {
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) aObjectS333S0200000_23.l0;
        C986290bfE c986290bfE = (C986290bfE) aObjectS333S0200000_23.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewHolder[");
        sb.append(viewHolder.getAdapterPosition());
        sb.append("]被收回了，卡片类型为");
        sb.append(c986290bfE.toString());
        return StringBuilderCache.release(sb);
    }

    public AObjectS333S0200000_23(RecyclerView.ViewHolder viewHolder, C986290bfE c986290bfE, int i) {
        this.$t = i;
        this.l0 = viewHolder;
        this.l1 = c986290bfE;
    }
}
