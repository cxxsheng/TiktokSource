package com.bytedance.android.gamecp.business.gamedetail.view;

import X.C0XNL;
import X.C19602811fz;
import X.C826900WPd;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.business.download.DownloadView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class TitleDownloadView extends DownloadView {
    public C19602811fz H0;
    public int L0;

    @Override // com.bytedance.android.gamecp.business.download.DownloadView
    public int getLayoutId() {
        return R.layout.__res_0x7f0d13fb;
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJI(String str) {
        int i;
        super.LJJI(str);
        TextView downloadTv = getDownloadTv();
        if (downloadTv != null) {
            C19602811fz c19602811fz = this.H0;
            if (c19602811fz != null) {
                i = c19602811fz.LIZLLL;
            } else {
                i = R.color.white;
            }
            downloadTv.setTextColor(C826900WPd.LIZJ(i));
        }
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJLIIIIJ(ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        super.LJJLIIIIJ(progressData);
        TextView downloadTv = getDownloadTv();
        if (downloadTv != null) {
            downloadTv.setTextColor(this.L0);
        }
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onError(int i) {
        int i2;
        super.onError(i);
        TextView downloadTv = getDownloadTv();
        if (downloadTv != null) {
            C19602811fz c19602811fz = this.H0;
            if (c19602811fz != null) {
                i2 = c19602811fz.LIZLLL;
            } else {
                i2 = R.color.white;
            }
            downloadTv.setTextColor(C826900WPd.LIZJ(i2));
        }
    }

    @Override // com.bytedance.android.gamecp.business.download.DownloadView, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJLIIIJJI(ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        super.LJJLIIIJJI(progressData);
        TextView downloadTv = getDownloadTv();
        if (downloadTv != null) {
            downloadTv.setTextColor(this.L0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getCurrentProgress());
        sb.append('%');
        setText(StringBuilderCache.release(sb));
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.TitleDownloadView", "com_bytedance_android_gamecp_business_gamedetail_view_TitleDownloadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setUIStyle(C19602811fz style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.H0 = style;
        setReadyBg(style.LIZ);
        setDownloadingBg(style.LIZIZ);
        ProgressBar downloadPb = getDownloadPb();
        if (downloadPb != null) {
            downloadPb.setProgressDrawable(C826900WPd.LJFF(style.LIZJ));
        }
        TextView downloadTv = getDownloadTv();
        if (downloadTv != null) {
            downloadTv.setTextColor(C826900WPd.LIZJ(style.LIZLLL));
        }
        TextView downloadTv2 = getDownloadTv();
        if (downloadTv2 != null) {
            downloadTv2.setTypeface(Typeface.defaultFromStyle(style.LJI));
        }
        View downloadBg = getDownloadBg();
        if (downloadBg != null) {
            downloadBg.setBackgroundResource(getReadyBg());
        }
        setUnSupportBg(style.LJ);
        setUnSupportColor(C826900WPd.LIZJ(style.LJFF));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TitleDownloadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleDownloadView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setReadyText(R.string.__res_0x7f11344c);
        setReadyBg(R.drawable.__res_0x7f082284);
        setPauseText(R.string.__res_0x7f1197b4);
        setInstalledText(R.string.__res_0x7f1197b3);
        setDownloadingBg(R.drawable.__res_0x7f082286);
        ProgressBar downloadPb = getDownloadPb();
        if (downloadPb != null) {
            downloadPb.setProgressDrawable(C826900WPd.LJFF(R.drawable.__res_0x7f0821f9));
        }
        setUnSupportBg(R.drawable.__res_0x7f082176);
        setUnSupportText(C826900WPd.LJIIJ(R.string.__res_0x7f11344c));
        this.L0 = C826900WPd.LIZJ(R.color.__res_0x7f060ce8);
    }
}
