package X;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790910Uta {
    public final View LIZ;
    public final RecommendListener LIZIZ;
    public final Integer LIZJ;
    public final TextView LIZLLL;
    public final TextView LJ;
    public final ImageView LJFF;
    public final SmartImageView LJI;
    public final ViewGroup LJII;
    public final TextView LJIIIIZZ;
    public final TextView LJIIIZ;
    public final TextView LJIIJ;
    public final TextView LJIIJJI;
    public final TextView LJIIL;
    public final TextView LJIILIIL;
    public Long LJIILJJIL;
    public final HandlerC790880UtX LJIILL;

    public final void LIZ() {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.__res_0x7f060187);
        Integer num = this.LIZJ;
        if (num != null) {
            int iIntValue = num.intValue();
            Context context = this.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = C1184560gp1.LIZIZ(context, R.color.__res_0x7f060187, iIntValue, false);
        }
        this.LIZLLL.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        this.LJ.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        this.LJFF.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
    }

    public final void LIZIZ() {
        if (this.LJIILJJIL == null) {
            return;
        }
        HandlerC790880UtX handlerC790880UtX = this.LJIILL;
        if (handlerC790880UtX != null) {
            QmiHandler.removeMessages2(handlerC790880UtX, 678);
        }
        TextView textView = this.LJIILIIL;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.LJIIIIZZ;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.LJIIIZ;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        TextView textView4 = this.LJIIJ;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        TextView textView5 = this.LJIIJJI;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        TextView textView6 = this.LJIIL;
        if (textView6 != null) {
            textView6.setVisibility(8);
        }
        TextView textView7 = this.LJIILIIL;
        if (textView7 != null) {
            textView7.setText("已结束");
        }
    }

    public C790910Uta(View rootView, RecommendListener listener, Integer num) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = rootView;
        this.LIZIZ = listener;
        this.LIZJ = num;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._0bt_res_0x7f0aabab);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZLLL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._0dk_res_0x7f0aabf4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.kxh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJFF = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.kz_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJI = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.xjs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJII = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.LJIIIIZZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.e9__res_0x7f0a261d);
        this.LJIIIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.e9__res_0x7f0a261e);
        this.LJIIJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.e_b_res_0x7f0a2620);
        this.LJIIJJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.e_c_res_0x7f0a2621);
        this.LJIIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.e_d_res_0x7f0a2622);
        this.LJIILIIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.xjt);
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.0UtX
            public final WeakReference<C790910Uta> r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                Intrinsics.checkNotNullParameter(this, "parents");
                this.r = new WeakReference<>(this);
            }

            public final void LJI(Message msg) {
                String strValueOf;
                String strValueOf2;
                String strValueOf3;
                CharSequence text;
                CharSequence text2;
                TextView textView;
                TextView textView2;
                TextView textView3;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                C790910Uta c790910Uta = this.r.get();
                if (c790910Uta == null) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                Long l = c790910Uta.LJIILJJIL;
                if (l == null) {
                    c790910Uta.LIZIZ();
                    return;
                }
                if (jCurrentTimeMillis >= l.longValue()) {
                    c790910Uta.LIZIZ();
                    return;
                }
                long jLongValue = l.longValue() - jCurrentTimeMillis;
                long j = jLongValue / 3600;
                long j2 = 60;
                long j3 = jLongValue - ((j * j2) * j2);
                long j4 = j3 / j2;
                long j5 = j3 - (j2 * j4);
                if (String.valueOf(j).length() < 2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('0');
                    sb.append(j);
                    strValueOf = StringBuilderCache.release(sb);
                } else {
                    strValueOf = String.valueOf(j);
                }
                if (String.valueOf(j4).length() < 2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('0');
                    sb2.append(j4);
                    strValueOf2 = StringBuilderCache.release(sb2);
                } else {
                    strValueOf2 = String.valueOf(j4);
                }
                if (String.valueOf(j5).length() < 2) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append('0');
                    sb3.append(j5);
                    strValueOf3 = StringBuilderCache.release(sb3);
                } else {
                    strValueOf3 = String.valueOf(j5);
                }
                TextView textView4 = c790910Uta.LJIIIIZZ;
                CharSequence text3 = null;
                if (textView4 != null) {
                    text = textView4.getText();
                } else {
                    text = null;
                }
                if (!TextUtils.equals(text, strValueOf) && (textView3 = c790910Uta.LJIIIIZZ) != null) {
                    textView3.setText(strValueOf);
                }
                TextView textView5 = c790910Uta.LJIIIZ;
                if (textView5 != null) {
                    text2 = textView5.getText();
                } else {
                    text2 = null;
                }
                if (!TextUtils.equals(text2, strValueOf2) && (textView2 = c790910Uta.LJIIIZ) != null) {
                    textView2.setText(strValueOf2);
                }
                TextView textView6 = c790910Uta.LJIIJ;
                if (textView6 != null) {
                    text3 = textView6.getText();
                }
                if (!TextUtils.equals(text3, strValueOf3) && (textView = c790910Uta.LJIIJ) != null) {
                    textView.setText(strValueOf3);
                }
                HandlerC790880UtX handlerC790880UtX = c790910Uta.LJIILL;
                if (handlerC790880UtX != null) {
                    QmiHandler.removeMessages2(handlerC790880UtX, 678);
                }
                HandlerC790880UtX handlerC790880UtX2 = c790910Uta.LJIILL;
                if (handlerC790880UtX2 == null) {
                    return;
                }
                handlerC790880UtX2.sendEmptyMessageDelayed(678, 500L);
            }
        };
        QmiHandler.setName2(transmitHandler, "CommonInfoPresenter_<init>_countdownHandler");
        this.LJIILL = (HandlerC790880UtX) transmitHandler;
    }
}
