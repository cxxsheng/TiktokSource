package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.CommonText;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.UserInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YMg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877110YMg implements C0YK6 {
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final int LIZJ;

    @Override // X.C0YK6
    public final View getContainerView() {
        return LIZJ();
    }

    public final View LIZJ() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @Override // X.C0YK6
    public final boolean LIZ(ProductRecommendInfo recommendInfo) {
        Intrinsics.checkNotNullParameter(recommendInfo, "recommendInfo");
        if (recommendInfo.getUserInfo() != null) {
            return true;
        }
        return false;
    }

    public C877110YMg(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(container, 158));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 282));
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZJ().getContext(), R.color.__res_0x7f060156);
    }

    @Override // X.C0YK6
    public final void LIZIZ(ProductRecommendInfo recommendInfo, int i) {
        CommonText text;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(recommendInfo, "recommendInfo");
        UserInfo userInfo = recommendInfo.getUserInfo();
        if (userInfo != null && (text = userInfo.getText()) != null && text.getText() != null) {
            LIZJ().setVisibility(0);
            Object value = this.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((TextView) value).setText(text.getText());
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(text.getTextColor());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.rec2.use59", "bireb4te", "java/lang/Exception", ProfileManager.VERSION);
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = this.LIZJ;
            }
            Object value2 = this.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((TextView) value2).setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            return;
        }
        LIZJ().setVisibility(8);
    }
}
