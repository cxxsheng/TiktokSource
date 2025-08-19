package X;

import Y.ACListenerS40S0100000_2;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.collection.collectfolder.ui.BaseQuickCollectPopupWindow;
import com.ss.android.ugc.aweme.profile.model.PanelParam;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mL9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396680mL9 extends BaseQuickCollectPopupWindow {
    public final LinearLayout j;
    public PopupWindow k;

    @Override // X.C10GO
    public final void LIZ() {
        this.g = true;
    }

    @Override // com.ss.android.ugc.aweme.collection.collectfolder.ui.BaseQuickCollectPopupWindow
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.collection.collectfolder.ui.BaseQuickCollectPopupWindow
    public final boolean LJIIJ() {
        return false;
    }

    @Override // X.C10GO
    public final void dismiss() {
        PopupWindow popupWindow = this.k;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
    }

    @Override // com.ss.android.ugc.aweme.collection.collectfolder.ui.BaseQuickCollectPopupWindow
    public final Drawable LJII() {
        Drawable drawable = ContextCompat.getDrawable(this.a.LIZ(), R.drawable.__res_0x7f082f0c);
        getClass();
        return BaseQuickCollectPopupWindow.LJFF(5.0f, 4.0f, 520093696, -1, drawable);
    }

    @Override // com.ss.android.ugc.aweme.collection.collectfolder.ui.BaseQuickCollectPopupWindow
    public final InterfaceC1396700mLB LJ() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.LIZ()), R.layout.__res_0x7f0d2b26, this.j, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return new C1396670mL8(this, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // com.ss.android.ugc.aweme.collection.collectfolder.ui.BaseQuickCollectPopupWindow
    public final void LJIIJJI() {
        View viewLIZIZ = this.a.LIZIZ();
        if (viewLIZIZ != null) {
            PopupWindow popupWindow = this.k;
            if (popupWindow != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow, this.a.LIZIZ(), 0, 0, 0);
            }
            PopupWindow popupWindow2 = this.c;
            if (popupWindow2 != null && (popupWindow2 instanceof DuxPopover)) {
                PopoverHelper.LIZ.showPopoverSmartly((DuxPopover) popupWindow2, viewLIZIZ, 8388611, true, 0.0f, 0, 0, false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.collection.collectfolder.ui.BaseQuickCollectPopupWindow
    public final PopupWindow LIZLLL() {
        FrameLayout frameLayout = new FrameLayout(this.a.LIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.LIZ(), R.color.__res_0x7f060261));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 1600));
        PopupWindow popupWindow = new PopupWindow((View) frameLayout, -1, -1, true);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.05Nk
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                this.a.h.invoke();
                C1396680mL9 c1396680mL9 = this.a;
                if (!c1396680mL9.d && !c1396680mL9.g) {
                    c1396680mL9.a.LIZLLL().invoke(this.a.k, 3, null);
                } else {
                    c1396680mL9.a.LIZLLL().invoke(null, -1, null);
                }
                PopupWindow popupWindow2 = this.a.c;
                if (popupWindow2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow2);
                }
            }
        });
        this.k = popupWindow;
        DuxPopover.Builder builder = new DuxPopover.Builder(this.a.LIZ());
        builder.setUseDefaultView(false);
        builder.LJJIIJZLJL = true;
        builder.setNeedArrow(false);
        builder.LJJIJIIJI = PandaViewUtils.LJIIL(16.0f);
        builder.setAutoDismissDelayMillis(Long.MIN_VALUE);
        builder.setView(this.j);
        builder.LJJIIZ = PandaViewUtils.LJIIL(0.5f);
        builder.setBgColor(352321535);
        builder.LIZ(8388611);
        builder.LJFF = true;
        builder.setNeedShadow(true);
        DuxPopover duxPopoverBuild = builder.build();
        this.c = duxPopoverBuild;
        return duxPopoverBuild;
    }

    @Override // com.ss.android.ugc.aweme.collection.collectfolder.ui.BaseQuickCollectPopupWindow
    public final void LIZJ(InterfaceC1396700mLB holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.j.addView(holder.LIZIZ());
    }

    @Override // com.ss.android.ugc.aweme.collection.collectfolder.ui.BaseQuickCollectPopupWindow
    public final void LIZIZ(FrameLayout.LayoutParams params) {
        View contentView;
        Intrinsics.checkNotNullParameter(params, "params");
        PopupWindow popupWindow = this.k;
        if (popupWindow != null) {
            contentView = popupWindow.getContentView();
        } else {
            contentView = null;
        }
        Intrinsics.checkNotNull(contentView, "null cannot be cast to non-null type android.widget.FrameLayout");
        ((ViewGroup) contentView).addView(this.e, params);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1396680mL9(PanelParam param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        LinearLayout linearLayout = new LinearLayout(param.LIZ());
        linearLayout.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-2, -2));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{-855638017, -855638017});
        gradientDrawable.setCornerRadius(PandaViewUtils.LJIIL(16.0f));
        gradientDrawable.setStroke(PandaViewUtils.LJIIL(0.5f), 352321535);
        linearLayout.setBackground(gradientDrawable);
        this.j = linearLayout;
    }
}
