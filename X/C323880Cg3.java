package X;

import android.content.Context;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ec.core.utils.UICountDown;
import com.bytedance.android.shopping.anchorv4.bottom.BottomTipMeta;
import com.bytedance.android.shopping.anchorv4.bottom.widget.CenteredTextWithOneIconElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.LynxCardView;
import com.ss.android.ugc.aweme.R;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Cg3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323880Cg3 implements SecKillCountDownTimer.CountDownTimerListener {
    public final LinearLayout a;
    public BottomTipMeta b;
    public final CenteredTextWithOneIconElementView c;
    public final LynxCardView d;

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onFinish() {
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onStart() {
    }

    public C323880Cg3(LinearLayout llTips) {
        Intrinsics.checkNotNullParameter(llTips, "llTips");
        this.a = llTips;
        this.c = (CenteredTextWithOneIconElementView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(llTips, R.id.arx);
        this.d = (LynxCardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(llTips, R.id.ars);
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        String countDownTemplate;
        UICountDown.Companion companion = UICountDown.Companion;
        Context context = this.c.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UICountDown countDown = companion.getCountDown(context, j, false);
        BottomTipMeta bottomTipMeta = this.b;
        if (bottomTipMeta != null && (countDownTemplate = bottomTipMeta.getCountDownTemplate()) != null && StringsKt__StringsKt.contains$default((CharSequence) countDownTemplate, (CharSequence) "%s", false, 2, (Object) null)) {
            String str = String.format(countDownTemplate, Arrays.copyOf(new Object[]{countDown.getDetailString()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            this.c.LIZIZ(str);
        }
    }
}
