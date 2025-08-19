package X;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.AttributeBody;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WgJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C833640WgJ {
    public static final void LIZ(DmtTextView textView, AttributeBody attributeBody, int i) {
        String title;
        String value;
        String title2;
        Intrinsics.checkNotNullParameter(textView, "textView");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String value2 = null;
        if (attributeBody != null) {
            title = attributeBody.getTitle();
        } else {
            title = null;
        }
        if (!TextUtils.isEmpty(title)) {
            if (attributeBody != null) {
                title2 = attributeBody.getTitle();
            } else {
                title2 = null;
            }
            spannableStringBuilder.append((CharSequence) title2).setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextPrimary)), 0, spannableStringBuilder.length(), 33);
        }
        if (attributeBody != null) {
            value = attributeBody.getValue();
        } else {
            value = null;
        }
        if (!TextUtils.isEmpty(value)) {
            int length = spannableStringBuilder.length();
            SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) "  ");
            if (attributeBody != null) {
                value2 = attributeBody.getValue();
            }
            spannableStringBuilderAppend.append((CharSequence) value2).setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), i)), length, spannableStringBuilder.length(), 33);
        }
        if (TextUtils.isEmpty(spannableStringBuilder)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(spannableStringBuilder);
        }
    }
}
