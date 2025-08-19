package Y;

import android.widget.TextView;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class AContinuationS26S2100000_1 implements Continuation {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS26S2100000_1 aContinuationS26S2100000_1, Task result) {
        String str;
        Intrinsics.checkNotNullParameter(result, "result");
        Integer numValueOf = (Integer) result.getResult();
        do {
            TextView textView = (TextView) aContinuationS26S2100000_1.l2;
            StringBuilder sb = StringBuilderCache.get();
            String str2 = aContinuationS26S2100000_1.s0;
            Intrinsics.checkNotNull(numValueOf);
            String strSubstring = str2.substring(0, numValueOf.intValue());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            if (numValueOf.intValue() == aContinuationS26S2100000_1.s0.length()) {
                str = "";
            } else {
                str = "...";
            }
            sb.append(str);
            sb.append(aContinuationS26S2100000_1.s1);
            textView.setText(StringBuilderCache.release(sb));
            numValueOf = Integer.valueOf(numValueOf.intValue() - 1);
        } while (((TextView) aContinuationS26S2100000_1.l2).getLineCount() > 2);
        return "";
    }

    public static final Object then$1(AContinuationS26S2100000_1 aContinuationS26S2100000_1, Task result) {
        String str;
        Intrinsics.checkNotNullParameter(result, "result");
        Integer numValueOf = (Integer) result.getResult();
        do {
            TextView textView = (TextView) aContinuationS26S2100000_1.l2;
            StringBuilder sb = StringBuilderCache.get();
            String str2 = aContinuationS26S2100000_1.s0;
            Intrinsics.checkNotNull(numValueOf);
            String strSubstring = str2.substring(0, numValueOf.intValue());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            if (numValueOf.intValue() == aContinuationS26S2100000_1.s0.length()) {
                str = "";
            } else {
                str = "...";
            }
            sb.append(str);
            sb.append(aContinuationS26S2100000_1.s1);
            textView.setText(StringBuilderCache.release(sb));
            numValueOf = Integer.valueOf(numValueOf.intValue() - 1);
        } while (((TextView) aContinuationS26S2100000_1.l2).getLineCount() > 2);
        return "";
    }

    public AContinuationS26S2100000_1(TextView textView, String str, String str2, int i) {
        this.$t = i;
        this.l2 = textView;
        this.s0 = str;
        this.s1 = str2;
    }
}
