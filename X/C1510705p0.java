package X;

import Y.ACListenerS40S0100000_2;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.trends.ab.TrendsLargeFontAdaptAB;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05p0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1510705p0 {
    public final View LIZ;
    public final Function0<Unit> LIZIZ;
    public final FrameLayout LIZJ;
    public final SmartImageView LIZLLL;
    public final DmtTextView LJ;
    public final DmtTextView LJFF;
    public final DmtTextView LJI;
    public final View LJII;

    public C1510705p0(View itemView, Function0<Unit> onClickUsername) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onClickUsername, "onClickUsername");
        this.LIZ = itemView;
        this.LIZIZ = onClickUsername;
        this.LIZJ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iyh);
        this.LIZLLL = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b3);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
        this.LJ = dmtTextView;
        DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3i7_res_0x7f0abfc9);
        this.LJFF = dmtTextView2;
        DmtTextView dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._171_res_0x7f0ab718);
        this.LJI = dmtTextView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iyg);
        this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (TrendsLargeFontAdaptAB.LIZ()) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                float f = 10;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingLeft(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            if (dmtTextView != null) {
                ViewExKt.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), dmtTextView);
                dmtTextView.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                dmtTextView.setTextSize(17.0f);
            }
            if (dmtTextView2 != null) {
                ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), dmtTextView2);
            }
            if (dmtTextView3 != null) {
                dmtTextView3.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                dmtTextView3.setTextSize(13.0f);
            }
        }
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS40S0100000_2(this, 1937));
        }
    }
}
