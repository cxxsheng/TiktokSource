package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.mix.loading.entity.CustomLoadingConfig;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0wOe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783250wOe extends FrameLayout {
    public CustomLoadingConfig a;
    public View b;
    public ImageView c;
    public ImageView d;
    public FrameLayout e;
    public ProgressBar f;
    public TextView g;
    public final int h;

    private final float getScaleXValue() {
        CustomLoadingConfig customLoadingConfig = this.a;
        CustomLoadingConfig customLoadingConfig2 = null;
        if (customLoadingConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            customLoadingConfig = null;
        }
        if (customLoadingConfig.getDesignWidth() == 0) {
            return 1.0f;
        }
        float f = getContext().getResources().getDisplayMetrics().widthPixels * 1.0f;
        CustomLoadingConfig customLoadingConfig3 = this.a;
        if (customLoadingConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
        } else {
            customLoadingConfig2 = customLoadingConfig3;
        }
        return f / C468440IIl.LIZ(customLoadingConfig2.getDesignWidth());
    }

    private final float getScaleYValue() {
        CustomLoadingConfig customLoadingConfig = this.a;
        CustomLoadingConfig customLoadingConfig2 = null;
        if (customLoadingConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            customLoadingConfig = null;
        }
        if (customLoadingConfig.getDesignHeight() == 0) {
            return 1.0f;
        }
        float f = getContext().getResources().getDisplayMetrics().heightPixels * 1.0f;
        CustomLoadingConfig customLoadingConfig3 = this.a;
        if (customLoadingConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
        } else {
            customLoadingConfig2 = customLoadingConfig3;
        }
        return f / C468440IIl.LIZ(customLoadingConfig2.getDesignHeight());
    }

    public final void setProgress(int i) {
        ProgressBar progressBar = this.f;
        if (progressBar != null) {
            progressBar.setProgress(RangesKt___RangesKt.coerceIn(i, 0, 100));
        }
    }

    public final void setProgressText(String str) {
        TextView textView = this.g;
        if (textView != null) {
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.mix1.loa5.w.CustomLoadingView", "com_minigame_merge_miniapp_mix_loading_widget_CustomLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1783250wOe(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white);
        this.h = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1f38, this, true);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jdt);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jvt);
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u2k);
        this.f = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.progress_bar);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._20__res_0x7f0abc58);
        setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:130:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0409  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.bdp.appbase.context.BdpAppContext r16, com.minigame.merge.miniapp.mix.loading.entity.CustomLoadingConfig r17) {
        /*
            Method dump skipped, instructions count: 1168
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1783250wOe.LIZ(com.bytedance.bdp.appbase.context.BdpAppContext, com.minigame.merge.miniapp.mix.loading.entity.CustomLoadingConfig):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00cb A[Catch: all -> 0x00d5, TRY_LEAVE, TryCatch #0 {all -> 0x00d5, blocks: (B:17:0x006f, B:21:0x00a6, B:23:0x00b4, B:25:0x00bb, B:27:0x00cb), top: B:46:0x006f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.bdp.appbase.context.BdpAppContext r10, android.widget.ImageView r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1783250wOe.LIZIZ(com.bytedance.bdp.appbase.context.BdpAppContext, android.widget.ImageView, java.lang.String):void");
    }
}
