package X;

import android.graphics.Paint;
import android.os.Build;
import android.text.style.LineHeightSpan;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.047C, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C047C {
    public static final /* synthetic */ int LIZ = 0;

    public static LineHeightSpan LIZ(final int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            return new LineHeightSpan.Standard(i);
        }
        return new LineHeightSpan(i) { // from class: X.047B
            public final int a;

            {
                this.a = i;
                if (i > 0) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Height: %d must be positive");
                sb.append(i);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }

            @Override // android.text.style.LineHeightSpan
            public final void chooseHeight(CharSequence text, int i2, int i3, int i4, int i5, Paint.FontMetricsInt fm) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(fm, "fm");
                int i6 = fm.descent;
                int i7 = i6 - fm.ascent;
                if (i7 <= 0) {
                    return;
                }
                int iRound = Math.round(i6 * ((this.a * 1.0f) / i7));
                fm.descent = iRound;
                fm.ascent = iRound - this.a;
            }
        };
    }
}
