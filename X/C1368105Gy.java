package X;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.ToastUtil;

/* renamed from: X.05Gy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1368105Gy implements InputFilter {
    public final int a;
    public final String b;

    public C1368105Gy(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        int length = this.a - (spanned.length() - (i4 - i3));
        if (length <= 0) {
            if (!TextUtils.isEmpty(charSequence)) {
                ToastUtil.centerToast(this.b);
            }
            return "";
        }
        if (length >= i2 - i) {
            return null;
        }
        int i5 = length + i;
        if (Character.isHighSurrogate(charSequence.charAt(i5 - 1)) && i5 - 1 == i) {
            ToastUtil.centerToast(this.b);
            return "";
        }
        ToastUtil.centerToast(this.b);
        return charSequence.subSequence(i, i5);
    }
}
