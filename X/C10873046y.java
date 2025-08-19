package X;

import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.046y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10873046y {
    public static final int LIZ(TextView textView, CharSequence charSequence, CharSequence charSequence2, int i, Function3<? super String, ? super CharSequence, ? super Integer, ? extends CharSequence> function3) {
        Ref.IntRef intRef = new Ref.IntRef();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (textView.getLayout() == null) {
            return -1;
        }
        if (LIZIZ(linkedHashMap, intRef, charSequence, charSequence2, textView, function3, charSequence.length()) <= i) {
            textView.setText(charSequence);
            return charSequence.length();
        }
        int length = charSequence.length();
        int i2 = 0;
        while (true) {
            if (i2 > length) {
                break;
            }
            int i3 = (i2 + length) / 2;
            int iLIZIZ = LIZIZ(linkedHashMap, intRef, charSequence, charSequence2, textView, function3, i3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("binarySearch: (");
            sb.append(i2);
            sb.append(", ");
            sb.append(i3);
            sb.append(", ");
            sb.append(length);
            sb.append("), pLineCount = ");
            sb.append(iLIZIZ);
            String strRelease = StringBuilderCache.release(sb);
            if (iLIZIZ < i) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(", targetLineCount = ");
                sb2.append(i);
                sb2.append(", pLineCount < targetLineCount");
                StringBuilderCache.release(sb2);
                i2 = i3 + 1;
            } else if (iLIZIZ == i) {
                i2 = i3 + 1;
                int iLIZIZ2 = LIZIZ(linkedHashMap, intRef, charSequence, charSequence2, textView, function3, i2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append(", nLineCount = ");
                sb3.append(iLIZIZ2);
                StringBuilderCache.release(sb3);
                int i4 = i + 1;
                if (iLIZIZ2 >= i4) {
                    if (iLIZIZ2 == i4) {
                        return i3;
                    }
                }
            } else {
                length = i3 - 1;
            }
        }
        return -1;
    }

    public static final int LIZIZ(Map map, Ref.IntRef intRef, CharSequence charSequence, CharSequence charSequence2, TextView textView, Function3 function3, int i) {
        CharSequence charSequence3;
        Integer num = (Integer) ((LinkedHashMap) map).get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        intRef.element++;
        String string = charSequence.subSequence(0, i).toString();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append((Object) charSequence2);
        CharSequence charSequenceRelease = StringBuilderCache.release(sb);
        if (function3 != null && (charSequence3 = (CharSequence) function3.invoke(charSequenceRelease, charSequence2, Integer.valueOf(i))) != null) {
            charSequenceRelease = charSequence3;
        }
        textView.setText(charSequenceRelease);
        int lineCount = textView.getLineCount();
        map.put(Integer.valueOf(i), Integer.valueOf(lineCount));
        return lineCount;
    }

    public static final void LIZJ(int i, TextView textView, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Function1 function1, Function1 function12, Function3 function3) {
        CharSequence charSequence4;
        if (i < 0) {
            Intrinsics.checkNotNull(charSequence);
            function1.invoke(charSequence);
            return;
        }
        if (i < charSequence2.length()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(charSequence2.subSequence(0, i).toString());
            sb.append((Object) charSequence3);
            charSequence2 = StringBuilderCache.release(sb);
            if (function3 != null && (charSequence4 = (CharSequence) function3.invoke(charSequence2, charSequence3, Integer.valueOf(i))) != null) {
                charSequence2 = charSequence4;
            }
        }
        textView.setText(charSequence2);
        CharSequence text = textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        function12.invoke(text);
    }
}
