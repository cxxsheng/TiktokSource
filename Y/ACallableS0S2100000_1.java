package Y;

import android.text.TextPaint;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class ACallableS0S2100000_1 implements Callable {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S2100000_1 aCallableS0S2100000_1) {
        TextPaint paint = ((TextView) aCallableS0S2100000_1.l2).getPaint();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aCallableS0S2100000_1.s0);
        sb.append(aCallableS0S2100000_1.s1);
        float fMeasureText = paint.measureText(StringBuilderCache.release(sb));
        float width = ((TextView) aCallableS0S2100000_1.l2).getWidth() * 2;
        int length = aCallableS0S2100000_1.s0.length();
        if (width < fMeasureText) {
            TextPaint paint2 = ((TextView) aCallableS0S2100000_1.l2).getPaint();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("...");
            sb2.append(aCallableS0S2100000_1.s1);
            float fMeasureText2 = paint2.measureText(StringBuilderCache.release(sb2));
            length = 5;
            while (true) {
                if (length >= aCallableS0S2100000_1.s0.length()) {
                    break;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                String strSubstring = aCallableS0S2100000_1.s0.substring(0, length);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb3.append(strSubstring);
                sb3.append("...");
                if (((TextView) aCallableS0S2100000_1.l2).getPaint().measureText(StringBuilderCache.release(sb3)) < width - fMeasureText2) {
                    length++;
                } else {
                    length--;
                    break;
                }
            }
        }
        return Integer.valueOf(length);
    }

    public static final Object call$1(ACallableS0S2100000_1 aCallableS0S2100000_1) {
        TextPaint paint = ((TextView) aCallableS0S2100000_1.l2).getPaint();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aCallableS0S2100000_1.s0);
        sb.append(aCallableS0S2100000_1.s1);
        float fMeasureText = paint.measureText(StringBuilderCache.release(sb));
        float width = ((TextView) aCallableS0S2100000_1.l2).getWidth() * 2;
        int length = aCallableS0S2100000_1.s0.length();
        if (width < fMeasureText) {
            TextPaint paint2 = ((TextView) aCallableS0S2100000_1.l2).getPaint();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("...");
            sb2.append(aCallableS0S2100000_1.s1);
            float fMeasureText2 = paint2.measureText(StringBuilderCache.release(sb2));
            length = 5;
            while (true) {
                if (length >= aCallableS0S2100000_1.s0.length()) {
                    break;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                String strSubstring = aCallableS0S2100000_1.s0.substring(0, length);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb3.append(strSubstring);
                sb3.append("...");
                if (((TextView) aCallableS0S2100000_1.l2).getPaint().measureText(StringBuilderCache.release(sb3)) < width - fMeasureText2) {
                    length++;
                } else {
                    length--;
                    break;
                }
            }
        }
        return Integer.valueOf(length);
    }

    public ACallableS0S2100000_1(TextView textView, String str, String str2, int i) {
        this.$t = i;
        this.l2 = textView;
        this.s0 = str;
        this.s1 = str2;
    }
}
