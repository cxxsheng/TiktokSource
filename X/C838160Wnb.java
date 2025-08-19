package X;

import Y.ACListenerS16S0200000_2;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Wnb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838160Wnb extends PopupWindow {
    public final Context LIZ;
    public final List<C838180Wnd> LIZIZ;
    public final WindowManager LIZJ;
    public final View LIZLLL;
    public View LJ;
    public int LJFF;
    public int LJI;
    public LinearLayout LJII;
    public ImageView LJIIIIZZ;
    public ImageView LJIIIZ;
    public InterfaceC1254104oi LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;

    public final void LIZ() {
        View view = this.LJ;
        if (view != null) {
            this.LIZJ.removeViewImmediate(view);
            this.LJ = null;
        }
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(this);
        }
        super.dismiss();
        if (!this.LJIILIIL) {
            this.LJIIL = false;
        }
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        float f;
        if (this.LJIILIIL) {
            return;
        }
        View view = this.LJ;
        if (view != null) {
            this.LIZJ.removeViewImmediate(view);
            this.LJ = null;
        }
        boolean z = this.LJIIJJI;
        getContentView().setPivotX(this.LJFF);
        View contentView = getContentView();
        if (z) {
            f = 0.0f;
        } else {
            f = this.LJI;
        }
        contentView.setPivotY(f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getContentView(), "scaleX", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getContentView(), "scaleY", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getContentView(), "alpha", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setInterpolator(PathInterpolatorCompat.create(0.25f, 1.0f, 0.25f, 1.0f));
        animatorSet.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0Wnc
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
                C838160Wnb c838160Wnb = this.a;
                c838160Wnb.LJIILIIL = false;
                c838160Wnb.LJIIL = false;
                c838160Wnb.LIZ();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJIILIIL = true;
            }
        });
        animatorSet.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C838160Wnb(Context mContext, List<C838180Wnd> mItemData) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mItemData, "mItemData");
        this.LIZ = mContext;
        this.LIZIZ = mItemData;
        Object systemService = mContext.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.LIZJ = (WindowManager) systemService;
        View viewInflate = LayoutInflater.from(mContext).inflate(R.layout.__res_0x7f0d2a93, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LIZLLL = viewInflate;
        this.LJIIJJI = true;
        setContentView(viewInflate);
        setWidth(-2);
        setHeight(-2);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable());
        this.LJIIIIZZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3u__res_0x7f0ac1b8);
        this.LJIIIZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gc__res_0x7f0a2d85);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mlr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJII = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        for (IndexedValue indexedValue : CollectionsKt___CollectionsKt.withIndex(mItemData)) {
            C838180Wnd c838180Wnd = (C838180Wnd) indexedValue.getValue();
            int index = indexedValue.getIndex();
            View viewInflate2 = LayoutInflater.from(this.LIZ).inflate(R.layout.__res_0x7f0d2a91, (ViewGroup) null);
            viewInflate2.setTag(c838180Wnd.LIZLLL);
            if (c838180Wnd.LIZ != -1) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.xox)).setImageDrawable(ContextCompat.getDrawable(this.LIZ, c838180Wnd.LIZ));
            }
            if (c838180Wnd.LIZJ != -1) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.xps);
                textView.setText(textView.getContext().getString(c838180Wnd.LIZIZ));
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, c838180Wnd.LIZJ));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate2, new ACListenerS16S0200000_2(this, viewInflate2, 1237));
            LinearLayout linearLayout = this.LJII;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mItemContainer");
                linearLayout = null;
            }
            linearLayout.addView(viewInflate2, index);
        }
        this.LJFF = UnitUtils.dp2px(180.0d);
        this.LJI = UnitUtils.dp2px(52.0d) * this.LIZIZ.size();
    }
}
