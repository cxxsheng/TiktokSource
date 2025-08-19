package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.08WG, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08WG {
    public C08WG(Context ctx, ViewGroup container, String str, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(container, "container");
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
            container.addView(LayoutInflater.from(ctx).inflate(R.layout.__res_0x7f0d1dd1, (ViewGroup) null));
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id._24v_res_0x7f0abce7);
            textView.setShadowLayer(4.0f, 0.0f, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(ctx.getResources(), R.color.__res_0x7f06109a));
            if (z) {
                i = R.style.font_size_24;
            } else {
                i = R.style.font_size_34;
            }
            TextViewCompat.setTextAppearance(textView, i);
            textView.setText(str);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.ofu);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.invalidate();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.requestLayout();
            container.setVisibility(0);
            return;
        }
        container.setVisibility(8);
    }
}
