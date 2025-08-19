package X;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.applog.GlobalContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchClickLinkConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0YWl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879760YWl {
    public static final CharSequence LIZ(final Context context, CharSequence text, final SearchClickLinkConfig searchClickLinkConfig, final InterfaceC879780YWn interfaceC879780YWn) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (searchClickLinkConfig != null && !TextUtils.isEmpty(searchClickLinkConfig.getTitle()) && !TextUtils.isEmpty(searchClickLinkConfig.getSchema())) {
            String title = searchClickLinkConfig.getTitle();
            Intrinsics.checkNotNull(title);
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) text);
            sb.append(' ');
            sb.append(title);
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, title, 0, false, 6, (Object) null);
            int length = spannableString.length();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannableString);
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0YWm
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    SmartRouter.buildRoute(context, searchClickLinkConfig.getSchema()).open();
                    InterfaceC879780YWn interfaceC879780YWn2 = interfaceC879780YWn;
                    if (interfaceC879780YWn2 != null) {
                        interfaceC879780YWn2.onClick();
                    }
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(GlobalContext.getContext(), R.color.__res_0x7f0611b1));
                    ds.setUnderlineText(false);
                }
            }, iIndexOf$default, length, 34);
            interfaceC879780YWn.onShow();
            return spannableStringBuilder;
        }
        return text;
    }
}
