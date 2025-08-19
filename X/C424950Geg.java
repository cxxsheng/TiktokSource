package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Geg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424950Geg implements InterfaceC1366820lYz {
    @Override // X.InterfaceC1366820lYz
    public final void LIZIZ(C424940Gef c424940Gef, View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(c424940Gef, "<this>");
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC1366820lYz
    public final int LJFF(int i) {
        return i == 0 ? R.string.__res_0x7f1115fa : R.string.__res_0x7f113e99;
    }

    @Override // X.InterfaceC1366820lYz
    public final void LIZJ(C424940Gef c424940Gef, FragmentActivity context) {
        Intrinsics.checkNotNullParameter(c424940Gef, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        c424940Gef.setParentBackground(null);
        c424940Gef.setImageAlpha(0.5f);
        c424940Gef.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0623c9));
    }

    @Override // X.InterfaceC1366820lYz
    public final void LIZLLL(C424940Gef c424940Gef, FragmentActivity context) {
        Intrinsics.checkNotNullParameter(c424940Gef, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        c424940Gef.setParentBackground(context.getResources().getDrawable(R.drawable.__res_0x7f080bb9));
        c424940Gef.setImageAlpha(1.0f);
        c424940Gef.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0623c8));
    }

    @Override // X.InterfaceC1366820lYz
    public final void LIZ(C1366810lYy c1366810lYy, int i, int i2) {
        Intrinsics.checkNotNullParameter(c1366810lYy, "<this>");
        if (i2 == 0) {
            C1366810lYy.LIZJ(c1366810lYy.LIZIZ.getTabView(i2), (int) c1366810lYy.LJIIL, -1);
        } else if (i2 == i - 1) {
            C1366810lYy.LIZJ(c1366810lYy.LIZIZ.getTabView(i2), (int) c1366810lYy.LJIILIIL, (int) c1366810lYy.LJIIL);
        } else {
            C1366810lYy.LIZJ(c1366810lYy.LIZIZ.getTabView(i2), (int) c1366810lYy.LJIILIIL, -1);
        }
    }

    @Override // X.InterfaceC1366820lYz
    public final void LJ(C424940Gef c424940Gef, FragmentActivity context, EffectCategoryResponse data) {
        Intrinsics.checkNotNullParameter(c424940Gef, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        ViewGroup.LayoutParams layoutParams = c424940Gef.getIconImgView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.leftMargin = (int) UIUtils.dip2Px(c424940Gef.getContext(), 6.0f);
        layoutParams2.setMarginStart((int) UIUtils.dip2Px(c424940Gef.getContext(), 6.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c424940Gef.getIconImgView(), layoutParams2);
        c424940Gef.setTextVisibility(0);
        c424940Gef.setImageAlpha(0.5f);
        c424940Gef.setText(data.getName());
        c424940Gef.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0623c9));
    }
}
