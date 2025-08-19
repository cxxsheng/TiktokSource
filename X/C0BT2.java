package X;

import android.text.InputFilter;
import android.text.Spanned;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0BT2, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BT2 implements InputFilter {
    public final int a;

    public C0BT2(int i) {
        this.a = i;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        int length;
        int i5 = this.a;
        if (spanned != null) {
            length = spanned.length();
        } else {
            length = 0;
        }
        int i6 = (i5 - length) + (i4 - i3);
        if (i6 <= 0) {
            return "...";
        }
        CharSequence charSequenceSubSequence = null;
        if (i6 >= i2 - i) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        if (charSequence != null) {
            charSequenceSubSequence = charSequence.subSequence(i, i6 + i);
        }
        sb.append((Object) charSequenceSubSequence);
        sb.append("...");
        return StringBuilderCache.release(sb);
    }
}
