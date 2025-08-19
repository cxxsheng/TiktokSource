package X;

import Y.ACListenerS16S0200000_2;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.10wF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19448810wF extends PopupWindow {
    public final Context LIZ;
    public final List<C19448910wG> LIZIZ;
    public final int LIZJ;
    public final WindowManager LIZLLL;
    public final View LJ;
    public View LJFF;
    public int LJI;
    public int LJII;
    public LinearLayout LJIIIIZZ;
    public ImageView LJIIIZ;
    public ImageView LJIIJ;
    public InterfaceC1254204oj LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;

    public final void LIZIZ() {
        View view = this.LJFF;
        if (view != null) {
            this.LIZLLL.removeViewImmediate(view);
            this.LJFF = null;
        }
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(this);
        }
        super.dismiss();
        if (!this.LJIILJJIL) {
            this.LJIILIIL = false;
        }
    }

    public final void LJFF() {
        int iDp2px = UnitUtils.dp2px(180.0d);
        Iterator<T> it = this.LIZIZ.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((C19448910wG) it.next()).LJI);
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((C19448910wG) it.next()).LJI);
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            if (numValueOf != null) {
                iDp2px = numValueOf.intValue();
            }
        }
        this.LJI = iDp2px;
        this.LJII = UnitUtils.dp2px(52.0d) * this.LIZIZ.size();
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        float f;
        if (this.LJIILJJIL) {
            return;
        }
        View view = this.LJFF;
        if (view != null) {
            this.LIZLLL.removeViewImmediate(view);
            this.LJFF = null;
        }
        boolean z = this.LJIIL;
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
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.10wI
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
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C19448810wF c19448810wF = this.a;
                c19448810wF.LJIILJJIL = false;
                c19448810wF.LJIILIIL = false;
                c19448810wF.LIZIZ();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJIILJJIL = true;
            }
        });
        animatorSet.start();
    }

    public final void LJ(int i) {
        LinearLayout linearLayout = this.LJIIIIZZ;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mItemContainer");
            linearLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(linearLayout, i);
        this.LIZIZ.remove(i);
        LJFF();
    }

    public final int LIZJ(int i) {
        LinearLayout linearLayout = this.LJIIIIZZ;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mItemContainer");
            linearLayout = null;
        }
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            LinearLayout linearLayout2 = this.LJIIIIZZ;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mItemContainer");
                linearLayout2 = null;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout2, i2).getId() == i) {
                return i2;
            }
        }
        return -1;
    }

    public final void LIZ(C19448910wG itemData, int i) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.LIZIZ.add(i, itemData);
        LIZLLL(itemData, i);
        LJFF();
    }

    public final void LIZLLL(C19448910wG c19448910wG, int i) {
        int iIntValue;
        int i2;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.LIZ);
        Integer num = c19448910wG.LJFF;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.layout.__res_0x7f0d04a1;
        }
        View viewInflate = layoutInflaterFrom.inflate(iIntValue, (ViewGroup) null);
        viewInflate.setId(c19448910wG.LIZ);
        SceneContextHookUtil.setViewInvokePoint(viewInflate, "com.ss.android.ugc.aweme.comment.ui.MoreSelectPopupWindow.initItemView()");
        if (c19448910wG.LIZJ != null) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xox)).setImageDrawable(c19448910wG.LIZJ);
        } else if (c19448910wG.LIZIZ != -1) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xox)).setImageDrawable(ContextCompat.getDrawable(this.LIZ, c19448910wG.LIZIZ));
        }
        if (c19448910wG.LJ != -1) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xps);
            textView.setText(c19448910wG.LIZLLL);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, c19448910wG.LJ));
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        Context context = this.LIZ;
        int i3 = this.LIZJ;
        if (i3 == 2) {
            i2 = R.drawable.__res_0x7f0808ad;
        } else if (i3 == 1) {
            i2 = R.drawable.__res_0x7f0808ae;
        } else {
            i2 = R.drawable.__res_0x7f0808af;
        }
        Drawable drawable = ContextCompat.getDrawable(context, i2);
        float fDp2px = UnitUtils.dp2px(8.0d);
        if (drawable instanceof GradientDrawable) {
            if (i == 0) {
                ((GradientDrawable) drawable).setCornerRadii(new float[]{fDp2px, fDp2px, fDp2px, fDp2px, 0.0f, 0.0f, 0.0f, 0.0f});
            } else if (i == this.LIZIZ.size() - 1) {
                ((GradientDrawable) drawable).setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fDp2px, fDp2px, fDp2px, fDp2px});
            } else {
                ((GradientDrawable) drawable).setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f});
            }
        }
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, drawable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.k46).setBackgroundDrawable(stateListDrawable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS16S0200000_2(this, viewInflate, 377));
        Intrinsics.checkNotNull(viewInflate);
        if (C01B9.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.k46);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                C19452010wl.LIZIZ.LIZIZ().LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, -1, 52, LargeFontRule.MAX_130);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xox);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                C19452010wl.LIZIZ.LIZIZ().LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 24, 24, LargeFontRule.MAX_130);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xps);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                C19452010wl.LIZIZ.LIZIZ().LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 15, LargeFontRule.MAX_130);
            }
        }
        LinearLayout linearLayout = this.LJIIIIZZ;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mItemContainer");
            linearLayout = null;
        }
        linearLayout.addView(viewInflate, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19448810wF(Context mContext, List<C19448910wG> mItemData, int i) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mItemData, "mItemData");
        this.LIZ = mContext;
        this.LIZIZ = mItemData;
        this.LIZJ = i;
        Object systemService = mContext.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.LIZLLL = (WindowManager) systemService;
        LinearLayout linearLayout = null;
        View viewInflate = LayoutInflater.from(mContext).inflate(R.layout.__res_0x7f0d04a2, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LJ = viewInflate;
        this.LJIIL = true;
        setContentView(viewInflate);
        setWidth(-2);
        setHeight(-2);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable());
        this.LJIIIZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3u__res_0x7f0ac1b8);
        this.LJIIJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gc__res_0x7f0a2d85);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mlr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJIIIIZZ = linearLayout2;
        if (i == 2) {
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mItemContainer");
                linearLayout2 = null;
            }
            linearLayout2.setBackgroundDrawable(ContextCompat.getDrawable(mContext, R.drawable.__res_0x7f08088a));
            LinearLayout linearLayout3 = this.LJIIIIZZ;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mItemContainer");
            } else {
                linearLayout = linearLayout3;
            }
            linearLayout.setDividerDrawable(ContextCompat.getDrawable(mContext, R.drawable.__res_0x7f08087f));
            ImageView imageView = this.LJIIIZ;
            if (imageView != null) {
                imageView.setImageDrawable(ContextCompat.getDrawable(mContext, R.drawable.__res_0x7f0807da));
            }
            ImageView imageView2 = this.LJIIJ;
            if (imageView2 != null) {
                imageView2.setImageDrawable(ContextCompat.getDrawable(mContext, R.drawable.__res_0x7f0807d7));
            }
        } else if (i == 1) {
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mItemContainer");
                linearLayout2 = null;
            }
            linearLayout2.setBackgroundDrawable(ContextCompat.getDrawable(mContext, R.drawable.__res_0x7f08088b));
            LinearLayout linearLayout4 = this.LJIIIIZZ;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mItemContainer");
            } else {
                linearLayout = linearLayout4;
            }
            linearLayout.setDividerDrawable(ContextCompat.getDrawable(mContext, R.drawable.__res_0x7f080880));
            ImageView imageView3 = this.LJIIIZ;
            if (imageView3 != null) {
                imageView3.setImageDrawable(ContextCompat.getDrawable(mContext, R.drawable.__res_0x7f0807db));
            }
            ImageView imageView4 = this.LJIIJ;
            if (imageView4 != null) {
                imageView4.setImageDrawable(ContextCompat.getDrawable(mContext, R.drawable.__res_0x7f0807d8));
            }
        }
        for (IndexedValue indexedValue : CollectionsKt___CollectionsKt.withIndex(mItemData)) {
            LIZLLL((C19448910wG) indexedValue.getValue(), indexedValue.getIndex());
        }
        LJFF();
    }

    public final void LJI(int i, int i2, int i3, String title) {
        ImageView imageView;
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(title, "title");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJ, i);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        if (i2 != -1 && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.xps)) != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getResources(), i2));
        }
        if (!TextUtils.isEmpty(title) && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.xps)) != null) {
            textView.setText(title);
        }
        if (i3 != -1 && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.xox)) != null) {
            imageView.setImageDrawable(this.LIZ.getResources().getDrawable(i3));
        }
    }
}
