package X;

import android.app.Activity;
import android.app.Application;
import android.text.InputFilter;
import android.text.Spanned;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TKA, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TKA implements InputFilter {
    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        int length;
        if (spanned != null) {
            length = spanned.length();
        } else {
            length = 0;
        }
        int i5 = 30 - (length - (i4 - i3));
        Activity currentActivity = ApplicationHolder.getCurrentActivity();
        if (currentActivity != null && i5 < i2 - i) {
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            String string = currentActivity.getString(R.string.__res_0x7f112c3a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{30}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            CreativeStyleToastFactory.LIZLLL(applicationLIZIZ, str, CreativeStyleToastFactory.ToastScene.PUBLISH);
        }
        if (i5 <= 0) {
            return "";
        }
        if (i5 >= i2 - i) {
            return null;
        }
        int i6 = i5 + i;
        Intrinsics.checkNotNull(charSequence);
        int i7 = i6 - 1;
        if (Character.isHighSurrogate(charSequence.charAt(i7))) {
            if (i7 == i) {
                return "";
            }
            i6 = i7;
        }
        return charSequence.subSequence(i, i6);
    }
}
