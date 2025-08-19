package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xe9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831300xe9 implements InterfaceC1828380xZR {
    public final MeasureLinearLayout LIZ;
    public FadeImageView LIZIZ;
    public FadeImageView LIZJ;
    public EditText LIZLLL;
    public LinearLayout LJ;
    public FadeImageView LJFF;
    public FadeImageView LJI;

    @Override // X.InterfaceC1828380xZR
    public final MeasureLinearLayout LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1828380xZR
    public final ImageView LJ() {
        return this.LJI;
    }

    @Override // X.InterfaceC1828380xZR
    public final ImageView LIZIZ() {
        FadeImageView fadeImageView = this.LIZJ;
        if (fadeImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendIv");
            return null;
        }
        return fadeImageView;
    }

    @Override // X.InterfaceC1828380xZR
    public final ViewGroup LIZJ() {
        LinearLayout linearLayout = this.LJ;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelContainer");
            return null;
        }
        return linearLayout;
    }

    @Override // X.InterfaceC1828380xZR
    public final EditText LIZLLL() {
        EditText editText = this.LIZLLL;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
            return null;
        }
        return editText;
    }

    public final FadeImageView LJFF() {
        FadeImageView fadeImageView = this.LIZIZ;
        if (fadeImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emojiView");
            return null;
        }
        return fadeImageView;
    }

    public C1831300xe9(MeasureLinearLayout rootLayout) {
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        this.LIZ = rootLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.lxv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (FadeImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.lx3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJ = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.isy);
        EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNull(editText);
        C1743950vNG.LIZ(editText);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "apply(...)");
        this.LIZLLL = editText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.lyg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LIZJ = (FadeImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.LJFF = (FadeImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.lxu);
        this.LJI = (FadeImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.f6w);
        FadeImageView fadeImageView = this.LIZJ;
        if (fadeImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendIv");
            fadeImageView = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114952));
        sb.append(',');
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(fadeImageView, StringBuilderCache.release(sb));
    }
}
