package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05VH, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05VH extends C05WS implements ITiltedTempIconTemplate {
    public int g;
    public int h;
    public Boolean i;
    public Boolean j;
    public View k;
    public View l;

    public int getContentRightMargin() {
        return this.h;
    }

    public int getContentTopMargin() {
        return this.g;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate
    public View getContentView() {
        return this.k;
    }

    public Boolean getResizeContentView() {
        return this.j;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate
    public View getTempShortTermView() {
        return this.l;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate
    public final void LIZLLL() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(getMContentContainer(), getTempShortTermView());
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate
    public final View LIZ() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d429d, getMContentContainer(), false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate
    public void setContentRightMargin(int i) {
        View contentView = getContentView();
        if (contentView != null) {
            LayoutParamExtensionsKt.LJIILIIL(contentView, i);
        }
        this.h = i;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate
    public void setContentTopMargin(int i) {
        View contentView = getContentView();
        if (contentView != null) {
            LayoutParamExtensionsKt.LJIILJJIL(i, contentView);
        }
        this.g = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C05VH(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = Boolean.TRUE;
        this.j = Boolean.FALSE;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate
    public void setResizeContentView(Boolean bool) {
        FrameLayout iconOnlyFrameLayout;
        ViewGroup.LayoutParams layoutParams;
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && (iconOnlyFrameLayout = getIconOnlyFrameLayout()) != null && (layoutParams = iconOnlyFrameLayout.getLayoutParams()) != null) {
            layoutParams.width = -1;
            layoutParams.height = -1;
        }
        this.j = bool;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate
    public void setRotated(Boolean bool) {
        float f;
        View contentView = getContentView();
        if (contentView != null) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                f = 30.0f;
            } else {
                f = 0.0f;
            }
            contentView.setRotation(f);
        }
        this.i = bool;
    }

    @Override // X.C05WS, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ind1.sho11.TiltedTempIconTemplate", "com_bytedance_android_livesdk_chatroom_indicator_shortterm_TiltedTempIconTemplate_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate
    public void setTempShortTermView(View view) {
        int childCount;
        if (!Intrinsics.areEqual(view, this.l)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(getMContentContainer(), view);
            if (view != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mContentContainer.childCount = ");
                AnonymousClass0483 mContentContainer = getMContentContainer();
                if (mContentContainer != null) {
                    childCount = mContentContainer.getChildCount();
                } else {
                    childCount = 0;
                }
                sb.append(childCount);
                ALogger.i("TempIconTemplateImpls", StringBuilderCache.release(sb));
                getMContentContainer().addView(view);
            }
            this.l = view;
        }
    }

    @Override // X.C05WS, X.InterfaceC1627490sLQ, com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate
    public final Animator getEntryAnimation(long j) {
        Animator entryAnimation = super.getEntryAnimation(j);
        View contentView = getContentView();
        if (contentView == null) {
            return entryAnimation;
        }
        contentView.setTranslationX(-35.0f);
        contentView.setTranslationY(60.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(j + 200);
        animatorSet.playTogether(ObjectAnimator.ofFloat(contentView, "translationX", contentView.getTranslationX(), 2.0f, 0.0f), ObjectAnimator.ofFloat(contentView, "translationY", contentView.getTranslationY(), -3.0f, 0.0f));
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(entryAnimation, animatorSet);
        return animatorSet2;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate
    public void setContentView(View view) {
        float f;
        FrameLayout.LayoutParams layoutParams;
        if (!Intrinsics.areEqual(view, this.k)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(getIconOnlyFrameLayout(), view);
            if (view != null) {
                getIconOnlyFrameLayout().addView(view, 0);
                if (Intrinsics.areEqual(this.i, Boolean.TRUE)) {
                    f = 30.0f;
                } else {
                    f = 0.0f;
                }
                view.setRotation(f);
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.gravity = 53;
                    layoutParams.topMargin = getContentTopMargin();
                    layoutParams.rightMargin = getContentRightMargin();
                    layoutParams.leftMargin = 0;
                    layoutParams.bottomMargin = 0;
                }
            }
            this.k = view;
        }
    }
}
