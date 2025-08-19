package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM;
import com.ss.android.ugc.aweme.qrcode.experiments.QrCodeConfigExperiments;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LXZ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LXZ extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public C548690LXc c;
    public boolean d;

    private final TextView getTvDesc() {
        return (TextView) this.b.getValue();
    }

    public final ChangeQRStyleFragmentVM getVm() {
        return (ChangeQRStyleFragmentVM) this.a.getValue();
    }

    public final void LIZ(boolean z) {
        CharSequence text;
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateContentDescription, ");
        sb.append(z);
        RelationLog.i("qr_log", StringBuilderCache.release(sb));
        String str = "";
        if (z) {
            TextView tvDesc = getTvDesc();
            if (tvDesc != null && (text = tvDesc.getText()) != null && (string = text.toString()) != null) {
                str = string;
            }
            C0LXP.LIZIZ(this, str);
            setImportantForAccessibility(1);
            return;
        }
        setContentDescription("");
        setImportantForAccessibility(2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.aig.ui.QRStyleCreateItemView", "com_ss_android_ugc_aweme_qrcode_aigc_ui_QRStyleCreateItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0LXZ(Context context) {
        TextView textView;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 671));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 670));
        View.inflate(context, R.layout.__res_0x7f0d2c36, this);
        String strLIZJ = QrCodeConfigExperiments.LIZ().LIZJ();
        if (strLIZJ != null && strLIZJ.length() > 0 && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._12g_res_0x7f0ab63b)) != null) {
            textView.setText(strLIZJ);
        }
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS486S0200000_13(this, context, 123));
        LIZ(true);
    }
}
