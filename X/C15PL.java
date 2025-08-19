package X;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15PL, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15PL {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(StatTagItem tagItem, StatTagItem checkedTagItem) {
        Intrinsics.checkNotNullParameter(tagItem, "tagItem");
        Intrinsics.checkNotNullParameter(checkedTagItem, "checkedTagItem");
        if (tagItem.getId() == checkedTagItem.getId() && tagItem.isStat() == checkedTagItem.isStat()) {
            return true;
        }
        return false;
    }

    public static TextView LIZ(Context context, StatTagItem tagItem, StatTagItem checkedTagItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tagItem, "tagItem");
        Intrinsics.checkNotNullParameter(checkedTagItem, "checkedTagItem");
        TextView textView = new TextView(context);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(((ScreenUtils.getScreenWidth(context) - (C326420Ck9.LIZ(12.0d) * 2)) - (C326420Ck9.LIZ(4.0d) * 6)) / 3, -2);
        int iLIZ = C326420Ck9.LIZ(4.0d);
        marginLayoutParams.setMargins(iLIZ, iLIZ, iLIZ, iLIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
        int iLIZ2 = C326420Ck9.LIZ(6.0d);
        int iLIZ3 = C326420Ck9.LIZ(0.0d);
        textView.setGravity(17);
        textView.setPadding(iLIZ3, iLIZ2, iLIZ3, iLIZ2);
        textView.setTextSize(1, 12.0f);
        LIZLLL(textView, tagItem, checkedTagItem);
        return textView;
    }

    public static TextView LIZIZ(Context context, StatTagItem tagItem, StatTagItem checkedTagItem) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tagItem, "tagItem");
        Intrinsics.checkNotNullParameter(checkedTagItem, "checkedTagItem");
        TextView textView = new TextView(context);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((ScreenUtils.getScreenWidth(context) - (C326420Ck9.LIZ(4.0d) * 8)) / 3, ExtensionsKt.getDp(32));
        int iLIZ = C326420Ck9.LIZ(4.0d);
        marginLayoutParams.setMargins(iLIZ, iLIZ, iLIZ, iLIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
        textView.setGravity(17);
        textView.setTextSize(1, 12.0f);
        if (LIZJ(tagItem, checkedTagItem)) {
            textView.setText(tagItem.getName());
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context2 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView.setTextColor(companion.getColor(context2, R.color.__res_0x7f06199c));
            textView.setBackgroundResource(R.drawable.__res_0x7f0818f5);
        } else if (!tagItem.isStat()) {
            String name = tagItem.getName();
            int length = name.length();
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    if (Intrinsics.areEqual(String.valueOf(name.charAt(i2)), " ")) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            SpannableString spannableString = new SpannableString(tagItem.getName());
            textView.setBackgroundResource(R.drawable.__res_0x7f0818f6);
            if (tagItem.getSentiment() <= 0) {
                i = R.style.__res_0x7f1206c3;
            } else {
                i = R.style.__res_0x7f1206c1;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new TextAppearanceSpan(textView.getContext(), i), 0, i2, 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new TextAppearanceSpan(textView.getContext(), R.style.__res_0x7f1206c2), i2, tagItem.getName().length(), 33);
            textView.setText(spannableString, TextView.BufferType.SPANNABLE);
            return textView;
        }
        return textView;
    }

    public static void LIZLLL(TextView view, StatTagItem tagItem, StatTagItem checkedTagItem) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(tagItem, "tagItem");
        Intrinsics.checkNotNullParameter(checkedTagItem, "checkedTagItem");
        if (LIZJ(tagItem, checkedTagItem)) {
            view.setText(tagItem.getName());
            view.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getResources(), R.color.__res_0x7f06199c));
            view.setBackgroundResource(R.drawable.__res_0x7f081938);
            return;
        }
        if (!tagItem.isStat() && tagItem.getSentiment() > 0) {
            String name = tagItem.getName();
            int length = name.length();
            int i = 0;
            while (true) {
                if (i < length) {
                    if (Intrinsics.areEqual(String.valueOf(name.charAt(i)), " ")) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            SpannableString spannableString = new SpannableString(tagItem.getName());
            view.setBackgroundResource(R.drawable.__res_0x7f081939);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new TextAppearanceSpan(view.getContext(), R.style.__res_0x7f1206c1), 0, i, 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new TextAppearanceSpan(view.getContext(), R.style.__res_0x7f1206c2), i, tagItem.getName().length(), 33);
            view.setText(spannableString, TextView.BufferType.SPANNABLE);
            return;
        }
        view.setText(tagItem.getName());
        view.setBackgroundResource(R.drawable.__res_0x7f081939);
        view.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getResources(), R.color.__res_0x7f06083e));
    }
}
