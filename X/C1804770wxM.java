package X;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0wxM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1804770wxM {
    public final C1804840wxT LIZ;
    public final C1804840wxT LIZIZ;

    public static SpannableString LIZ(TextView textView, C1804790wxO c1804790wxO) {
        final String str = c1804790wxO.LIZ;
        SpannableString spannableString = new SpannableString(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) c1804790wxO.LIZIZ), 0, str.length(), 33);
        final int i = c1804790wxO.LIZJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(i), 0, str.length(), 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(0), 0, str.length(), 33);
        final InterfaceC1804850wxU interfaceC1804850wxU = c1804790wxO.LIZLLL;
        if (interfaceC1804850wxU != null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan(str, i) { // from class: X.0I2u
                public final /* synthetic */ int b;

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setColor(this.b);
                    textPaint.setUnderlineText(false);
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View view) {
                    C464380I2v c464380I2v = (C464380I2v) this.a;
                    c464380I2v.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C439840H6l.LIZ.LIZ());
                    sb.append("?phoneBrand=");
                    sb.append(C439850H6m.LIZLLL());
                    sb.append("&aid=");
                    sb.append(c464380I2v.LIZ.getAppId());
                    ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).jumpToWebView(c464380I2v.LIZIZ, StringBuilderCache.release(sb), ResUtils.getString(R.string.bdpapp_m_shortcut_tutorial), false);
                    C05I6 c05i6 = c464380I2v.LIZJ;
                    if (c05i6 != null) {
                        c05i6.onClickEvent(0);
                    }
                }

                {
                    this.b = i;
                }
            }, 0, str.length(), 33);
        }
        return spannableString;
    }

    public C1804770wxM(C1804840wxT c1804840wxT, C1804830wxS c1804830wxS, Context context, C1804840wxT c1804840wxT2, C1804840wxT c1804840wxT3) {
        this.LIZ = c1804840wxT2;
        this.LIZIZ = c1804840wxT3;
    }
}
