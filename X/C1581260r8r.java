package X;

import android.text.SpannableString;
import android.widget.TextView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581260r8r extends AbstractC1581250r8q<C1581120r8d> {
    @Override // X.AbstractC1581250r8q
    public final void LJII(final C1581240r8p holder, AbstractViewOnClickListenerC1579690r6K abstractViewOnClickListenerC1579690r6K) {
        C1581120r8d item = (C1581120r8d) abstractViewOnClickListenerC1579690r6K;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ImageModel imageModel = item.k;
        String nickName = item.j;
        C1586890rHw renderText = item.l;
        holder.getClass();
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(renderText, "renderText");
        TextView textView = holder.b;
        if (textView != null) {
            textView.setText(nickName);
        }
        holder.h2(imageModel, nickName);
        TextView textView2 = holder.c;
        if (textView2 != null) {
            textView2.setBackgroundResource(0);
        }
        TextView textView3 = holder.c;
        if (textView3 != null) {
            textView3.setPadding(C1621630sBy.LIZJ(0.0f), C1621630sBy.LIZJ(0.0f), C1621630sBy.LIZJ(0.0f), C1621630sBy.LIZJ(0.0f));
        }
        TextView textView4 = holder.c;
        if (textView4 != null) {
            textView4.setTextSize(1, 14.0f);
        }
        C1589500rM9.LIZJ(renderText, new InterfaceC1589520rMB() { // from class: X.0r8s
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
                TextView textView5 = holder.c;
                if (textView5 != null) {
                    textView5.setText(rendResult.LIZ);
                }
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(info, "info");
                TextView textView5 = holder.c;
                if (textView5 != null) {
                    textView5.setText(spannable);
                }
            }
        }, null, false, 28);
    }
}
