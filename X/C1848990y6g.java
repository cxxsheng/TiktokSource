package X;

import Y.ACListenerS14S0300000_13;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.view.KeyEvent;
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
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0y6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848990y6g extends PopupWindow {
    public final Context LIZ;
    public final List<C1729670v0E> LIZIZ;
    public final int LIZJ;
    public final WindowManager LIZLLL;
    public final View LJ;
    public int LJFF;
    public int LJI;
    public LinearLayout LJII;
    public DmtSettingSwitch LJIIIIZZ;
    public InterfaceC568770MCi LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public ImageView LJIIL;
    public View LJIILIIL;
    public boolean LJIILJJIL;

    public final List<View> LIZJ() {
        ArrayList arrayList = new ArrayList();
        LinearLayout linearLayout = this.LJII;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mItemContainer");
            linearLayout = null;
        }
        arrayList.add(linearLayout);
        return arrayList;
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        int i;
        if (this.LJIIJ) {
            return;
        }
        View view = this.LJIILIIL;
        if (view != null) {
            this.LIZLLL.removeViewImmediate(view);
            this.LJIILIIL = null;
        }
        if (this.LJIILJJIL) {
            i = 2;
        } else {
            i = 1;
        }
        getContentView().setPivotX(this.LJFF / i);
        getContentView().setPivotY(this.LJI);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getContentView(), "scaleX", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getContentView(), "scaleY", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getContentView(), "alpha", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setInterpolator(PathInterpolatorCompat.create(0.25f, 1.0f, 0.25f, 1.0f));
        animatorSet.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0y6h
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
                this.a.LJIIJ = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1848990y6g c1848990y6g = this.a;
                c1848990y6g.LJIIJ = false;
                c1848990y6g.LJIIJJI = false;
                View view2 = c1848990y6g.LJIILIIL;
                if (view2 != null) {
                    c1848990y6g.LIZLLL.removeViewImmediate(view2);
                    c1848990y6g.LJIILIIL = null;
                }
                if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
                    C851540XLx.LIZ(c1848990y6g);
                }
                C1848990y6g.LIZ(c1848990y6g);
                if (!c1848990y6g.LJIIJ) {
                    c1848990y6g.LJIIJJI = false;
                }
            }
        });
        animatorSet.start();
    }

    public static void LIZ(C1848990y6g c1848990y6g) {
        super.dismiss();
    }

    public final void LIZIZ(View view) {
        if (ViewKt.getChildren(view).isEmpty()) {
            if (view instanceof DmtSettingSwitch) {
                DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) view;
                this.LJIIIIZZ = dmtSettingSwitch;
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
    public C1848990y6g(Context context, List<C1729670v0E> mItemData, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mItemData, "mItemData");
        this.LIZ = context;
        this.LIZIZ = mItemData;
        this.LIZJ = i;
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.LIZLLL = (WindowManager) systemService;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d16db, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LJ = viewInflate;
        setContentView(viewInflate);
        setWidth(-2);
        setHeight(-2);
        setFocusable(true);
        setOutsideTouchable(true);
        setInputMethodMode(2);
        setBackgroundDrawable(new ColorDrawable());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gc__res_0x7f0a2d85);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJIIL = imageView;
        int i2 = 0;
        if (i == 1) {
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDownArrow");
                imageView = null;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.removeRule(19);
            layoutParams.addRule(3, R.id.mlr);
            layoutParams.addRule(14);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            ImageView imageView2 = this.LJIIL;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDownArrow");
                imageView2 = null;
            }
            imageView2.setPadding(0, 0, 0, 0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mlr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJII = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        for (C1729670v0E c1729670v0E : mItemData) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1729670v0E c1729670v0E2 = c1729670v0E;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.LIZ);
            int i4 = c1729670v0E2.LJFF;
            View viewInflate2 = layoutInflaterFrom.inflate(i4 == -1 ? R.layout.__res_0x7f0d16da : i4, (ViewGroup) null);
            viewInflate2.setId(c1729670v0E2.LIZ);
            SceneContextHookUtil.setViewInvokePoint(viewInflate2, "com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.OnlyOnceChoosePopupWindow.initItemView()");
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewInflate2.getContext(), c1729670v0E2.LJ);
            if (c1729670v0E2.LIZJ != null) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.xox)).setImageDrawable(c1729670v0E2.LIZJ);
            } else {
                if (c1729670v0E2.LIZIZ != -1) {
                    ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.xox);
                    Drawable drawable = ContextCompat.getDrawable(viewInflate2.getContext(), c1729670v0E2.LIZIZ);
                    if (drawable != null) {
                        imageView3.setImageDrawable(drawable);
                    }
                }
                i2 = i3;
            }
            if (c1729670v0E2.LJ != -1) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.xps);
                textView.setText(c1729670v0E2.LIZLLL);
                textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            Intrinsics.checkNotNull(viewInflate2);
            LIZIZ(viewInflate2);
            DmtSettingSwitch dmtSettingSwitch = this.LJIIIIZZ;
            if (dmtSettingSwitch != null) {
                Context context2 = dmtSettingSwitch.getContext();
                PlatformAbility.LIZIZ.getApplication().isNightMode();
                dmtSettingSwitch.setTrackTintList(AppCompatResources.getColorStateList(context2, R.color.__res_0x7f060716));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate2, new ACListenerS14S0300000_13(viewInflate2, this, c1729670v0E2, 7));
            if (c1729670v0E2.LJI != PlatformAbility.LIZIZ.getCommonFeed().LJJII()) {
                viewInflate2.setBackgroundResource(c1729670v0E2.LJI);
            }
            C1720800ulv.LIZIZ(viewInflate2);
            LinearLayout linearLayout = this.LJII;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mItemContainer");
                linearLayout = null;
            }
            linearLayout.addView(viewInflate2, i2);
            i2 = i3;
        }
        this.LJFF = ZoomUtils.LJ(this.LIZ, 160.0d);
        this.LJI = ZoomUtils.LJ(this.LIZ, 52.0d) * this.LIZIZ.size();
    }

    public static void LIZLLL(final C1848990y6g c1848990y6g, View anchorView, boolean z, int i) {
        int i2;
        if ((i & 4) != 0) {
            z = false;
        }
        c1848990y6g.getClass();
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        if (!c1848990y6g.LJIIJJI) {
            c1848990y6g.LJIIJJI = true;
            IBinder windowToken = anchorView.getWindowToken();
            if (c1848990y6g.LJIILIIL == null) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.format = -3;
                layoutParams.type = 1000;
                layoutParams.flags = 40;
                layoutParams.token = windowToken;
                View view = new View(c1848990y6g.LIZ);
                c1848990y6g.LJIILIIL = view;
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060265));
                view.setFitsSystemWindows(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(c1848990y6g, 2373));
                view.setOnKeyListener(new View.OnKeyListener() { // from class: X.0y6i
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view2, int i3, KeyEvent keyEvent) {
                        if (i3 == 4) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a);
                            return true;
                        }
                        return false;
                    }
                });
                WindowManager windowManager = c1848990y6g.LIZLLL;
                View view2 = c1848990y6g.LJIILIIL;
                WindowViewHook.onWindowViewAdded(new Object[]{view2, layoutParams});
                windowManager.addView(view2, layoutParams);
            }
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(anchorView, iArr);
            int[] iArr2 = new int[2];
            if (c1848990y6g.LIZJ == 1) {
                int iLJ = c1848990y6g.LJI + (ZoomUtils.LJ(c1848990y6g.LIZ, 12.0d) * 2) + ZoomUtils.LJ(c1848990y6g.LIZ, 5.0d);
                iArr2[0] = ((anchorView.getWidth() / 2) + iArr[0]) - (((c1848990y6g.LJFF + (ZoomUtils.LJ(c1848990y6g.LIZ, 12.0d) * 2)) + ZoomUtils.LJ(c1848990y6g.LIZ, 20.0d)) / 2);
                iArr2[1] = iArr[1] - iLJ;
            } else {
                iArr2[0] = (UIUtils.getScreenWidth(c1848990y6g.LIZ) - ZoomUtils.LJ(c1848990y6g.LIZ, 8.0d)) - c1848990y6g.LJFF;
                iArr2[1] = (iArr[1] - c1848990y6g.LJI) - ZoomUtils.LJ(c1848990y6g.LIZ, 8.0d);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c1848990y6g, anchorView, 0, iArr2[0] - ZoomUtils.LJ(c1848990y6g.LIZ, 0), iArr2[1]);
            c1848990y6g.LJIILJJIL = z;
            if (z) {
                i2 = 2;
            } else {
                i2 = 1;
            }
            c1848990y6g.getContentView().setPivotX(c1848990y6g.LJFF / i2);
            c1848990y6g.getContentView().setPivotY(c1848990y6g.LJI);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1848990y6g.getContentView(), "scaleX", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c1848990y6g.getContentView(), "scaleY", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(c1848990y6g.getContentView(), "alpha", 1.0f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            animatorSet.setInterpolator(PathInterpolatorCompat.create(0.3f, 1.4f, 0.7f, 1.0f));
            animatorSet.setDuration(300L);
            animatorSet.start();
        }
    }
}
