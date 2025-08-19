package X;

import android.text.InputFilter;
import android.text.Spanned;
import com.GlobalProxyLancet;

/* renamed from: X.0Bvc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308050Bvc implements InputFilter {
    public static final C308050Bvc a = new C308050Bvc();

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[\\u2600-\\u27FF\\uD83C\\uDC00-\\uD83E\\uDDFF]", 66).matcher(charSequence).find()) {
            return "";
        }
        return null;
    }
}
