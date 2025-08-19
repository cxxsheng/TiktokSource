package X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.utils.ColorUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.058b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13450058b extends RecyclerView.ViewHolder {
    public final DuxTextView a;
    public final LottieAnimationView b;
    public final DuxTextView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13450058b(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0ax_res_0x7f0aab87);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.epj);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1ws_res_0x7f0ab557);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    public final void h2(Context context, String str) {
        this.c.setVisibility(8);
        this.b.setVisibility(0);
        this.a.setText(str);
        if (context != null) {
            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
            LottieAnimationView lvPlayingView = this.b;
            Intrinsics.checkNotNullExpressionValue(lvPlayingView, "lvPlayingView");
            ColorUtilsKt.LIZ(lvPlayingView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        }
        this.b.playAnimation();
        this.b.setRepeatCount(-1);
        this.itemView.setBackgroundResource(R.drawable.__res_0x7f080a90);
    }

    public final void i2(int i, Context context, String str) {
        this.b.cancelAnimation();
        this.b.setProgress(0.0f);
        this.b.setVisibility(8);
        this.c.setVisibility(0);
        DuxTextView duxTextView = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('.');
        duxTextView.setText(StringBuilderCache.release(sb));
        this.a.setText(str);
        if (context != null) {
            this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextSecondary));
            this.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextSecondary));
        }
        this.itemView.setBackgroundResource(R.drawable.__res_0x7f080a8f);
    }
}
