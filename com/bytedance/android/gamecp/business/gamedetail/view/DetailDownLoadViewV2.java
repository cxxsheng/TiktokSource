package com.bytedance.android.gamecp.business.gamedetail.view;

import X.C0XNL;
import X.C11S6;
import X.C11S9;
import X.C19542011Qx;
import X.C19545211Sd;
import X.C19602711fy;
import X.C826890WPc;
import X.C826900WPd;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.DownloadView;
import com.bytedance.android.gamecp.business.download.pause.DownloadPauseManager;
import com.bytedance.android.gamecp.business.gamedetail.view.DetailDownLoadViewV2;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class DetailDownLoadViewV2 extends DownloadView {
    public Runnable C1;
    public boolean H0;
    public ObjectAnimator H1;
    public boolean L0;
    public AnimatorSet L1;
    public final ImageView P0;
    public final View V0;
    public final View b1;
    public final TextView g1;
    public String p1;
    public C19602711fy u1;
    public int v1;
    public boolean x1;
    public boolean y1;

    @Override // com.bytedance.android.gamecp.business.download.DownloadView
    public int getLayoutId() {
        return R.layout.__res_0x7f0d13cb;
    }

    public final TextView getUnSupportTextView() {
        return getDownloadTv();
    }

    public final Drawable getDownloadingProgressDrawable() {
        ProgressBar downloadPb = getDownloadPb();
        if (downloadPb != null) {
            return downloadPb.getProgressDrawable();
        }
        return null;
    }

    public final Drawable getUnSupportBackgroundDrawable() {
        View downloadBg = getDownloadBg();
        if (downloadBg != null) {
            return downloadBg.getBackground();
        }
        return null;
    }

    public final void g2() {
        CharSequence text;
        TextView textView;
        TextView textView2 = this.g1;
        if (textView2 != null && (text = textView2.getText()) != null && text.length() != 0 && (textView = this.g1) != null) {
            textView.setVisibility(0);
        }
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onCancel() {
        super.onCancel();
        if (this.L0) {
            this.P0.setVisibility(8);
        }
        this.y1 = true;
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onReady() {
        super.onReady();
        if (this.L0) {
            this.P0.setVisibility(8);
        }
        this.y1 = true;
        g2();
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onUpdate() {
        super.onUpdate();
        if (this.L0) {
            this.P0.setVisibility(8);
        }
        this.y1 = true;
    }

    public final void f2() {
        this.b1.setTranslationY(0.0f);
        this.b1.setAlpha(1.0f);
        this.b1.setVisibility(0);
        this.V0.setTranslationY(0.0f);
        this.V0.setAlpha(1.0f);
        this.V0.setVisibility(8);
    }

    public final void setDownloadBtnInstalledText(int i) {
        setInstalledText(i);
    }

    public final void setDownloadBtnReadyText(int i) {
        setReadyText(i);
    }

    public final void setDownloadPauseText(int i) {
        setPauseText(i);
    }

    public final void setDownloadedTxt(int i) {
        setDownloadedText(i);
    }

    public final void setSingleBtn(boolean z) {
        this.H0 = z;
    }

    public final void setDownloadingTextPrefix(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.p1 = text;
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJIJJ(int i) {
        super.LJIJJ(i);
        if (!this.x1) {
            this.x1 = true;
        }
    }

    public final void setDownloadSubtitle(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.g1;
        if (textView != null) {
            textView.setText(text);
        }
        g2();
    }

    public final void setUnsupportedDownloadButtonText(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            setUnSupportText(str);
        }
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJI(String str) {
        int i;
        super.LJJI(str);
        if (this.L0) {
            this.P0.setVisibility(0);
        }
        this.y1 = false;
        TextView downloadTv = getDownloadTv();
        if (downloadTv != null) {
            C19602711fy c19602711fy = this.u1;
            if (c19602711fy != null) {
                i = c19602711fy.LJ;
            } else {
                i = R.color.white;
            }
            downloadTv.setTextColor(C826900WPd.LIZJ(i));
        }
        g2();
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onError(int i) {
        int i2;
        super.onError(i);
        if (this.L0) {
            this.P0.setVisibility(0);
        }
        this.y1 = false;
        TextView downloadTv = getDownloadTv();
        if (downloadTv != null) {
            C19602711fy c19602711fy = this.u1;
            if (c19602711fy != null) {
                i2 = c19602711fy.LJ;
            } else {
                i2 = R.color.white;
            }
            downloadTv.setTextColor(C826900WPd.LIZJ(i2));
        }
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.DetailDownLoadViewV2", "com_bytedance_android_gamecp_business_gamedetail_view_DetailDownLoadViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setUIStyle(C19602711fy style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.u1 = style;
        setReadyBg(style.LIZ);
        setDownloadingBg(style.LIZIZ);
        ProgressBar downloadPb = getDownloadPb();
        if (downloadPb != null) {
            downloadPb.setProgressDrawable(C826900WPd.LJFF(style.LIZJ));
        }
        TextView downloadTv = getDownloadTv();
        if (downloadTv != null) {
            downloadTv.setTextColor(C826900WPd.LIZJ(style.LJ));
        }
        TextView downloadTv2 = getDownloadTv();
        if (downloadTv2 != null) {
            downloadTv2.setTypeface(Typeface.defaultFromStyle(style.LJI));
        }
        View downloadBg = getDownloadBg();
        if (downloadBg != null) {
            downloadBg.setBackgroundResource(getReadyBg());
        }
        setUnSupportBg(style.LIZLLL);
        setUnSupportColor(C826900WPd.LIZJ(style.LJFF));
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJLIIIJJI(ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        super.LJJLIIIJJI(progressData);
        TextView downloadTv = getDownloadTv();
        if (downloadTv != null) {
            downloadTv.setTextColor(this.v1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.p1);
        sb.append(' ');
        sb.append(getCurrentProgress());
        sb.append('%');
        setText(StringBuilderCache.release(sb));
        if (this.L0) {
            this.P0.setVisibility(0);
            if (this.y1) {
                this.y1 = false;
                this.V0.setAlpha(0.3f);
                this.V0.setVisibility(0);
                this.b1.setVisibility(8);
                ObjectAnimator objectAnimator = this.H1;
                if (objectAnimator != null && objectAnimator.isRunning()) {
                    ObjectAnimator objectAnimator2 = this.H1;
                    Intrinsics.checkNotNull(objectAnimator2);
                    objectAnimator2.cancel();
                    f2();
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.V0, "alpha", 0.3f, 1.0f);
                this.H1 = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(250L);
                objectAnimatorOfFloat.start();
                Runnable runnable = new Runnable() { // from class: X.0lIK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final DetailDownLoadViewV2 detailDownLoadViewV2 = this.a;
                        detailDownLoadViewV2.C1 = null;
                        AnimatorSet animatorSet = detailDownLoadViewV2.L1;
                        if (animatorSet != null && animatorSet.isRunning()) {
                            AnimatorSet animatorSet2 = detailDownLoadViewV2.L1;
                            Intrinsics.checkNotNull(animatorSet2);
                            animatorSet2.cancel();
                        }
                        float height = detailDownLoadViewV2.V0.getHeight();
                        if (height <= 0.0f) {
                            detailDownLoadViewV2.f2();
                            return;
                        }
                        detailDownLoadViewV2.V0.setTranslationY(0.0f);
                        detailDownLoadViewV2.V0.setAlpha(1.0f);
                        detailDownLoadViewV2.V0.setVisibility(0);
                        detailDownLoadViewV2.b1.setTranslationY(height);
                        detailDownLoadViewV2.b1.setAlpha(0.0f);
                        detailDownLoadViewV2.b1.setVisibility(0);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(detailDownLoadViewV2.V0, "translationY", 0.0f, -height);
                        objectAnimatorOfFloat2.setDuration(600L);
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(detailDownLoadViewV2.b1, "translationY", height, 0.0f);
                        objectAnimatorOfFloat3.setDuration(600L);
                        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(detailDownLoadViewV2.V0, "alpha", 1.0f, 0.0f);
                        objectAnimatorOfFloat4.setDuration(300L);
                        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(detailDownLoadViewV2.b1, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat5.setDuration(400L);
                        objectAnimatorOfFloat5.setStartDelay(200L);
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        detailDownLoadViewV2.L1 = animatorSet3;
                        animatorSet3.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0lIL
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                DetailDownLoadViewV2 detailDownLoadViewV22 = detailDownLoadViewV2;
                                detailDownLoadViewV22.L1 = null;
                                detailDownLoadViewV22.f2();
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                DetailDownLoadViewV2 detailDownLoadViewV22 = detailDownLoadViewV2;
                                detailDownLoadViewV22.L1 = null;
                                detailDownLoadViewV22.f2();
                            }
                        });
                        animatorSet3.start();
                    }
                };
                this.C1 = runnable;
                TimonTransmit.android_view_View_postDelayed(this, runnable, 2000L);
            }
        }
        TextView textView = this.g1;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJLIIIIJ(ProgressData progressData) {
        String str;
        boolean z;
        boolean z2;
        String str2;
        boolean z3;
        boolean z4;
        String string;
        C19542011Qx c19542011Qx;
        CharSequence text;
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        super.LJJLIIIIJ(progressData);
        TextView downloadTv = getDownloadTv();
        if (downloadTv != null) {
            downloadTv.setTextColor(this.v1);
        }
        C11S9 value = C11S6.LIZ.getValue();
        C19545211Sd mDownloadInfo = getMDownloadInfo();
        Long lValueOf = null;
        if (mDownloadInfo != null) {
            str = mDownloadInfo.LJJLIIIJLLLLLLLZ;
        } else {
            str = null;
        }
        boolean zLIZIZ = UtilsKt.LIZIZ(str);
        if (value.LIZIZ() != 1 && value.LIZIZ() != 2) {
            z = false;
        } else {
            z = true;
        }
        boolean zAreEqual = Intrinsics.areEqual(DownloadPauseManager.LIZIZ, "promote_detail");
        if (System.currentTimeMillis() - DownloadPauseManager.LIZJ <= value.LJ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detail_download_view onPause config taskGroupCondition=");
        sb.append(zLIZIZ);
        sb.append(",hitV1OrV2=");
        sb.append(z);
        sb.append(",isFromDetail=");
        sb.append(zAreEqual);
        sb.append(",clickInterval=");
        sb.append(z2);
        GameCPLogger.LIZJ("download_pause_dialog", StringBuilderCache.release(sb));
        if (this.H0 && zLIZIZ && z && zAreEqual && z2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("gamecp.key.DOWNLOAD_PAUSE_TEXT_SHOW_");
            C19545211Sd mDownloadInfo2 = getMDownloadInfo();
            if (mDownloadInfo2 != null) {
                str2 = mDownloadInfo2.LJJLIIIJLLLLLLLZ;
            } else {
                str2 = null;
            }
            sb2.append(str2);
            String strRelease = StringBuilderCache.release(sb2);
            if (C826890WPc.LIZIZ().getInt(strRelease, 0) == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("detail_download_view key =");
            sb3.append(strRelease);
            sb3.append(", needShow=");
            sb3.append(z3);
            GameCPLogger.LIZJ("download_pause_dialog", StringBuilderCache.release(sb3));
            if (HostProxy.getHostService().getHostContext().isLocalTest() && value.LJI()) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z3 || z4) {
                TextView downloadTv2 = getDownloadTv();
                if (downloadTv2 == null || (text = downloadTv2.getText()) == null || (string = text.toString()) == null) {
                    string = "";
                }
                C19545211Sd mDownloadInfo3 = getMDownloadInfo();
                if (mDownloadInfo3 != null && (c19542011Qx = mDownloadInfo3.LJLJJLL) != null) {
                    lValueOf = Long.valueOf(c19542011Qx.LJIILIIL);
                }
                String strLIZIZ = DownloadPauseManager.LIZIZ(lValueOf, progressData, false);
                if (strLIZIZ.length() == 0) {
                    strLIZIZ = C826900WPd.LJIIJ(R.string.__res_0x7f113524);
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(string);
                sb4.append((char) 65288);
                sb4.append(strLIZIZ);
                sb4.append((char) 65289);
                setText(StringBuilderCache.release(sb4));
                C826890WPc.LIZ().putInt(strRelease, 1).apply();
            }
        }
        if (this.L0) {
            this.P0.setVisibility(0);
            this.y1 = false;
            ObjectAnimator objectAnimator = this.H1;
            if (objectAnimator != null && objectAnimator.isRunning()) {
                ObjectAnimator objectAnimator2 = this.H1;
                Intrinsics.checkNotNull(objectAnimator2);
                objectAnimator2.cancel();
            }
            Runnable runnable = this.C1;
            if (runnable != null) {
                TimonTransmit.android_view_View_removeCallbacks(this, runnable);
                Runnable runnable2 = this.C1;
                if (runnable2 != null) {
                    runnable2.run();
                }
            } else {
                AnimatorSet animatorSet = this.L1;
                if (animatorSet == null || !animatorSet.isRunning()) {
                    f2();
                }
            }
        }
        g2();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DetailDownLoadViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailDownLoadViewV2(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setInstalledText(R.string.__res_0x7f119028);
        setDownloadedText(R.string.__res_0x7f119025);
        setReadyText(R.string.__res_0x7f11344c);
        setReadyBg(R.drawable.__res_0x7f082285);
        setDownloadingBg(R.drawable.__res_0x7f082286);
        ProgressBar downloadPb = getDownloadPb();
        if (downloadPb != null) {
            downloadPb.setProgressDrawable(C826900WPd.LJFF(R.drawable.__res_0x7f0821fa));
        }
        TextView downloadTv = getDownloadTv();
        if (downloadTv != null) {
            downloadTv.setTextColor(C826900WPd.LIZJ(R.color.white));
        }
        setUnSupportBg(R.drawable.__res_0x7f082177);
        setUnSupportText(C826900WPd.LJIIJ(R.string.__res_0x7f11344c));
        ProgressBar downloadPb2 = getDownloadPb();
        if (downloadPb2 != null) {
            downloadPb2.setVisibility(8);
        }
        setDownloadBg(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gdp));
        this.g1 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._164_res_0x7f0ab6f3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j_y_res_0x7f0a4613);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.P0 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pqq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.V0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pg__res_0x7f0a6737);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.b1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        String string = context.getResources().getString(R.string.__res_0x7f11353d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.p1 = string;
        this.v1 = C826900WPd.LIZJ(R.color.__res_0x7f060ce8);
    }
}
