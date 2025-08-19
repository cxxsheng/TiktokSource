package X;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextPaint;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.04Dh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1103804Dh {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZIZ(long j) {
        long j2 = 0;
        if (j >= 0) {
            j2 = j / 1000;
        }
        long j3 = 60;
        return new Pair(Integer.valueOf((int) (j2 / j3)), Integer.valueOf((int) (j2 % j3)));
    }

    public static String LIZJ(long j) {
        Pair pairLIZIZ = LIZIZ(j);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((Number) pairLIZIZ.getFirst()).intValue());
        sb.append((char) 20998);
        sb.append(((Number) pairLIZIZ.getSecond()).intValue());
        sb.append((char) 31186);
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(long j) {
        Pair pairLIZIZ = LIZIZ(j);
        StringBuilder sb = StringBuilderCache.get();
        String str = String.format("%02d", Arrays.copyOf(new Object[]{pairLIZIZ.getFirst()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        sb.append(':');
        String str2 = String.format("%02d", Arrays.copyOf(new Object[]{pairLIZIZ.getSecond()}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(Context context, String str, Float f, int i) {
        float fFloatValue;
        if (context != null && !TextUtils.isEmpty(str)) {
            TextPaint textPaint = new TextPaint();
            Rect rect = new Rect();
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 15.0f;
            }
            textPaint.setTextSize(fFloatValue);
            Intrinsics.checkNotNull(str);
            int i2 = 0;
            textPaint.getTextBounds(str, 0, str.length(), rect);
            int iCeil = ((int) Math.ceil((str.length() * i) / (rect.left + rect.width()))) - 3;
            if (iCeil >= 0) {
                i2 = iCeil;
            }
            if (str.length() >= i2) {
                return StringsKt__StringsKt.replaceRange((CharSequence) str, i2, str.length(), (CharSequence) "...").toString();
            }
            return str;
        }
        return str;
    }
}
