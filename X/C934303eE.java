package X;

import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.03eE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C934303eE {
    public static final String LIZIZ(long j) {
        if (j <= 9) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(j);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(j);
    }

    public static final void LIZ(DuxTextView duxTextView, String str) {
        if (str != null && str.length() > 0) {
            duxTextView.setText(str);
            duxTextView.setVisibility(0);
        } else {
            duxTextView.setVisibility(8);
        }
    }
}
