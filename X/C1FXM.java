package X;

import android.view.View;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.ui.popup.manager.LivePopupInfo;
import com.bytedance.android.gamecp.common.ui.popup.manager.LivePopupWindowManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FXM, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FXM extends PopupWindow {
    public final LivePopupWindowManager LIZ;
    public int LIZIZ;
    public long LIZJ;
    public LivePopupInfo LIZLLL;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        LivePopupInfo livePopupInfo = this.LIZLLL;
        if (livePopupInfo != null) {
            livePopupInfo.LIZ(LivePopupInfo.State.DISMISSED);
        }
    }

    public C1FXM() {
        super((View) null, 0, 0, false);
        this.LIZ = LivePopupWindowManager.LIZLLL.getValue();
        this.LIZIZ = 1;
    }

    public static void LIZ(C1FXM c1fxm) {
        super.dismiss();
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this, anchor, 0, 0);
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View anchor, int i, int i2) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this, anchor, i, i2, 8388659);
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View parent, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZLLL = this.LIZ.LIZ(this, new C1FXR(i, i2, i3, parent));
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View anchor, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.LIZLLL = this.LIZ.LIZ(this, new C1FXP(i, i2, i3, anchor));
    }

    public static void LIZIZ(C1FXM c1fxm, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(c1fxm, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(c1fxm);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(c1fxm);
        }
        super.showAsDropDown(view, i, i2, i3);
        C1254800ieJ.LIZ(c1fxm);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(c1fxm, view);
    }

    public static void LIZJ(C1FXM c1fxm, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(c1fxm, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(c1fxm);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(c1fxm);
        }
        super.showAtLocation(view, i, i2, i3);
        C1254800ieJ.LIZ(c1fxm);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(c1fxm, view);
    }
}
