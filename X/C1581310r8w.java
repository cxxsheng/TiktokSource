package X;

import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r8w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581310r8w extends C0XF0<ViewOnClickListenerC1581600r9P, C1367105Go> {
    public final C1588990rLK b;

    public C1581310r8w(C1588990rLK config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.b = config;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d23, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        C1367105Go c1367105Go = new C1367105Go(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1588990rLK textConfig = this.b;
        Intrinsics.checkNotNullParameter(textConfig, "textConfig");
        c1367105Go.b.setTextSize(0, textConfig.LIZ);
        return c1367105Go;
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, ViewOnClickListenerC1581600r9P viewOnClickListenerC1581600r9P) {
        final C1367105Go holder = (C1367105Go) viewHolder;
        ViewOnClickListenerC1581600r9P item = viewOnClickListenerC1581600r9P;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getClass();
        holder.c = item;
        holder.d = item;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(holder.b, item);
        holder.b.setPadding(C1621630sBy.LIZJ(6.0f), C1621630sBy.LIZJ(5.0f), C1621630sBy.LIZJ(6.0f), C1621630sBy.LIZJ(5.0f));
        UtilityKotlinExtentionsKt.LJIL(holder.a);
        ImageLoader.LJFF(holder.a, item.d);
        final TextView textView = holder.b;
        C1589500rM9.LIZJ(item.c, new InterfaceC1589520rMB() { // from class: X.0r8v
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
                TextView textView2 = textView;
                SpannableString spannableString = rendResult.LIZ;
                C1367105Go c1367105Go = holder;
                Object[] spans = spannableString.getSpans(0, spannableString.length(), C1586850rHs.class);
                Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
                for (Object obj : spans) {
                    ((C1218330hhU) obj).b = c1367105Go.d;
                }
                textView2.setText(spannableString);
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(info, "info");
                TextView textView2 = textView;
                C1367105Go c1367105Go = holder;
                Object[] spans = spannable.getSpans(0, spannable.length(), C1586850rHs.class);
                Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
                for (Object obj : spans) {
                    ((C1218330hhU) obj).b = c1367105Go.d;
                }
                textView2.setText(spannable);
            }
        }, null, false, 28);
        holder.b.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08665f));
    }
}
