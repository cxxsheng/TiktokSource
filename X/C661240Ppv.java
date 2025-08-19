package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.AbsSeekBar;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.livesdk.widget.SeekBarWithProgress;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ppv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C661240Ppv extends LinearLayout {
    public final Lazy a;
    public final Lazy b;

    public final SeekBarWithProgress getVolumeSeekBar() {
        return (SeekBarWithProgress) this.b.getValue();
    }

    public final TextView getVolumeTitle() {
        return (TextView) this.a.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SeekBarWithProgress volumeSeekBar = getVolumeSeekBar();
        if (volumeSeekBar != null) {
            volumeSeekBar.c = null;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.tun.tuningvolume.v.TuningVolumeItemView", "com_bytedance_android_live_ktv_common_tuningpanel_tuningvolume_view_TuningVolumeItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C661240Ppv(final InterfaceC661260Ppx tuningVolumeItemViewCallback, Context context, boolean z, int i) throws Throwable {
        TextView volumeTitle;
        super(context, null, 0);
        z = (i & 16) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(tuningVolumeItemViewCallback, "tuningVolumeItemViewCallback");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 134));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 133));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3dc1, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -2));
        setOrientation(0);
        setGravity(17);
        setPadding(C1621630sBy.LIZJ(16.0f), C1621630sBy.LIZJ(18.0f), C1621630sBy.LIZJ(16.0f), C1621630sBy.LIZJ(0.0f));
        TextView volumeTitle2 = getVolumeTitle();
        if (volumeTitle2 != null) {
            volumeTitle2.setText(tuningVolumeItemViewCallback.LIZ());
        }
        if (z && (volumeTitle = getVolumeTitle()) != null) {
            volumeTitle.setTextSize(13.0f);
        }
        SeekBarWithProgress volumeSeekBar = getVolumeSeekBar();
        if (volumeSeekBar != null) {
            volumeSeekBar.setSeekBarProgressTvColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"));
        }
        SeekBarWithProgress volumeSeekBar2 = getVolumeSeekBar();
        if (volumeSeekBar2 != null) {
            volumeSeekBar2.setThumbColor(KtvOrderSongThemeManager.LIZ(KtvOrderSongThemeManager.LJIJ));
        }
        SeekBarWithProgress volumeSeekBar3 = getVolumeSeekBar();
        if (volumeSeekBar3 != null) {
            Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(KtvOrderSongThemeManager.LIZ(KtvOrderSongThemeManager.LJIJJLI));
            Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI, "getDrawable(...)");
            volumeSeekBar3.setProgressBarDrawable(drawableLJIIJJI);
        }
        SeekBarWithProgress volumeSeekBar4 = getVolumeSeekBar();
        if (volumeSeekBar4 != null) {
            int iLIZJ = tuningVolumeItemViewCallback.LIZJ();
            volumeSeekBar4.e = iLIZJ;
            volumeSeekBar4.f = true;
            ((AbsSeekBar) volumeSeekBar4.LIZ(R.id.xm2)).setMax(iLIZJ);
        }
        SeekBarWithProgress volumeSeekBar5 = getVolumeSeekBar();
        if (volumeSeekBar5 != null) {
            volumeSeekBar5.setInterceptCallBack(tuningVolumeItemViewCallback.LIZIZ());
        }
        SeekBarWithProgress volumeSeekBar6 = getVolumeSeekBar();
        if (volumeSeekBar6 != null) {
            volumeSeekBar6.LIZJ(tuningVolumeItemViewCallback.LIZLLL());
        }
        SeekBarWithProgress volumeSeekBar7 = getVolumeSeekBar();
        if (volumeSeekBar7 != null) {
            volumeSeekBar7.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0Ppy
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStopTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i2, boolean z2) {
                    tuningVolumeItemViewCallback.onProgressChanged(i2);
                }
            });
        }
    }
}
