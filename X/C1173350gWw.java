package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.aweme.search.voice.panel.FloatHalfPanel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0gWw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1173350gWw implements InterfaceC283630AxK {
    public final /* synthetic */ FloatHalfPanel LIZ;

    public C1173350gWw(FloatHalfPanel floatHalfPanel) {
        this.LIZ = floatHalfPanel;
    }

    @Override // X.InterfaceC283630AxK
    public final void LIZ(int i) {
        float f;
        if (SearchDensityTool.LIZJ(i) > BreakPointClass.LJI.LIZ) {
            f = 0.65f;
        } else {
            f = 0.8f;
        }
        ViewGroup.LayoutParams layoutParams = this.LIZ.LJ.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).width = (int) (i * f);
        ViewGroup.LayoutParams layoutParams2 = this.LIZ.LJ.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) layoutParams2).matchConstraintPercentWidth = 1.0f;
        final FloatHalfPanel floatHalfPanel = this.LIZ;
        TimonTransmit.android_view_View_post(floatHalfPanel.LJ, new Runnable() { // from class: X.0gWv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view = floatHalfPanel.LJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, view.getLayoutParams());
            }
        });
    }
}
