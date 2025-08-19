package X;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m9E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389290m9E extends ClickableSpan {
    public final /* synthetic */ PaymentInfoSettingActivity a;
    public final /* synthetic */ String b;

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C2317371Fga.LJIIJJI.openAdWebUrl(this.a, this.b, "抖音付费点播内容功能使用协议");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        ds.setTypeface(Typeface.DEFAULT);
        ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f060103));
        ds.setUnderlineText(false);
    }

    public C1389290m9E(PaymentInfoSettingActivity paymentInfoSettingActivity, String str) {
        this.a = paymentInfoSettingActivity;
        this.b = str;
    }
}
