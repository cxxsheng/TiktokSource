package X;

import android.widget.TextView;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0MYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574520MYl {
    @JvmStatic
    public static final void LIZ(TextView textView, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (!StringsKt__StringsKt.isBlank(charSequence)) {
            charSequence = EmojiViewHelper.LJIIIZ(textView.getContext(), charSequence, textView.getLineHeight(), "CommonEmojiUtils.setTextSupportEmoji", "other");
        }
        textView.setText(charSequence);
    }
}
