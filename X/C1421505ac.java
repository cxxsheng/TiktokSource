package X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05ac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1421505ac extends RecyclerView.ViewHolder {
    public InterfaceC1421005aX a;
    public final SmartImageView b;
    public final DuxImageView c;
    public final DuxImageView d;
    public final FrameLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1421505ac(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_j_res_0x7f0a2055);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_k_res_0x7f0a2056);
        this.c = duxImageView;
        this.d = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_l_res_0x7f0a2057);
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lhi);
        if (duxImageView != null) {
            duxImageView.setImageResource(R.drawable.__res_0x7f082ecd);
            duxImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            DrawableCompat.setTint(duxImageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxImageView.getContext(), R.color.ConstTextInverse));
            ViewExtensionFunctionsKt.setMargin(duxImageView, C1214150hak.LIZIZ(duxImageView), DuxUnitExtensionKt.dp2px(4), DuxUnitExtensionKt.dp2px(4), C1214150hak.LIZ(duxImageView));
            duxImageView.setPadding(DuxUnitExtensionKt.dp2px(2), DuxUnitExtensionKt.dp2px(2), DuxUnitExtensionKt.dp2px(2), DuxUnitExtensionKt.dp2px(2));
            duxImageView.setBackgroundResource(R.drawable.__res_0x7f0807f4);
        }
    }
}
