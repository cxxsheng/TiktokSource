package X;

import android.text.SpannableString;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581220r8n extends AbstractC1581250r8q<C1580350r7O> {
    @Override // X.AbstractC1581250r8q
    public final void LJII(final C1581240r8p holder, AbstractViewOnClickListenerC1579690r6K abstractViewOnClickListenerC1579690r6K) {
        ViewGroup.LayoutParams layoutParams;
        C1580350r7O item = (C1580350r7O) abstractViewOnClickListenerC1579690r6K;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ImageModel imageModel = item.l;
        String nickName = item.f3448m;
        C1586890rHw renderText = item.k;
        holder.getClass();
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(renderText, "renderText");
        TextView textView = holder.b;
        if (textView != null) {
            textView.setText(nickName);
        }
        holder.h2(imageModel, nickName);
        TextView textView2 = holder.c;
        if (textView2 != null && (layoutParams = textView2.getLayoutParams()) != null) {
            layoutParams.height = C1621630sBy.LIZJ(46.0f);
        }
        TextView textView3 = holder.c;
        if (textView3 != null) {
            textView3.setBackgroundResource(0);
        }
        TextView textView4 = holder.c;
        if (textView4 != null) {
            textView4.setPadding(C1621630sBy.LIZJ(5.0f), C1621630sBy.LIZJ(5.0f), C1621630sBy.LIZJ(5.0f), C1621630sBy.LIZJ(5.0f));
        }
        TextView textView5 = holder.c;
        if (textView5 != null) {
            textView5.setTextSize(1, 34.0f);
        }
        C1589500rM9.LIZJ(renderText, new InterfaceC1589520rMB() { // from class: X.0r8t
            @Override // X.InterfaceC1589520rMB
            public final void LIZ(IImageModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZIZ(C1592980rRl rendResult) {
                Intrinsics.checkNotNullParameter(rendResult, "rendResult");
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZLLL(C1592980rRl rendResult) {
                Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                TextView textView6 = holder.c;
                if (textView6 != null) {
                    textView6.setText(rendResult.LIZ);
                }
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(info, "info");
                TextView textView6 = holder.c;
                if (textView6 != null) {
                    textView6.setText(spannable);
                }
            }
        }, null, false, 28);
    }
}
