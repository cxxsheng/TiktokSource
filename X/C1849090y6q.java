package X;

import Y.ACListenerS1S0400000_2;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0y6q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849090y6q extends PopupWindow {
    public final Context LIZ;
    public final List<C1853940yEf> LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final WindowManager LJ;
    public final View LJFF;
    public int LJI;
    public int LJII;
    public LinearLayout LJIIIIZZ;
    public ImageView LJIIIZ;
    public ImageView LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public View LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public InterfaceC13467058s LJIILLIIL;
    public DmtSettingSwitch LJIIZILJ;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        float f;
        if (this.LJIILJJIL) {
            return;
        }
        View view = this.LJIILIIL;
        if (view != null) {
            this.LJ.removeViewImmediate(view);
            this.LJIILIIL = null;
        }
        if (this.LIZLLL) {
            boolean z = this.LJIIJJI;
            getContentView().setPivotX(this.LJI);
            View contentView = getContentView();
            if (z) {
                f = 0.0f;
            } else {
                f = this.LJII;
            }
            contentView.setPivotY(f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getContentView(), "scaleX", 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getContentView(), "scaleY", 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getContentView(), "alpha", 1.0f, 0.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setInterpolator(PathInterpolatorCompat.create(0.25f, 1.0f, 0.25f, 1.0f));
            animatorSet.setDuration(300L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0y6r
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LJIILJJIL = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1849090y6q c1849090y6q = this.a;
                    c1849090y6q.LJIILJJIL = false;
                    c1849090y6q.LJIILL = false;
                    View view2 = c1849090y6q.LJIILIIL;
                    if (view2 != null) {
                        c1849090y6q.LJ.removeViewImmediate(view2);
                        c1849090y6q.LJIILIIL = null;
                    }
                    C1849090y6q.LIZ(c1849090y6q);
                    if (!c1849090y6q.LJIILJJIL) {
                        c1849090y6q.LJIILL = false;
                    }
                }
            });
            animatorSet.start();
            return;
        }
        LIZ(this);
    }

    public static void LIZ(PopupWindow popupWindow) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(popupWindow);
        }
        super.dismiss();
    }

    public final void LIZIZ(View view) {
        if (ViewKt.getChildren(view).isEmpty()) {
            if (view instanceof DmtSettingSwitch) {
                DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) view;
                this.LJIIZILJ = dmtSettingSwitch;
                dmtSettingSwitch.setEnableTouch(false);
                return;
            }
            return;
        }
        Iterator<View> it = ViewKt.getChildren(view).iterator();
        while (it.hasNext()) {
            LIZIZ(it.next());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1849090y6q(Context context, List<C1853940yEf> mItemData, int i, int i2, boolean z, boolean z2) {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mItemData, "mItemData");
        this.LIZ = context;
        this.LIZIZ = mItemData;
        this.LIZJ = i;
        this.LIZLLL = z;
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.LJ = (WindowManager) systemService;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d172d, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LJFF = viewInflate;
        this.LJIIJJI = true;
        setContentView(viewInflate);
        setWidth(-2);
        setHeight(-2);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3u__res_0x7f0ac1b8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIIZ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gc__res_0x7f0a2d85);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIIJ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mlr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIIIIZZ = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (z2) {
            ImageView imageView = this.LJIIIZ;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUpArrow");
                imageView = null;
            }
            imageView.setImageResource(R.drawable.im_common_feed_ic_arrow_up_popup_window_bl_social_familiar_adapt_dark);
            ImageView imageView2 = this.LJIIJ;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDownArrow");
                imageView2 = null;
            }
            imageView2.setImageResource(R.drawable.im_common_feed_ic_arrow_down_popup_window_bl_social_familiar_adapt_dark);
            LinearLayout linearLayout = this.LJIIIIZZ;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mItemContainer");
                linearLayout = null;
            }
            linearLayout.setBackgroundResource(R.drawable.im_common_feed_bg_more_option_popup_window_adapt_dark);
        }
        ImageView imageView3 = this.LJIIIZ;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUpArrow");
            imageView3 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = imageView3.getLayoutParams();
        if (layoutParams3 instanceof RelativeLayout.LayoutParams) {
            layoutParams = (RelativeLayout.LayoutParams) layoutParams3;
        } else {
            layoutParams = null;
        }
        ImageView imageView4 = this.LJIIJ;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDownArrow");
            imageView4 = null;
        }
        ViewGroup.LayoutParams layoutParams4 = imageView4.getLayoutParams();
        if (layoutParams4 instanceof RelativeLayout.LayoutParams) {
            layoutParams2 = (RelativeLayout.LayoutParams) layoutParams4;
        } else {
            layoutParams2 = null;
        }
        if (layoutParams != null) {
            layoutParams.rightMargin = UnitUtils.dp2px(i2);
        }
        if (layoutParams2 != null) {
            layoutParams2.rightMargin = UnitUtils.dp2px(i2);
        }
        ImageView imageView5 = this.LJIIIZ;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUpArrow");
            imageView5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView5, layoutParams);
        ImageView imageView6 = this.LJIIJ;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDownArrow");
            imageView6 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView6, layoutParams2);
        int i3 = 0;
        for (C1853940yEf c1853940yEf : mItemData) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1853940yEf c1853940yEf2 = c1853940yEf;
            View viewInflate2 = LayoutInflater.from(this.LIZ).inflate(c1853940yEf2.LJII, (ViewGroup) null);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewInflate2.getContext(), c1853940yEf2.LJI);
            ImageView imageView7 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.xox);
            if (IMExtensionsKt.isNonNullOrEmpty(c1853940yEf2.LJ)) {
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(imageView7);
                frescoLoadParams.LIZLLL = c1853940yEf2.LJ;
                frescoLoadParams.setCallerId("cause_FeedPopupWindow");
                ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
            } else {
                if (c1853940yEf2.LIZLLL != -1) {
                    Drawable drawable = ContextCompat.getDrawable(viewInflate2.getContext(), c1853940yEf2.LIZLLL);
                    if (drawable != null) {
                        DrawableCompat.wrap(drawable);
                        DrawableCompat.setTint(drawable, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                        imageView7.setImageDrawable(drawable);
                    }
                }
                i3 = i4;
            }
            if (c1853940yEf2.LJI != -1) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.xps);
                textView.setText(c1853940yEf2.LJFF);
                textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            Intrinsics.checkNotNull(viewInflate2);
            LIZIZ(viewInflate2);
            DmtSettingSwitch dmtSettingSwitch = this.LJIIZILJ;
            if (dmtSettingSwitch != null) {
                Context context2 = dmtSettingSwitch.getContext();
                PlatformAbility.LIZIZ.getApplication().isNightMode();
                dmtSettingSwitch.setTrackTintList(AppCompatResources.getColorStateList(context2, R.color.__res_0x7f060716));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate2, new ACListenerS1S0400000_2(this, imageView7, c1853940yEf2, viewInflate2, 33));
            int i5 = c1853940yEf2.LJIIIIZZ;
            if (i5 != -1) {
                viewInflate2.setBackgroundResource(i5);
            }
            LinearLayout linearLayout2 = this.LJIIIIZZ;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mItemContainer");
                linearLayout2 = null;
            }
            linearLayout2.addView(viewInflate2, i3);
            i3 = i4;
        }
        this.LJI = UnitUtils.dp2px(this.LIZJ);
        this.LJII = UnitUtils.dp2px(52.0d) * this.LIZIZ.size();
    }
}
