package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0guh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1188080guh extends C1188030guc {
    public boolean LJIIIIZZ;
    public String LJIIIZ;

    @Override // X.C1188030guc
    public final void LJIIJJI() {
        LinearLayout linearLayout = this.LJI;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViews(linearLayout, this.LJII.A, linearLayout.getChildCount() - this.LJII.A);
    }

    @Override // X.C1188030guc
    public final void LJIIL(int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.LJI, i + this.LJII.A);
    }

    @Override // X.C1188030guc
    public final void LIZIZ(View view, RenderLine renderLine) {
        C1194030h4I c1194030h4I;
        SelectInfo selectInfo;
        List<RenderLine> renderInfo;
        SelectInfo selectInfo2;
        List<RenderLine> renderInfo2;
        RenderLine renderLine2;
        Intrinsics.checkNotNullParameter(renderLine, "renderLine");
        Context contextRequireContext = this.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C0B60 c0b60 = new C0B60(contextRequireContext);
        c0b60.addView(view);
        String str = this.LJIIIZ;
        if (str != null) {
            try {
                c0b60.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.pa.pho52", "arenlin1v", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else if (!this.LJIIIIZZ && (selectInfo = this.LJII.a) != null && (renderInfo = selectInfo.getRenderInfo()) != null && renderInfo.indexOf(renderLine) == 0 && (selectInfo2 = this.LJII.a) != null && (renderInfo2 = selectInfo2.getRenderInfo()) != null && (renderLine2 = renderInfo2.get(0)) != null && !renderLine2.getEnableCeiling()) {
            c0b60.setBackgroundResource(R.drawable.__res_0x7f085685);
        } else {
            c0b60.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.requireContext(), R.color.__res_0x7f060005));
        }
        LinearLayout.LayoutParams layoutParams = this.LJII.B;
        if ((layoutParams instanceof C1194030h4I) && layoutParams != null) {
            if (renderLine.getEnableCeiling()) {
                c1194030h4I = new C1194030h4I(this.LJII.B);
                c1194030h4I.LIZ = true;
                c1194030h4I.LIZJ = true;
            } else {
                c1194030h4I = new C1194030h4I(this.LJII.B);
            }
            this.LJI.addView(c0b60, c1194030h4I);
        }
    }

    @Override // X.C1188030guc
    public final void LJIILL(View containerView, RenderLine renderLine) {
        boolean z;
        int iLIZ;
        int iLIZ2;
        int iLIZ3;
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(renderLine, "renderLine");
        if (renderLine.getHeight() != 0) {
            int iLIZ4 = (int) C938603ev.LIZ(renderLine.getHeight());
            int iLIZ5 = 0;
            if (this.LJIIIIZZ && Intrinsics.areEqual(renderLine.getWidthStrategy(), "fromServerTitle")) {
                iLIZ4 = (int) C938603ev.LIZ(renderLine.getHeight() - renderLine.getTopPadding());
                z = false;
            } else {
                z = true;
            }
            ViewGroup.LayoutParams layoutParams = containerView.getLayoutParams();
            layoutParams.height = iLIZ4;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(containerView, layoutParams);
            if (renderLine.getLeftPadding() != 0) {
                iLIZ = (int) C938603ev.LIZ(renderLine.getLeftPadding());
            } else {
                iLIZ = 0;
            }
            if (renderLine.getTopPadding() != 0 && z) {
                iLIZ2 = (int) C938603ev.LIZ(renderLine.getTopPadding());
            } else {
                iLIZ2 = 0;
            }
            if (renderLine.getRightPadding() != 0) {
                iLIZ3 = (int) C938603ev.LIZ(renderLine.getRightPadding());
            } else {
                iLIZ3 = 0;
            }
            if (renderLine.getBottomPadding() != 0) {
                iLIZ5 = (int) C938603ev.LIZ(renderLine.getBottomPadding());
            }
            containerView.setPadding(iLIZ, iLIZ2, iLIZ3, iLIZ5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1188080guh(PhotoSearchBaseFragment fragment, HashMap components, C1182470gle filterAbility) {
        super(fragment, components, filterAbility, 16);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(filterAbility, "filterAbility");
    }

    @Override // X.C1188030guc
    public final void LJIIJ(SmartImageView imageIcon, ImageView closeView, TextView titleView) {
        Intrinsics.checkNotNullParameter(imageIcon, "imageIcon");
        Intrinsics.checkNotNullParameter(closeView, "closeView");
        Intrinsics.checkNotNullParameter(titleView, "titleView");
        super.LJIIJ(imageIcon, closeView, titleView);
        Function3<? super SmartImageView, ? super ImageView, ? super TextView, Unit> function3 = C1188180gur.LIZ(this.LIZ).a;
        if (function3 != null) {
            function3.invoke(imageIcon, closeView, titleView);
        }
    }
}
