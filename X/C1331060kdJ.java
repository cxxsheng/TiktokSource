package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.pageparam.HeaderParam;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331060kdJ implements InterfaceC1330280kc3, InterfaceC1330780kcr {
    public final C1331070kdK LIZ;

    @Override // X.InterfaceC1330780kcr
    public final void LIZIZ(RelativeLayout rootView, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ.LIZIZ(rootView, bundle);
    }

    @Override // X.InterfaceC1330780kcr
    public final C1333890khs LIZJ(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return this.LIZ.LIZJ(viewGroup);
    }

    @Override // X.InterfaceC1330280kc3
    public final void LIZLLL() {
        C1331070kdK c1331070kdK;
        DmtTextView dmtTextView;
        if (ABManager.getInstance().getIntValue(true, "live_challenge_shoot_button_style", 31744, 2) == 2 && (dmtTextView = (c1331070kdK = this.LIZ).LIZJ) != null) {
            dmtTextView.setText(c1331070kdK.LIZ.getResources().getString(R.string.__res_0x7f1110dc));
        }
    }

    public C1331060kdJ(C1331070kdK delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.0kbs] */
    @Override // X.InterfaceC1330280kc3
    public final C1330170kbs LJ(final ChallengeDetailParam param) {
        final CheckableImageView checkableImageView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int elevation;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int elevation2;
        int elevation3;
        Intrinsics.checkNotNullParameter(param, "param");
        View view = this.LIZ.LJ;
        int elevation4 = 0;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.LIZ.LJ;
        if (view2 != null) {
            view2.setElevation(UIUtils.dip2Px(view2.getContext(), 1.0f));
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.height = (int) UIUtils.dip2Px(view2.getContext(), 50.0f);
                View view3 = this.LIZ.LJ;
                if (view3 != null) {
                    elevation2 = (int) view3.getElevation();
                } else {
                    elevation2 = 0;
                }
                marginLayoutParams2.topMargin = elevation2;
                View view4 = this.LIZ.LJ;
                if (view4 != null) {
                    elevation3 = (int) view4.getElevation();
                } else {
                    elevation3 = 0;
                }
                marginLayoutParams2.bottomMargin = elevation3;
            } else {
                marginLayoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams2);
        }
        View view5 = this.LIZ.LJIIIIZZ;
        if (view5 != null) {
            view5.setElevation(UIUtils.dip2Px(view5.getContext(), 1.0f));
            ViewGroup.LayoutParams layoutParams2 = view5.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.height = (int) UIUtils.dip2Px(view5.getContext(), 50.0f);
                View view6 = this.LIZ.LJ;
                if (view6 != null) {
                    elevation = (int) view6.getElevation();
                } else {
                    elevation = 0;
                }
                marginLayoutParams.topMargin = elevation;
                View view7 = this.LIZ.LJ;
                if (view7 != null) {
                    elevation4 = (int) view7.getElevation();
                }
                marginLayoutParams.bottomMargin = elevation4;
            } else {
                marginLayoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, marginLayoutParams);
        }
        View view8 = this.LIZ.LJII;
        if (view8 != null) {
            ViewGroup.LayoutParams layoutParams3 = view8.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.height = -2;
            } else {
                layoutParams3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view8, layoutParams3);
        }
        C1331070kdK c1331070kdK = this.LIZ;
        DmtTextView dmtTextView = c1331070kdK.LIZJ;
        if (dmtTextView != null) {
            dmtTextView.setText(c1331070kdK.LIZ.getResources().getString(R.string.__res_0x7f11110a));
        }
        C1331070kdK c1331070kdK2 = this.LIZ;
        final View view9 = c1331070kdK2.LJ;
        if (view9 == null || (checkableImageView = c1331070kdK2.LJFF) == null) {
            return null;
        }
        final DmtTextView dmtTextView2 = c1331070kdK2.LIZLLL;
        return new C1330160kbr(view9, checkableImageView, dmtTextView2, param) { // from class: X.0kbs
            @Override // X.C1330160kbr
            public final void LIZIZ() {
                Keva.getRepo("challenge_collect_button_tooltip_has_showed").storeBoolean(AccountProxyService.userService().getCurUserId(), true);
                LIZLLL();
            }

            @Override // X.C1330160kbr
            public final void LJ() {
                int i;
                CheckableImageView checkableImageView2 = this.b;
                if (this.f3203m) {
                    i = R.drawable.__res_0x7f080f7a;
                } else {
                    i = R.drawable.__res_0x7f080f7e;
                }
                checkableImageView2.setImageResource(i);
            }

            @Override // X.C1330160kbr
            public final void LIZ(Challenge data, HeaderParam headerParam) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(headerParam, "headerParam");
                super.LIZ(data, headerParam);
                Keva repo = Keva.getRepo("challenge_collect_button_tooltip_has_showed");
                if (this.e == 3 && !repo.getBoolean(AccountProxyService.userService().getCurUserId(), false)) {
                    Keva.getRepo("challenge_collect_button_tooltip_has_showed").storeBoolean(AccountProxyService.userService().getCurUserId(), true);
                    final Activity activity = ViewUtils.getActivity(this.a.getContext());
                    final BubblePopupWindow bubblePopupWindow = new BubblePopupWindow(activity, true);
                    TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0kdn
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object systemService = activity.getApplicationContext().getSystemService("layout_inflater");
                            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
                            View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.__res_0x7f0d0afc, (ViewGroup) null);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z_z_res_0x7f0aab61);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
                            ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(R.string.__res_0x7f112460);
                            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mvv)).setVisibility(8);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z_0_res_0x7f0aab62).setVisibility(8);
                            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m3z)).setVisibility(8);
                            bubblePopupWindow.LJIILJJIL((int) UIUtils.dip2Px(activity, 140.0f), (int) UIUtils.dip2Px(activity, 50.0f));
                            bubblePopupWindow.LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF"));
                            BubblePopupWindow bubblePopupWindow2 = bubblePopupWindow;
                            bubblePopupWindow2.LJIIZILJ = 200L;
                            bubblePopupWindow2.LJIJ = 300L;
                            bubblePopupWindow2.LJIIL(viewInflate);
                            final BubblePopupWindow bubblePopupWindow3 = bubblePopupWindow;
                            bubblePopupWindow3.LJIILJJIL = PageSessionHandleDelay.DEFAULT;
                            bubblePopupWindow3.LJII = 12;
                            final C1330170kbs c1330170kbs = this;
                            TimonTransmit.android_view_View_postDelayed(c1330170kbs.a, new Runnable() { // from class: X.0kdm
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    bubblePopupWindow3.LJIILL(0.0f, 48, c1330170kbs.a, true);
                                }
                            }, 1500L);
                        }
                    });
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(view9, checkableImageView, dmtTextView2, param, 3);
                Intrinsics.checkNotNullParameter(view9, "container");
                Intrinsics.checkNotNullParameter(checkableImageView, "collectIv");
            }
        };
    }

    @Override // X.InterfaceC1330280kc3
    public final void LIZ(String imageUrl, Function1<? super View, Unit> block) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(block, "block");
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(imageUrl));
        SmartImageView smartImageView = this.LIZ.LJIIIZ;
        if (smartImageView != null) {
            smartImageView.setVisibility(0);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.with(this.LIZ.LIZ);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS40S0100000_2(block, (Function1<? super View, Unit>) 1533));
        }
        View view = this.LIZ.LJII;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = C08SH.LIZ(115);
            View view2 = this.LIZ.LJII;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
    }
}
