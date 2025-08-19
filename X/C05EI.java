package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05EI, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05EI {
    public static final CharSequence LIZ(Integer num, CharSequence charSequence, Context activity) {
        SpannableString spannableString;
        Intrinsics.checkNotNullParameter(activity, "activity");
        CharSequence charSequence2 = charSequence;
        if (num != null) {
            Drawable drawable = activity.getResources().getDrawable(num.intValue());
            if (charSequence != null && charSequence.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("  ");
                sb.append((Object) charSequence);
                spannableString = new SpannableString(StringBuilderCache.release(sb));
            } else {
                spannableString = new SpannableString(" ");
            }
            drawable.setBounds(0, 0, (int) UIUtils.sp2px(activity, 24.0f), (int) UIUtils.sp2px(activity, 24.0f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ImageSpan(drawable), 0, 1, 33);
            charSequence2 = spannableString;
        }
        return charSequence2;
    }
}
