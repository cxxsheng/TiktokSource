package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0YIY, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YIY {
    public static void LIZ(TextView textView, int i, int i2, final String str, final InterfaceC876020YIb interfaceC876020YIb, final C0YIT c0yit) {
        if (C876010YIa.LIZ() && i > 0 && i <= 30) {
            String string = textView.getText().toString();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append(" T");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
            C2268608nx c2268608nx = new C2268608nx(i, textView.getContext().getString(R.string.__res_0x7f1185d8), 0);
            if (interfaceC876020YIb != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, null);
                final Context context = textView.getContext();
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0YIZ
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View view) {
                        if (NoDoubleClickUtils.isDoubleClick(view)) {
                            return;
                        }
                        interfaceC876020YIb.onClick();
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint textPaint) {
                        textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.reverse_icPrimary));
                        textPaint.setUnderlineText(false);
                    }
                }, 0, string.length(), 33);
            }
            int length = string.length() + 1;
            int length2 = string.length() + 2;
            spannableStringBuilder.setSpan(c2268608nx, length, length2, 33);
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0YS2
                @Override // android.text.style.ClickableSpan
                public final void onClick(View view) {
                    if (NoDoubleClickUtils.isDoubleClick(view)) {
                        return;
                    }
                    InterfaceC876020YIb interfaceC876020YIb2 = c0yit;
                    if (interfaceC876020YIb2 != null) {
                        interfaceC876020YIb2.onClick();
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_star_board", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotsearch.utils.TagFlavorUtil", "com.ss.android.ugc.aweme.hotsearch.utils.TagFlavorUtil$2", "onClick", "(Landroid/view/View;)V", "0");
                    String cache = SharePrefCache.inst().getBillboardStarScheme().getCache();
                    if (TextUtils.isEmpty(cache)) {
                        return;
                    }
                    C2249061Cth.LIZLLL();
                    C2249061Cth.LJFF.LJIIIZ(cache);
                }
            }, length, length2, 33);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            float textSize = textView.getTextSize();
            int size = c2268608nx.getSize(textView.getPaint(), spannableStringBuilder, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), textView.getPaint().getFontMetricsInt());
            textView.getPaint().setTextSize(textSize);
            textView.setText(C2199508co.LIZ(spannableStringBuilder, textView.getPaint(), textView.getMaxWidth(), textView.getMaxLines(), 1, size));
            textView.requestLayout();
        }
    }
}
