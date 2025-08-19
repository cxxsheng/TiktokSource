package Y;

import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.jedi.arch.ext.list.differ.JediAsyncListDiffer;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public class ARunnableS9S0401000_7 implements Runnable {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    public static final void run$0(ARunnableS9S0401000_7 aRunnableS9S0401000_7) {
        JediAsyncListDiffer.submitList$lambda$1((JediAsyncListDiffer) aRunnableS9S0401000_7.l0, (List) aRunnableS9S0401000_7.l1, (List) aRunnableS9S0401000_7.l2, aRunnableS9S0401000_7.i4, (Function0) aRunnableS9S0401000_7.l3);
    }

    public static final void run$1(ARunnableS9S0401000_7 aRunnableS9S0401000_7) {
        JediAsyncListDiffer.submitList$lambda$1$lambda$0((JediAsyncListDiffer) aRunnableS9S0401000_7.l0, aRunnableS9S0401000_7.i4, (List) aRunnableS9S0401000_7.l1, (DiffUtil.DiffResult) aRunnableS9S0401000_7.l2, (Function0) aRunnableS9S0401000_7.l3);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS9S0401000_7(Object obj, int i, Object obj2, Object obj3, Object obj4, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i4 = i;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
