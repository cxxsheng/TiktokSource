package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.extrarender.ExtraRenderView;
import com.bytedance.android.livesdk.player.extrarender.RevenueExtraRenderController;
import com.bytedance.android.livesdkapi.view.IRenderView;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZQU, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZQU {
    public final RevenueExtraRenderController LIZ;
    public ExtraRenderView LIZIZ;
    public boolean LIZJ;

    public C0ZQU(RevenueExtraRenderController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = controller;
    }

    public final void LIZ(Context context) {
        Context context2;
        if (this.LIZIZ != null) {
            return;
        }
        IRenderView renderView = this.LIZ.LIZIZ.getRenderView();
        if (renderView != null && (context2 = renderView.getContext()) != null) {
            context = context2;
        } else if (context == null) {
            return;
        }
        ExtraRenderView extraRenderView = new ExtraRenderView(context, this.LIZ);
        extraRenderView.setVisibility(8);
        this.LIZIZ = extraRenderView;
    }

    public final void LIZIZ(JSONObject gridInfo) {
        Context context;
        float fLJ;
        FrameLayout renderViewWrapper;
        FrameLayout renderViewWrapper2;
        Intrinsics.checkNotNullParameter(gridInfo, "gridInfo");
        ExtraRenderView extraRenderView = this.LIZIZ;
        ViewGroup.LayoutParams layoutParams = null;
        if (extraRenderView != null) {
            context = extraRenderView.getContext();
        } else {
            context = null;
        }
        C903620ZQf.LIZ(context);
        int iLIZLLL = C0ZP9.LIZLLL();
        float f = (iLIZLLL * 9.0f) / 13;
        C0ZP9.LIZIZ(52.0f);
        double dOptDouble = iLIZLLL * gridInfo.optDouble("h");
        double d = f;
        double dOptDouble2 = gridInfo.optDouble("w") * d;
        if (f > C0ZP9.LJ()) {
            fLJ = C0ZP9.LJ() - f;
        } else {
            fLJ = (C0ZP9.LJ() - f) / 2;
        }
        double dLIZLLL = C0ZP9.LIZLLL() * gridInfo.optDouble("y");
        double dOptDouble3 = (d * gridInfo.optDouble("x")) + fLJ;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) dOptDouble2, (int) dOptDouble);
        layoutParams2.leftMargin = (int) dOptDouble3;
        layoutParams2.topMargin = (int) dLIZLLL;
        ExtraRenderView extraRenderView2 = this.LIZIZ;
        if (extraRenderView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(extraRenderView2, layoutParams2);
        }
        ExtraRenderView extraRenderView3 = this.LIZIZ;
        if (extraRenderView3 != null && (renderViewWrapper2 = extraRenderView3.getRenderViewWrapper()) != null && (layoutParams = renderViewWrapper2.getLayoutParams()) != null) {
            layoutParams.width = -1;
            layoutParams.height = -1;
        }
        ExtraRenderView extraRenderView4 = this.LIZIZ;
        if (extraRenderView4 != null && (renderViewWrapper = extraRenderView4.getRenderViewWrapper()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(renderViewWrapper, layoutParams);
        }
    }
}
