package X;

import android.text.SpannableString;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.android.live.base.model.ImageModel;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r8o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581230r8o extends AbstractC1581250r8q<C1581130r8e> {
    @Override // X.AbstractC1581250r8q
    public final void LJII(C1581240r8p holder, AbstractViewOnClickListenerC1579690r6K abstractViewOnClickListenerC1579690r6K) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        C1581130r8e item = (C1581130r8e) abstractViewOnClickListenerC1579690r6K;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ImageModel imageModel = item.k;
        String str = item.i;
        String nickName = item.j;
        C1586890rHw renderText = item.l;
        boolean z = item.b;
        holder.getClass();
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(renderText, "renderText");
        TextView textView = holder.b;
        if (textView != null) {
            textView.setText(nickName);
        }
        holder.h2(imageModel, nickName);
        if (C1585130rF6.LIZIZ(str)) {
            TextView textView2 = holder.c;
            if (textView2 != null && (layoutParams2 = textView2.getLayoutParams()) != null) {
                layoutParams2.height = C1621630sBy.LIZJ(46.0f);
            }
        } else {
            TextView textView3 = holder.c;
            if (textView3 != null && (layoutParams = textView3.getLayoutParams()) != null) {
                layoutParams.height = -2;
            }
        }
        SpannableString spannableStringLIZLLL = C1589500rM9.LIZLLL(renderText, null);
        if (C1585130rF6.LIZIZ(spannableStringLIZLLL.toString())) {
            TextView textView4 = holder.c;
            if (textView4 != null) {
                textView4.setBackgroundResource(0);
            }
            TextView textView5 = holder.c;
            if (textView5 != null) {
                textView5.setPadding(C1621630sBy.LIZJ(5.0f), C1621630sBy.LIZJ(5.0f), C1621630sBy.LIZJ(5.0f), C1621630sBy.LIZJ(5.0f));
            }
            TextView textView6 = holder.c;
            if (textView6 != null) {
                textView6.setTextSize(1, 34.0f);
            }
            TextView textView7 = holder.c;
            if (textView7 != null) {
                Intrinsics.checkNotNull(spannableStringLIZLLL, "null cannot be cast to non-null type android.text.SpannableString");
                C1585130rF6.LJFF(spannableStringLIZLLL, C1581240r8p.e);
                textView7.setText(spannableStringLIZLLL);
                return;
            }
            return;
        }
        if (z) {
            TextView textView8 = holder.c;
            if (textView8 != null) {
                textView8.setBackgroundResource(R.drawable.__res_0x7f086660);
            }
        } else {
            TextView textView9 = holder.c;
            if (textView9 != null) {
                textView9.setBackgroundResource(R.drawable.__res_0x7f08665f);
            }
        }
        TextView textView10 = holder.c;
        if (textView10 != null) {
            textView10.setPadding(C1621630sBy.LIZJ(8.0f), C1621630sBy.LIZJ(4.0f), C1621630sBy.LIZJ(8.0f), C1621630sBy.LIZJ(4.0f));
        }
        TextView textView11 = holder.c;
        if (textView11 != null) {
            textView11.setTextSize(1, 14.0f);
        }
        TextView textView12 = holder.c;
        if (textView12 == null) {
            return;
        }
        Intrinsics.checkNotNull(spannableStringLIZLLL, "null cannot be cast to non-null type android.text.SpannableString");
        C1585130rF6.LJFF(spannableStringLIZLLL, C1581240r8p.f);
        if (holder.d != null) {
            Object[] spans = spannableStringLIZLLL.getSpans(0, spannableStringLIZLLL.length(), C1586850rHs.class);
            Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
            for (Object obj : spans) {
                ((C1218330hhU) obj).b = holder.d;
            }
        }
        textView12.setText(spannableStringLIZLLL);
    }
}
