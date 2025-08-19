package X;

import Y.ACListenerS40S0100000_2;
import android.animation.ObjectAnimator;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.selection.DuxSingleSelectionPanelView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Wrc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840650Wrc {
    public DuxBasicPanel LIZ;

    public final void LIZ(FragmentActivity fragmentActivity, DuxSingleSelectionPanelView duxSingleSelectionPanelView) {
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            duxSingleSelectionPanelView.setItemMargin(0, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            duxSingleSelectionPanelView.setMinimumHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 176, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxSingleSelectionPanelView, R.id.cgo);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        }
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(fragmentActivity, null, null, false, false, 30, null);
        String string = basicPanelDefaultHeader.LIZ.getResources().getString(R.string.__res_0x7f111bff);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, string, null, null, 6, null);
        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(this, 2101));
        builder.header(basicPanelDefaultHeader);
        builder.content(duxSingleSelectionPanelView);
        builder.useToneBg(true);
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            builder.adaptNavBarColor(true, 0);
            builder.LJJII = R.style.__res_0x7f1206dd;
            builder.LJJIFFI = new C1EDQ() { // from class: X.03iL
                @Override // X.C1EDQ
                public final ObjectAnimator LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat.setDuration(260L);
                    objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                    return objectAnimatorOfFloat;
                }

                @Override // X.C1EDQ
                public final ObjectAnimator LIZIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, "alpha", 1.0f, 0.0f);
                    objectAnimatorOfFloat.setDuration(260L);
                    objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                    return objectAnimatorOfFloat;
                }
            };
        }
        DuxBasicPanel duxBasicPanelBuild = builder.build();
        this.LIZ = duxBasicPanelBuild;
        duxBasicPanelBuild.show(fragmentActivity.getSupportFragmentManager(), "feed_resolution_select_panel");
    }
}
