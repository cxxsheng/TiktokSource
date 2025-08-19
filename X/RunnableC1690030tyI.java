package X;

import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentCardPresenterV2;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0tyI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1690030tyI implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FeedPaymentCardPresenterV2 a;

    public RunnableC1690030tyI(FeedPaymentCardPresenterV2 feedPaymentCardPresenterV2) {
        this.a = feedPaymentCardPresenterV2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        View view = this.a.G;
        if (view != null && view.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ALog.i("PaymentCardV2", "skip checkCardWidthWithScreen for rootView cuz not visible");
            return;
        }
        float f = 275;
        float f2 = 72;
        if (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) >= ((Number) this.a.u1.getValue()).intValue()) {
            int iIntValue = ((Number) this.a.u1.getValue()).intValue() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            View view2 = this.a.G;
            if (view2 != null) {
                LayoutParamExtensionsKt.setLayoutWidth(view2, iIntValue);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rootView width exceeds standard, set width to maxWidth=");
            sb.append(iIntValue);
            sb.append("px,");
            sb.append(DuxUnitExtensionKt.LIZLLL(this.a.getQContext().context(), iIntValue * 1.0f));
            sb.append("dp");
            ALog.i("PaymentCardV2", StringBuilderCache.release(sb));
            return;
        }
        View view3 = this.a.G;
        if (view3 != null) {
            LayoutParamExtensionsKt.setLayoutWidth(view3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        ALog.i("PaymentCardV2", "rootView width setto normal 275dp");
    }
}
