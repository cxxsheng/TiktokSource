package com.bytedance.android.gamecp.business.gamedetail.view;

import X.C0XNL;
import X.C11QV;
import X.C11S6;
import X.C11S9;
import X.C19542011Qx;
import X.C19545211Sd;
import X.C2199608cp;
import X.C826890WPc;
import X.C826900WPd;
import X.InterfaceC19603011g1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig;
import com.bytedance.android.gamecp.base.gamedetail.NewBottomDetailDownloadViewStyle;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.compress.AirCompressManager;
import com.bytedance.android.gamecp.business.download.DownloadView;
import com.bytedance.android.gamecp.business.download.pause.DownloadPauseManager;
import com.bytedance.android.gamecp.business.gamedetail.view.NewBottomDetailDownloadView;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class NewBottomDetailDownloadView extends DownloadView implements C11QV {
    public int C1;
    public Runnable C2;
    public ObjectAnimator G2;
    public boolean H0;
    public String H1;
    public AnimatorSet H2;
    public boolean L0;
    public String L1;
    public final ImageView P0;
    public Drawable P1;
    public Drawable T1;
    public final View V0;
    public Drawable V1;
    public final View b1;
    public Drawable b2;
    public final TextView g1;
    public String g2;
    public String p1;
    public NewBottomDetailDownloadViewStyle p2;
    public String u1;
    public boolean u2;
    public String v1;
    public boolean v2;
    public String x1;
    public InterfaceC19603011g1 x2;
    public int y1;
    public boolean y2;

    @Override // com.bytedance.android.gamecp.business.download.DownloadView
    public int getLayoutId() {
        return R.layout.__res_0x7f0d13da;
    }

    @Override // X.C11QV
    public final void onDownloadStart() {
        InterfaceC19603011g1 interfaceC19603011g1 = this.x2;
        if (interfaceC19603011g1 != null) {
            interfaceC19603011g1.onDownloadStart();
        }
    }

    public final void q2() {
        CharSequence text;
        TextView textView;
        TextView textView2 = this.g1;
        if (textView2 != null && (text = textView2.getText()) != null && text.length() != 0 && (textView = this.g1) != null) {
            textView.setVisibility(0);
        }
    }

    public final void g2() {
        this.b1.setTranslationY(0.0f);
        this.b1.setAlpha(1.0f);
        this.b1.setVisibility(0);
        this.V0.setTranslationY(0.0f);
        this.V0.setAlpha(1.0f);
        this.V0.setVisibility(8);
    }

    public final void h2() {
        if (DownloadView.T1(this.u1)) {
            setText(this.u1);
        } else if (this.u2) {
            setText(C826900WPd.LJIIJ(R.string.__res_0x7f113463));
        } else {
            setText(C826900WPd.LJIIJ(getDownloadedText()));
        }
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onCancel() {
        super.onCancel();
        if (this.L0) {
            this.P0.setVisibility(8);
        }
        this.y2 = true;
        setText(this.L1);
        View downloadBg = getDownloadBg();
        if (downloadBg != null) {
            downloadBg.setBackground(this.P1);
        }
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onReady() {
        super.onReady();
        if (this.L0) {
            this.P0.setVisibility(8);
        }
        this.y2 = true;
        setText(this.L1);
        TextView downloadTv = getDownloadTv();
        if (downloadTv != null) {
            downloadTv.setTextColor(this.y1);
        }
        TextView textView = this.g1;
        if (textView != null) {
            textView.setTextColor(this.C1);
        }
        setDownloadSubtitle(this.H1);
        q2();
        View downloadBg = getDownloadBg();
        if (downloadBg != null) {
            downloadBg.setBackground(this.P1);
        }
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onUpdate() {
        String subText;
        Integer numValueOf;
        IUniversalBtnConfig iUniversalBtnConfig;
        IUniversalBtnConfig iUniversalBtnConfig2;
        IUniversalBtnConfig iUniversalBtnConfig3;
        IUniversalBtnConfig iUniversalBtnConfig4;
        IUniversalBtnConfig iUniversalBtnConfig5;
        String subText2;
        IUniversalBtnConfig iUniversalBtnConfig6;
        super.onUpdate();
        if (this.L0) {
            this.P0.setVisibility(8);
        }
        this.y2 = true;
        if (DownloadView.T1(this.x1)) {
            setText(this.x1);
        } else {
            setText(C826900WPd.LJIIJ(getUpdateText()));
        }
        NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle = this.p2;
        Integer numValueOf2 = null;
        if (newBottomDetailDownloadViewStyle != null && (iUniversalBtnConfig6 = newBottomDetailDownloadViewStyle.LJI) != null) {
            subText = iUniversalBtnConfig6.getSubText(getContext());
        } else {
            subText = null;
        }
        if (DownloadView.T1(subText)) {
            NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle2 = this.p2;
            if (newBottomDetailDownloadViewStyle2 != null && (iUniversalBtnConfig5 = newBottomDetailDownloadViewStyle2.LJI) != null && (subText2 = iUniversalBtnConfig5.getSubText(getContext())) != null) {
                setDownloadSubtitle(subText2);
            }
        } else {
            setDownloadSubtitle(this.H1);
        }
        NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle3 = this.p2;
        if (newBottomDetailDownloadViewStyle3 != null && (iUniversalBtnConfig4 = newBottomDetailDownloadViewStyle3.LJI) != null) {
            numValueOf = Integer.valueOf(iUniversalBtnConfig4.getMainTextColor(getContext()));
        } else {
            numValueOf = null;
        }
        if (f2(numValueOf)) {
            NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle4 = this.p2;
            if (newBottomDetailDownloadViewStyle4 != null && (iUniversalBtnConfig3 = newBottomDetailDownloadViewStyle4.LJI) != null) {
                int mainTextColor = iUniversalBtnConfig3.getMainTextColor(getContext());
                TextView downloadTv = getDownloadTv();
                if (downloadTv != null) {
                    downloadTv.setTextColor(mainTextColor);
                }
            }
        } else {
            TextView downloadTv2 = getDownloadTv();
            if (downloadTv2 != null) {
                downloadTv2.setTextColor(this.y1);
            }
        }
        NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle5 = this.p2;
        if (newBottomDetailDownloadViewStyle5 != null && (iUniversalBtnConfig2 = newBottomDetailDownloadViewStyle5.LJI) != null) {
            numValueOf2 = Integer.valueOf(iUniversalBtnConfig2.getSubTextColor(getContext()));
        }
        if (f2(numValueOf2)) {
            NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle6 = this.p2;
            if (newBottomDetailDownloadViewStyle6 != null && (iUniversalBtnConfig = newBottomDetailDownloadViewStyle6.LJI) != null) {
                int subTextColor = iUniversalBtnConfig.getSubTextColor(getContext());
                TextView textView = this.g1;
                if (textView != null) {
                    textView.setTextColor(subTextColor);
                }
            }
        } else {
            TextView textView2 = this.g1;
            if (textView2 != null) {
                textView2.setTextColor(this.y1);
            }
        }
        View downloadBg = getDownloadBg();
        if (downloadBg != null) {
            downloadBg.setBackground(this.b2);
        }
    }

    public final void setDownloadBtnInstalledText(int i) {
        setInstalledText(i);
    }

    public final void setDownloadedTxt(int i) {
        setDownloadedText(i);
    }

    public final void setSingleBtn(boolean z) {
        this.H0 = z;
    }

    public final void setDownloadStartListener(InterfaceC19603011g1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.x2 = listener;
    }

    public final void setDownloadingTextPrefix(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.g2 = text;
    }

    public static boolean f2(Integer num) {
        if (num != null && num.intValue() != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJIJJ(int i) {
        super.LJIJJ(i);
        if (!this.v2) {
            this.v2 = true;
        }
    }

    public final void setDownloadSubtitle(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.g1;
        if (textView != null) {
            textView.setText(text);
        }
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onError(int i) {
        super.onError(i);
        if (this.L0) {
            this.P0.setVisibility(0);
        }
        this.y2 = false;
        TextView downloadTv = getDownloadTv();
        if (downloadTv != null) {
            downloadTv.setTextColor(this.y1);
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.NewBottomDetailDownloadView", "com_bytedance_android_gamecp_business_gamedetail_view_NewBottomDetailDownloadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJI(String str) {
        Integer numValueOf;
        String subText;
        IUniversalBtnConfig iUniversalBtnConfig;
        IUniversalBtnConfig iUniversalBtnConfig2;
        IUniversalBtnConfig iUniversalBtnConfig3;
        String subText2;
        IUniversalBtnConfig iUniversalBtnConfig4;
        String str2;
        IUniversalBtnConfig iUniversalBtnConfig5;
        IUniversalBtnConfig iUniversalBtnConfig6;
        super.LJJI(str);
        if (this.L0) {
            this.P0.setVisibility(0);
        }
        this.y2 = false;
        NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle = this.p2;
        Integer numValueOf2 = null;
        if (newBottomDetailDownloadViewStyle != null && (iUniversalBtnConfig6 = newBottomDetailDownloadViewStyle.LJ) != null) {
            numValueOf = Integer.valueOf(iUniversalBtnConfig6.getMainTextColor(getContext()));
        } else {
            numValueOf = null;
        }
        if (f2(numValueOf)) {
            NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle2 = this.p2;
            if (newBottomDetailDownloadViewStyle2 != null && (iUniversalBtnConfig5 = newBottomDetailDownloadViewStyle2.LJ) != null) {
                int mainTextColor = iUniversalBtnConfig5.getMainTextColor(getContext());
                TextView downloadTv = getDownloadTv();
                if (downloadTv != null) {
                    downloadTv.setTextColor(mainTextColor);
                }
            }
        } else {
            TextView downloadTv2 = getDownloadTv();
            if (downloadTv2 != null) {
                downloadTv2.setTextColor(this.y1);
            }
        }
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        if (AirCompressManager.LJJIIJ(null, str)) {
            C19545211Sd mDownloadInfo = getMDownloadInfo();
            if (mDownloadInfo != null) {
                str2 = mDownloadInfo.LJIIJ;
            } else {
                str2 = null;
            }
            AirCompressManager.LJJIJIIJIL(str2, new IAirCompressListener() { // from class: X.11g0
                @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                public final void LIZIZ(double d) {
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                public final void onAirCompressFailed() {
                    this.LIZ.setCurrentProgress(0);
                    this.LIZ.onError(0);
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                public final void LIZ(int i) {
                    this.LIZ.h2();
                }
            });
        } else {
            h2();
        }
        NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle3 = this.p2;
        if (newBottomDetailDownloadViewStyle3 != null && (iUniversalBtnConfig4 = newBottomDetailDownloadViewStyle3.LJ) != null) {
            subText = iUniversalBtnConfig4.getSubText(getContext());
        } else {
            subText = null;
        }
        if (DownloadView.T1(subText)) {
            NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle4 = this.p2;
            if (newBottomDetailDownloadViewStyle4 != null && (iUniversalBtnConfig3 = newBottomDetailDownloadViewStyle4.LJ) != null && (subText2 = iUniversalBtnConfig3.getSubText(getContext())) != null) {
                setDownloadSubtitle(subText2);
            }
        } else {
            setDownloadSubtitle(this.H1);
        }
        q2();
        NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle5 = this.p2;
        if (newBottomDetailDownloadViewStyle5 != null && (iUniversalBtnConfig2 = newBottomDetailDownloadViewStyle5.LJ) != null) {
            numValueOf2 = Integer.valueOf(iUniversalBtnConfig2.getSubTextColor(getContext()));
        }
        if (f2(numValueOf2)) {
            NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle6 = this.p2;
            if (newBottomDetailDownloadViewStyle6 != null && (iUniversalBtnConfig = newBottomDetailDownloadViewStyle6.LJ) != null) {
                int subTextColor = iUniversalBtnConfig.getSubTextColor(getContext());
                TextView textView = this.g1;
                if (textView != null) {
                    textView.setTextColor(subTextColor);
                }
            }
        } else {
            TextView textView2 = this.g1;
            if (textView2 != null) {
                textView2.setTextColor(this.y1);
            }
        }
        View downloadBg = getDownloadBg();
        if (downloadBg != null) {
            downloadBg.setBackground(this.T1);
        }
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onInstalled(InstalledFinishData installedFinishData) {
        Integer numValueOf;
        IUniversalBtnConfig iUniversalBtnConfig;
        String subText;
        IUniversalBtnConfig iUniversalBtnConfig2;
        IUniversalBtnConfig iUniversalBtnConfig3;
        IUniversalBtnConfig iUniversalBtnConfig4;
        Intrinsics.checkNotNullParameter(installedFinishData, "installedFinishData");
        super.onInstalled(installedFinishData);
        if (this.L0) {
            this.P0.setVisibility(8);
        }
        if (DownloadView.T1(this.v1)) {
            setText(this.v1);
        } else if (this.u2) {
            setText(C826900WPd.LJIIJ(getInstalledText()));
        } else {
            setText(C826900WPd.LJIIJ(R.string.__res_0x7f113462));
        }
        NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle = this.p2;
        String subText2 = null;
        if (newBottomDetailDownloadViewStyle != null && (iUniversalBtnConfig4 = newBottomDetailDownloadViewStyle.LJFF) != null) {
            numValueOf = Integer.valueOf(iUniversalBtnConfig4.getMainTextColor(getContext()));
        } else {
            numValueOf = null;
        }
        if (f2(numValueOf)) {
            NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle2 = this.p2;
            if (newBottomDetailDownloadViewStyle2 != null && (iUniversalBtnConfig3 = newBottomDetailDownloadViewStyle2.LJFF) != null) {
                int mainTextColor = iUniversalBtnConfig3.getMainTextColor(getContext());
                TextView downloadTv = getDownloadTv();
                if (downloadTv != null) {
                    downloadTv.setTextColor(mainTextColor);
                }
            }
        } else {
            TextView downloadTv2 = getDownloadTv();
            if (downloadTv2 != null) {
                downloadTv2.setTextColor(this.y1);
            }
        }
        NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle3 = this.p2;
        if (newBottomDetailDownloadViewStyle3 != null && (iUniversalBtnConfig2 = newBottomDetailDownloadViewStyle3.LJFF) != null) {
            subText2 = iUniversalBtnConfig2.getSubText(getContext());
        }
        if (DownloadView.T1(subText2)) {
            NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle4 = this.p2;
            if (newBottomDetailDownloadViewStyle4 != null && (iUniversalBtnConfig = newBottomDetailDownloadViewStyle4.LJFF) != null && (subText = iUniversalBtnConfig.getSubText(getContext())) != null) {
                setDownloadSubtitle(subText);
            }
        } else {
            setDownloadSubtitle(this.H1);
        }
        q2();
        View downloadBg = getDownloadBg();
        if (downloadBg != null) {
            downloadBg.setBackground(this.V1);
        }
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJLIIIJJI(ProgressData progressData) {
        Integer numValueOf;
        String subText;
        IUniversalBtnConfig iUniversalBtnConfig;
        IUniversalBtnConfig iUniversalBtnConfig2;
        IUniversalBtnConfig iUniversalBtnConfig3;
        String subText2;
        IUniversalBtnConfig iUniversalBtnConfig4;
        IUniversalBtnConfig iUniversalBtnConfig5;
        IUniversalBtnConfig iUniversalBtnConfig6;
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        super.LJJLIIIJJI(progressData);
        NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle = this.p2;
        Integer numValueOf2 = null;
        if (newBottomDetailDownloadViewStyle != null && (iUniversalBtnConfig6 = newBottomDetailDownloadViewStyle.LIZJ) != null) {
            numValueOf = Integer.valueOf(iUniversalBtnConfig6.getMainTextColor(getContext()));
        } else {
            numValueOf = null;
        }
        if (f2(numValueOf)) {
            NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle2 = this.p2;
            if (newBottomDetailDownloadViewStyle2 != null && (iUniversalBtnConfig5 = newBottomDetailDownloadViewStyle2.LIZJ) != null) {
                int mainTextColor = iUniversalBtnConfig5.getMainTextColor(getContext());
                TextView downloadTv = getDownloadTv();
                if (downloadTv != null) {
                    downloadTv.setTextColor(mainTextColor);
                }
            }
        } else {
            TextView downloadTv2 = getDownloadTv();
            if (downloadTv2 != null) {
                downloadTv2.setTextColor(this.y1);
            }
        }
        if (!DownloadView.T1(this.g2)) {
            String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f11353d);
            Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
            this.g2 = strLJIIJ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.g2);
        sb.append(' ');
        sb.append(getCurrentProgress());
        sb.append('%');
        setText(StringBuilderCache.release(sb));
        if (this.L0) {
            this.P0.setVisibility(0);
            if (this.y2) {
                this.y2 = false;
                this.V0.setAlpha(0.3f);
                this.V0.setVisibility(0);
                this.b1.setVisibility(8);
                ObjectAnimator objectAnimator = this.G2;
                if (objectAnimator != null && objectAnimator.isRunning()) {
                    ObjectAnimator objectAnimator2 = this.G2;
                    Intrinsics.checkNotNull(objectAnimator2);
                    objectAnimator2.cancel();
                    g2();
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.V0, "alpha", 0.3f, 1.0f);
                this.G2 = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(250L);
                objectAnimatorOfFloat.start();
                Runnable runnable = new Runnable() { // from class: X.0lIM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final NewBottomDetailDownloadView newBottomDetailDownloadView = this.a;
                        newBottomDetailDownloadView.C2 = null;
                        AnimatorSet animatorSet = newBottomDetailDownloadView.H2;
                        if (animatorSet != null && animatorSet.isRunning()) {
                            AnimatorSet animatorSet2 = newBottomDetailDownloadView.H2;
                            Intrinsics.checkNotNull(animatorSet2);
                            animatorSet2.cancel();
                        }
                        float height = newBottomDetailDownloadView.V0.getHeight();
                        if (height <= 0.0f) {
                            newBottomDetailDownloadView.g2();
                            return;
                        }
                        newBottomDetailDownloadView.V0.setTranslationY(0.0f);
                        newBottomDetailDownloadView.V0.setAlpha(1.0f);
                        newBottomDetailDownloadView.V0.setVisibility(0);
                        newBottomDetailDownloadView.b1.setTranslationY(height);
                        newBottomDetailDownloadView.b1.setAlpha(0.0f);
                        newBottomDetailDownloadView.b1.setVisibility(0);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(newBottomDetailDownloadView.V0, "translationY", 0.0f, -height);
                        objectAnimatorOfFloat2.setDuration(600L);
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(newBottomDetailDownloadView.b1, "translationY", height, 0.0f);
                        objectAnimatorOfFloat3.setDuration(600L);
                        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(newBottomDetailDownloadView.V0, "alpha", 1.0f, 0.0f);
                        objectAnimatorOfFloat4.setDuration(300L);
                        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(newBottomDetailDownloadView.b1, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat5.setDuration(400L);
                        objectAnimatorOfFloat5.setStartDelay(200L);
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        newBottomDetailDownloadView.H2 = animatorSet3;
                        animatorSet3.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0lIN
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                NewBottomDetailDownloadView newBottomDetailDownloadView2 = newBottomDetailDownloadView;
                                newBottomDetailDownloadView2.H2 = null;
                                newBottomDetailDownloadView2.g2();
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                NewBottomDetailDownloadView newBottomDetailDownloadView2 = newBottomDetailDownloadView;
                                newBottomDetailDownloadView2.H2 = null;
                                newBottomDetailDownloadView2.g2();
                            }
                        });
                        animatorSet3.start();
                    }
                };
                this.C2 = runnable;
                TimonTransmit.android_view_View_postDelayed(this, runnable, 2000L);
            }
        }
        NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle3 = this.p2;
        if (newBottomDetailDownloadViewStyle3 != null && (iUniversalBtnConfig4 = newBottomDetailDownloadViewStyle3.LIZJ) != null) {
            subText = iUniversalBtnConfig4.getSubText(getContext());
        } else {
            subText = null;
        }
        if (DownloadView.T1(subText)) {
            NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle4 = this.p2;
            if (newBottomDetailDownloadViewStyle4 != null && (iUniversalBtnConfig3 = newBottomDetailDownloadViewStyle4.LIZJ) != null && (subText2 = iUniversalBtnConfig3.getSubText(getContext())) != null) {
                setDownloadSubtitle(subText2);
            }
        } else {
            setDownloadSubtitle(this.H1);
        }
        TextView textView = this.g1;
        if (textView != null) {
            textView.setVisibility(8);
        }
        NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle5 = this.p2;
        if (newBottomDetailDownloadViewStyle5 != null && (iUniversalBtnConfig2 = newBottomDetailDownloadViewStyle5.LIZJ) != null) {
            numValueOf2 = Integer.valueOf(iUniversalBtnConfig2.getSubTextColor(getContext()));
        }
        if (f2(numValueOf2)) {
            NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle6 = this.p2;
            if (newBottomDetailDownloadViewStyle6 != null && (iUniversalBtnConfig = newBottomDetailDownloadViewStyle6.LIZJ) != null) {
                int subTextColor = iUniversalBtnConfig.getSubTextColor(getContext());
                TextView textView2 = this.g1;
                if (textView2 != null) {
                    textView2.setTextColor(subTextColor);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView3 = this.g1;
        if (textView3 == null) {
            return;
        }
        textView3.setTextColor(this.y1);
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJLIIIIJ(ProgressData progressData) {
        String subText;
        Integer numValueOf;
        Integer numValueOf2;
        String str;
        boolean z;
        boolean z2;
        String str2;
        boolean z3;
        boolean z4;
        String string;
        C19542011Qx c19542011Qx;
        CharSequence text;
        IUniversalBtnConfig iUniversalBtnConfig;
        IUniversalBtnConfig iUniversalBtnConfig2;
        IUniversalBtnConfig iUniversalBtnConfig3;
        IUniversalBtnConfig iUniversalBtnConfig4;
        IUniversalBtnConfig iUniversalBtnConfig5;
        String subText2;
        IUniversalBtnConfig iUniversalBtnConfig6;
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        super.LJJLIIIIJ(progressData);
        if (DownloadView.T1(this.p1)) {
            setText(this.p1);
        } else {
            setText(C826900WPd.LJIIJ(getPauseText()));
        }
        NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle = this.p2;
        Long lValueOf = null;
        if (newBottomDetailDownloadViewStyle != null && (iUniversalBtnConfig6 = newBottomDetailDownloadViewStyle.LIZLLL) != null) {
            subText = iUniversalBtnConfig6.getSubText(getContext());
        } else {
            subText = null;
        }
        if (DownloadView.T1(subText)) {
            NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle2 = this.p2;
            if (newBottomDetailDownloadViewStyle2 != null && (iUniversalBtnConfig5 = newBottomDetailDownloadViewStyle2.LIZLLL) != null && (subText2 = iUniversalBtnConfig5.getSubText(getContext())) != null) {
                setDownloadSubtitle(subText2);
            }
        } else {
            setDownloadSubtitle(this.H1);
        }
        q2();
        NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle3 = this.p2;
        if (newBottomDetailDownloadViewStyle3 != null && (iUniversalBtnConfig4 = newBottomDetailDownloadViewStyle3.LIZLLL) != null) {
            numValueOf = Integer.valueOf(iUniversalBtnConfig4.getMainTextColor(getContext()));
        } else {
            numValueOf = null;
        }
        if (f2(numValueOf)) {
            NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle4 = this.p2;
            if (newBottomDetailDownloadViewStyle4 != null && (iUniversalBtnConfig3 = newBottomDetailDownloadViewStyle4.LIZLLL) != null) {
                int mainTextColor = iUniversalBtnConfig3.getMainTextColor(getContext());
                TextView downloadTv = getDownloadTv();
                if (downloadTv != null) {
                    downloadTv.setTextColor(mainTextColor);
                }
            }
        } else {
            TextView downloadTv2 = getDownloadTv();
            if (downloadTv2 != null) {
                downloadTv2.setTextColor(this.y1);
            }
        }
        NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle5 = this.p2;
        if (newBottomDetailDownloadViewStyle5 != null && (iUniversalBtnConfig2 = newBottomDetailDownloadViewStyle5.LIZLLL) != null) {
            numValueOf2 = Integer.valueOf(iUniversalBtnConfig2.getSubTextColor(getContext()));
        } else {
            numValueOf2 = null;
        }
        if (f2(numValueOf2)) {
            NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle6 = this.p2;
            if (newBottomDetailDownloadViewStyle6 != null && (iUniversalBtnConfig = newBottomDetailDownloadViewStyle6.LIZLLL) != null) {
                int subTextColor = iUniversalBtnConfig.getSubTextColor(getContext());
                TextView textView = this.g1;
                if (textView != null) {
                    textView.setTextColor(subTextColor);
                }
            }
        } else {
            TextView textView2 = this.g1;
            if (textView2 != null) {
                textView2.setTextColor(this.y1);
            }
        }
        C11S9 value = C11S6.LIZ.getValue();
        C19545211Sd mDownloadInfo = getMDownloadInfo();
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
                TextView downloadTv3 = getDownloadTv();
                if (downloadTv3 == null || (text = downloadTv3.getText()) == null || (string = text.toString()) == null) {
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
            this.y2 = false;
            ObjectAnimator objectAnimator = this.G2;
            if (objectAnimator != null && objectAnimator.isRunning()) {
                ObjectAnimator objectAnimator2 = this.G2;
                Intrinsics.checkNotNull(objectAnimator2);
                objectAnimator2.cancel();
            }
            Runnable runnable = this.C2;
            if (runnable != null) {
                TimonTransmit.android_view_View_removeCallbacks(this, runnable);
                Runnable runnable2 = this.C2;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            }
            AnimatorSet animatorSet = this.H2;
            if (animatorSet != null && animatorSet.isRunning()) {
                return;
            }
            g2();
        }
    }

    public final void setUIConfig(NewBottomDetailDownloadViewStyle config) {
        String mainText;
        String mainText2;
        String mainText3;
        String mainText4;
        String mainText5;
        String mainText6;
        Intrinsics.checkNotNullParameter(config, "config");
        this.p2 = config;
        this.u2 = config.LJIIJ;
        if (DownloadView.T1(config.LIZIZ.getMainText(getContext()))) {
            this.L1 = config.LIZIZ.getMainText(getContext());
        } else if (this.u2) {
            String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f113461);
            Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
            this.L1 = strLJIIJ;
        }
        if (DownloadView.T1(config.LIZIZ.getSubText(getContext()))) {
            this.H1 = config.LIZIZ.getSubText(getContext());
        }
        if (f2(Integer.valueOf(config.LIZIZ.getMainTextColor(getContext())))) {
            this.y1 = config.LIZIZ.getMainTextColor(getContext());
        }
        if (f2(Integer.valueOf(config.LIZIZ.getSubTextColor(getContext())))) {
            this.C1 = config.LIZIZ.getSubTextColor(getContext());
        }
        setUnSupportText(config.LJIIIZ.getMainText(getContext()));
        setUnSupportColor(config.LJIIIZ.getMainTextColor(getContext()));
        IUniversalBtnConfig iUniversalBtnConfig = config.LJ;
        String mainText7 = null;
        if (iUniversalBtnConfig != null) {
            mainText = iUniversalBtnConfig.getMainText(getContext());
        } else {
            mainText = null;
        }
        this.u1 = String.valueOf(mainText);
        IUniversalBtnConfig iUniversalBtnConfig2 = config.LJI;
        if (iUniversalBtnConfig2 != null) {
            mainText2 = iUniversalBtnConfig2.getMainText(getContext());
        } else {
            mainText2 = null;
        }
        this.x1 = String.valueOf(mainText2);
        IUniversalBtnConfig iUniversalBtnConfig3 = config.LJFF;
        if (iUniversalBtnConfig3 != null) {
            mainText3 = iUniversalBtnConfig3.getMainText(getContext());
        } else {
            mainText3 = null;
        }
        this.v1 = String.valueOf(mainText3);
        IUniversalBtnConfig iUniversalBtnConfig4 = config.LIZLLL;
        if (iUniversalBtnConfig4 != null) {
            mainText4 = iUniversalBtnConfig4.getMainText(getContext());
        } else {
            mainText4 = null;
        }
        this.p1 = String.valueOf(mainText4);
        IUniversalBtnConfig iUniversalBtnConfig5 = config.LIZJ;
        if (iUniversalBtnConfig5 != null) {
            mainText5 = iUniversalBtnConfig5.getMainText(getContext());
        } else {
            mainText5 = null;
        }
        this.g2 = String.valueOf(mainText5);
        IUniversalBtnConfig iUniversalBtnConfig6 = config.LJII;
        if (iUniversalBtnConfig6 != null) {
            mainText6 = iUniversalBtnConfig6.getMainText(getContext());
        } else {
            mainText6 = null;
        }
        setErrorTextFromServer(String.valueOf(mainText6));
        IUniversalBtnConfig iUniversalBtnConfig7 = config.LJIIIIZZ;
        if (iUniversalBtnConfig7 != null) {
            mainText7 = iUniversalBtnConfig7.getMainText(getContext());
        }
        setWaitWifiTextFromServer(String.valueOf(mainText7));
        TextView downloadTv = getDownloadTv();
        if (downloadTv != null) {
            downloadTv.setTextColor(this.y1);
        }
        TextView textView = this.g1;
        if (textView != null) {
            textView.setTextColor(this.C1);
        }
        TextView downloadTv2 = getDownloadTv();
        if (downloadTv2 != null) {
            C2199608cp.LIZ(LivePhotoEditExperiments.DEFAULT, downloadTv2);
        }
        ProgressBar downloadPb = getDownloadPb();
        if (downloadPb != null) {
            downloadPb.setProgressDrawable(config.getProgressDrawable());
        }
        IUniversalBtnConfig iUniversalBtnConfig8 = config.LIZIZ;
        if (iUniversalBtnConfig8 != null) {
            int background = iUniversalBtnConfig8.getBackground(getContext());
            if (f2(Integer.valueOf(background))) {
                Drawable drawableMutate = getContext().getResources().getDrawable(getReadyBg()).mutate();
                Intrinsics.checkNotNull(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                GradientDrawable gradientDrawable = (GradientDrawable) drawableMutate;
                gradientDrawable.setColor(background);
                this.P1 = gradientDrawable;
            }
        }
        Drawable drawable = this.P1;
        this.T1 = drawable;
        this.V1 = drawable;
        this.b2 = drawable;
        IUniversalBtnConfig iUniversalBtnConfig9 = config.LJ;
        if (iUniversalBtnConfig9 != null) {
            int background2 = iUniversalBtnConfig9.getBackground(getContext());
            if (f2(Integer.valueOf(background2))) {
                Drawable drawableMutate2 = getContext().getResources().getDrawable(getReadyBg()).mutate();
                Intrinsics.checkNotNull(drawableMutate2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                GradientDrawable gradientDrawable2 = (GradientDrawable) drawableMutate2;
                gradientDrawable2.setColor(background2);
                this.T1 = gradientDrawable2;
            }
        }
        IUniversalBtnConfig iUniversalBtnConfig10 = config.LJFF;
        if (iUniversalBtnConfig10 != null) {
            int background3 = iUniversalBtnConfig10.getBackground(getContext());
            if (f2(Integer.valueOf(background3))) {
                Drawable drawableMutate3 = getContext().getResources().getDrawable(getReadyBg()).mutate();
                Intrinsics.checkNotNull(drawableMutate3, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                GradientDrawable gradientDrawable3 = (GradientDrawable) drawableMutate3;
                gradientDrawable3.setColor(background3);
                this.V1 = gradientDrawable3;
            }
        }
        IUniversalBtnConfig iUniversalBtnConfig11 = config.LJI;
        if (iUniversalBtnConfig11 != null) {
            int background4 = iUniversalBtnConfig11.getBackground(getContext());
            if (f2(Integer.valueOf(background4))) {
                Drawable drawableMutate4 = getContext().getResources().getDrawable(getReadyBg()).mutate();
                Intrinsics.checkNotNull(drawableMutate4, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                GradientDrawable gradientDrawable4 = (GradientDrawable) drawableMutate4;
                gradientDrawable4.setColor(background4);
                this.b2 = gradientDrawable4;
            }
        }
        IUniversalBtnConfig iUniversalBtnConfig12 = config.LJIIIZ;
        if (iUniversalBtnConfig12 != null) {
            int background5 = iUniversalBtnConfig12.getBackground(getContext());
            if (f2(Integer.valueOf(background5))) {
                Drawable drawableMutate5 = getContext().getResources().getDrawable(getUnSupportBg()).mutate();
                Intrinsics.checkNotNull(drawableMutate5, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                GradientDrawable gradientDrawable5 = (GradientDrawable) drawableMutate5;
                gradientDrawable5.setColor(background5);
                setUnSupportBgFromServer(gradientDrawable5);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewBottomDetailDownloadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewBottomDetailDownloadView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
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
        this.p1 = "";
        this.u1 = "";
        this.v1 = "";
        this.x1 = "";
        this.y1 = C826900WPd.LIZJ(R.color.white);
        this.C1 = C826900WPd.LIZJ(R.color.white);
        this.H1 = "";
        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f11344c);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
        this.L1 = strLJIIJ;
        Drawable drawableLJFF = C826900WPd.LJFF(R.drawable.__res_0x7f082285);
        Intrinsics.checkNotNullExpressionValue(drawableLJFF, "getDrawable(...)");
        this.P1 = drawableLJFF;
        this.T1 = drawableLJFF;
        this.V1 = drawableLJFF;
        this.b2 = drawableLJFF;
        String string = context.getResources().getString(R.string.__res_0x7f11353d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.g2 = string;
    }
}
