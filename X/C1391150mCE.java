package X;

import Y.ACListenerS19S0200000_6;
import android.app.Activity;
import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mCE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391150mCE {
    public final C962200b2N LIZ;
    public final C1391190mCI LIZIZ;
    public final C1391140mCD LIZJ;
    public final C1391170mCG LIZLLL;
    public final InterfaceC1391530mCq LJ;
    public final InterfaceC1390960mBv LJFF;
    public final boolean LJI;
    public final boolean LJII;

    public C1391150mCE() {
        this(null, null, null, null, null, null, false, false, 255);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1391150mCE) {
            return CheckNpe.checkEqual(((C1391150mCE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CKBeautyViewConfig:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1391150mCE(C962200b2N c962200b2N, C1391190mCI c1391190mCI, C1391140mCD c1391140mCD, C1391170mCG c1391170mCG, C1391380mCb c1391380mCb, C700930RUq c700930RUq, boolean z, boolean z2, int i) {
        C962200b2N itemViewConfig = c962200b2N;
        C1391190mCI tabViewConfig = c1391190mCI;
        C1391170mCG panelViewConfig = c1391170mCG;
        InterfaceC1390960mBv styleBeautyBubbleImpl = c700930RUq;
        InterfaceC1391530mCq dialogImpl = c1391380mCb;
        boolean z3 = z;
        C1391140mCD seekBarViewConfig = c1391140mCD;
        itemViewConfig = (i & 1) != 0 ? new C962200b2N(false, 31) : itemViewConfig;
        tabViewConfig = (i & 2) != 0 ? new C1391190mCI(31) : tabViewConfig;
        seekBarViewConfig = (i & 4) != 0 ? new C1391140mCD(0, 0, 0.0f, 0.0f, 0.0f, 4095) : seekBarViewConfig;
        panelViewConfig = (i & 8) != 0 ? new C1391170mCG(0.0f, 15) : panelViewConfig;
        dialogImpl = (i & 16) != 0 ? new InterfaceC1391530mCq() { // from class: X.0mCf
            @Override // X.InterfaceC1391530mCq
            public final void LIZ(C1391410mCe config) {
                Intrinsics.checkNotNullParameter(config, "config");
                View viewInflate = LayoutInflater.from(config.LIZ).inflate(R.layout.__res_0x7f0d0274, (ViewGroup) null);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_content);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_left);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_right);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                TextView textView4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                AlertDialog alertDialogCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow = GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(new AlertDialog.Builder(config.LIZ).setCancelable(false).setView(viewInflate));
                Window window = alertDialogCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow.getWindow();
                if (window != null) {
                    window.setLayout(UIUtils.getScreenWidth(config.LIZ) - ((int) UIUtils.dip2Px(config.LIZ, 80.0f)), window.getAttributes().height);
                }
                textView.setText(config.LIZIZ);
                textView2.setText(config.LIZJ);
                textView3.setText(config.LJ);
                textView4.setText(config.LIZLLL);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS19S0200000_6(config, alertDialogCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow, 133));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS19S0200000_6(config, alertDialogCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow, 134));
            }
        } : dialogImpl;
        styleBeautyBubbleImpl = (i & 32) != 0 ? new InterfaceC1390960mBv() { // from class: X.0mCX
            @Override // X.InterfaceC1390960mBv
            public final void LIZ(Activity activity, View anchorView) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(anchorView, "anchorView");
            }
        } : styleBeautyBubbleImpl;
        z3 = (i & 64) != 0 ? false : z3;
        boolean z4 = (i & 128) == 0 ? z2 : false;
        Intrinsics.checkNotNullParameter(itemViewConfig, "itemViewConfig");
        Intrinsics.checkNotNullParameter(tabViewConfig, "tabViewConfig");
        Intrinsics.checkNotNullParameter(seekBarViewConfig, "seekBarViewConfig");
        Intrinsics.checkNotNullParameter(panelViewConfig, "panelViewConfig");
        Intrinsics.checkNotNullParameter(dialogImpl, "dialogImpl");
        Intrinsics.checkNotNullParameter(styleBeautyBubbleImpl, "styleBeautyBubbleImpl");
        this.LIZ = itemViewConfig;
        this.LIZIZ = tabViewConfig;
        this.LIZJ = seekBarViewConfig;
        this.LIZLLL = panelViewConfig;
        this.LJ = dialogImpl;
        this.LJFF = styleBeautyBubbleImpl;
        this.LJI = z3;
        this.LJII = z4;
    }
}
