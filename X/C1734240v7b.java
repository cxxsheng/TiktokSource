package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import android.app.Activity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.widget.dialog.abs.BaseDialog;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v7b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734240v7b extends AbstractC826670WOg {
    public final IMUser i;
    public final String j;

    @Override // X.AbstractDialogInterfaceC826640WOd
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.base.widget.dialog.abs.BaseDialog, X.AbstractDialogInterfaceC826640WOd
    public final void LIZ() {
        Activity activity = this.a;
        if (activity != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity);
            immersionBarWith.reset();
            immersionBarWith.autoStatusBarDarkModeEnable(true);
            String str = C1720520ulT.LIZ;
            boolean z = C1720520ulT.LIZJ;
            if (z) {
                immersionBarWith.statusBarColor(C1720520ulT.LIZ);
            } else {
                immersionBarWith.statusBarColor(R.color.BGPrimary);
            }
            immersionBarWith.init();
            if (z) {
                C1727210uwG.LIZIZ(activity);
            } else {
                C1727210uwG.LIZJ(activity, activity.getWindow());
            }
        }
    }

    @Override // X.AbstractDialogInterfaceC826640WOd
    public final void LIZIZ() {
        SimpleDraweeView simpleDraweeView;
        UrlModel avatarThumb;
        TextView textView;
        TextView textView2;
        TextView textView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Activity activity = this.a;
        if (activity != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity);
            immersionBarWith.reset();
            immersionBarWith.autoDarkModeEnable(true);
            immersionBarWith.statusBarColor("#99161823");
            immersionBarWith.init();
            Window window = activity.getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
        }
        FrameLayout frameLayoutLJFF = LJFF();
        if (frameLayoutLJFF != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutLJFF, R.id.btn_cancel)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2277));
        }
        FrameLayout frameLayoutLJFF2 = LJFF();
        String strLJIIJ = null;
        if (frameLayoutLJFF2 != null) {
            simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutLJFF2, R.id.iv_avatar);
        } else {
            simpleDraweeView = null;
        }
        IMUser iMUser = this.i;
        if (iMUser != null) {
            avatarThumb = iMUser.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        ImFrescoHelper.LIZ(simpleDraweeView, avatarThumb, "ImFrescoHelper.bindAvatar1");
        FrameLayout frameLayoutLJFF3 = LJFF();
        if (frameLayoutLJFF3 != null && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutLJFF3, R.id.tv_title)) != null) {
            IMUser iMUser2 = this.i;
            if (iMUser2 != null) {
                strLJIIJ = C1729700v0H.LJIIJ(null, iMUser2, this.j);
            }
            textView3.setText(strLJIIJ);
            textView3.setGravity(17);
        }
        FrameLayout frameLayoutLJFF4 = LJFF();
        if (frameLayoutLJFF4 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutLJFF4, R.id.tv_desc)) != null) {
            textView2.setText("直播未开始，开播后可进直播间领取");
            textView2.setLineSpacing(36.0f, 1.0f);
        }
        FrameLayout frameLayoutLJFF5 = LJFF();
        if (frameLayoutLJFF5 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutLJFF5, R.id.cc1)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS50S0100000_13(this, 98));
            textView.setText("查看主播个人页");
        }
    }

    @Override // X.AbstractDialogInterfaceC826640WOd
    public final View LIZJ(Activity activity, FrameLayout frameLayout) throws Throwable {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(activity.getLayoutInflater(), R.layout.__res_0x7f0d179b, frameLayout, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1734240v7b(final FragmentActivity activity, IMUser iMUser, String convId) {
        new AbstractC826650WOe(activity) { // from class: X.0WOg
            @Override // X.AbstractC826650WOe, com.ss.android.ugc.aweme.base.widget.dialog.abs.BaseDialog
            public final void LJII(int i, Activity activity2) {
                Window window;
                super.LJII(i, activity2);
                BaseDialog.CustomBackPressedDialog customBackPressedDialog = this.d;
                if (customBackPressedDialog != null && (window = customBackPressedDialog.getWindow()) != null) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.width = -1;
                    attributes.height = -1;
                    window.setAttributes(attributes);
                }
                View view = this.e;
                if (view != null) {
                    ((FrameLayout.LayoutParams) view.getLayoutParams()).gravity = 17;
                }
            }
        };
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(convId, "convId");
        this.i = iMUser;
        this.j = convId;
        this.b = true;
        BaseDialog.CustomBackPressedDialog customBackPressedDialog = this.d;
        if (customBackPressedDialog != null) {
            customBackPressedDialog.setCancelable(true);
        }
        BaseDialog.CustomBackPressedDialog customBackPressedDialog2 = this.d;
        if (customBackPressedDialog2 != null) {
            customBackPressedDialog2.setCanceledOnTouchOutside(false);
            this.c = false;
        }
    }
}
