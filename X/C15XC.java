package X;

import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.player.PoiPlayer;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15XC, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15XC extends C15XK {
    public final View b;
    public final RelativeLayout c;
    public final PoiPlayer d;

    @Override // X.C15XK
    public final void i2() {
        C15XH c15xh = this.a;
        if (c15xh != null) {
            c15xh.release();
        }
    }

    @Override // X.C15XK
    public final void onCreate() {
        C15XH c15xh = this.a;
        if (c15xh != null) {
            View viewCreateView = c15xh.createView(this.c);
            if (viewCreateView != null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams.addRule(12);
                this.c.addView(viewCreateView, layoutParams);
            }
            c15xh.LJI();
        }
        this.b.setBackground(DrawableDslKt.shapeDrawable(new ALambdaS919S0100000_35(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57000000"), 0}, 156)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15XC(View itemView, C15XN c15xn) {
        super(itemView, c15xn);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tyq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tyf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tye);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (PoiPlayer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    @Override // X.C15XK
    public final void h2(int i, C15X9 playItem, int i2, String str, JsonObject jsonObject, JsonObject jsonObject2) {
        Intrinsics.checkNotNullParameter(playItem, "playItem");
        this.d.LJIIIZ(i, playItem, i2, jsonObject);
        C15XH c15xh = this.a;
        if (c15xh != null) {
            c15xh.LJFF();
            c15xh.LIZLLL(jsonObject);
            c15xh.LJII(jsonObject2);
            c15xh.LIZIZ(playItem);
        }
    }
}
