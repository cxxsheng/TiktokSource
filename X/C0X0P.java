package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X0P, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0X0P implements C0X0Q {
    public View LIZ;
    public C1055690dTA LIZIZ;

    public void LJFF() {
    }

    public void LJI() {
    }

    public void LJII() {
    }

    public boolean LJ(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        return false;
    }

    public View LIZLLL(View rootView, C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LIZIZ = inputContext;
        if (this.LIZ == null) {
            View viewLIZJ = LIZJ(rootView);
            this.LIZ = viewLIZJ;
            if (!inputContext.f) {
                if (viewLIZJ != null) {
                    viewLIZJ.setVisibility(8);
                }
                FragmentActivity context = inputContext.b;
                int iLIZIZ = LIZIZ();
                String desc = LIZ();
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(desc, "desc");
                FadeImageView fadeImageView = new FadeImageView(context, null);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(DuxUnitExtensionKt.dp2px(32), DuxUnitExtensionKt.dp2px(32));
                layoutParams.gravity = 17;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fadeImageView, layoutParams);
                fadeImageView.setPadding(DuxUnitExtensionKt.dp2px(4), DuxUnitExtensionKt.dp2px(4), DuxUnitExtensionKt.dp2px(4), DuxUnitExtensionKt.dp2px(4));
                ViewExtensionFunctionsKt.setMargin(fadeImageView, DuxUnitExtensionKt.dp2px(16), 0, DuxUnitExtensionKt.dp2px(16), 0);
                fadeImageView.setImageResource(iLIZIZ);
                DrawableCompat.setTint(fadeImageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse2));
                fadeImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                fadeImageView.setVisibility(8);
                fadeImageView.setContentDescription(desc);
                this.LIZ = fadeImageView;
            }
        }
        return this.LIZ;
    }
}
