package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.setting.SimpleZDanmakuSettingDialogFragment;
import com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener;
import com.bytedance.android.livesdk.widget.rangeseekbar.RangeSeekBar;
import com.bytedance.android.livesdk.widget.rangeseekbar.SeekBar;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rin, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1603540rin extends AbstractC1602330rgq {
    public TextView LIZJ;
    public RangeSeekBar LIZLLL;
    public TextView LJ;

    @Override // X.AbstractC1602330rgq
    public final void LJ() {
    }

    public abstract OnRangeChangedListener LJI();

    public abstract C1603550rio LJII();

    public abstract String LJIIIIZZ();

    public abstract void LJIIIZ();

    @Override // X.AbstractC1602330rgq
    public final void LIZLLL() {
        TextView textView = this.LIZJ;
        if (textView != null) {
            textView.setText(LJIIIIZZ());
        }
        LJIIIZ();
        RangeSeekBar rangeSeekBar = this.LIZLLL;
        if (rangeSeekBar != null) {
            rangeSeekBar.setOnRangeChangedListener(LJI());
        }
    }

    public final void LJIIJ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.LJ;
        if (textView != null) {
            textView.setText(text);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1603540rin(C1602310rgo danmakuSetting, SimpleZDanmakuSettingDialogFragment panelCallback) {
        super(danmakuSetting, panelCallback);
        Intrinsics.checkNotNullParameter(danmakuSetting, "danmakuSetting");
        Intrinsics.checkNotNullParameter(panelCallback, "panelCallback");
    }

    @Override // X.AbstractC1602330rgq
    public final void LIZJ(LayoutInflater inflater, ViewGroup viewGroup) throws Throwable {
        Resources resources;
        Resources resources2;
        Resources resources3;
        Resources resources4;
        Resources resources5;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ec4, viewGroup, true);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            this.LIZJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
            RangeSeekBar rangeSeekBar = (RangeSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tay);
            if (rangeSeekBar != null) {
                C1603550rio c1603550rioLJII = LJII();
                rangeSeekBar.setGravity(c1603550rioLJII.LIZ);
                rangeSeekBar.setSeekBarMode(c1603550rioLJII.LIZIZ);
                Context context = rangeSeekBar.getContext();
                if (context != null && (resources5 = context.getResources()) != null) {
                    rangeSeekBar.setProgressColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources5, c1603550rioLJII.LIZJ));
                }
                Context context2 = rangeSeekBar.getContext();
                if (context2 != null && (resources4 = context2.getResources()) != null) {
                    rangeSeekBar.setProgressDefaultColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources4, c1603550rioLJII.LIZLLL));
                }
                rangeSeekBar.setProgressHeight(UtilityKotlinExtentionsKt.LJIIJ(c1603550rioLJII.LJ));
                rangeSeekBar.setProgressRadius(UtilityKotlinExtentionsKt.LJIIIZ(c1603550rioLJII.LJFF));
                rangeSeekBar.setStepCircleStyle(c1603550rioLJII.LJI);
                Context context3 = rangeSeekBar.getContext();
                if (context3 != null && (resources3 = context3.getResources()) != null) {
                    rangeSeekBar.setStepsColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources3, c1603550rioLJII.LJII));
                }
                Context context4 = rangeSeekBar.getContext();
                if (context4 != null && (resources2 = context4.getResources()) != null) {
                    rangeSeekBar.setStepsCircleBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources2, c1603550rioLJII.LJIIIIZZ));
                }
                rangeSeekBar.setStepsHeight(UtilityKotlinExtentionsKt.LJIIIZ(c1603550rioLJII.LJIIIZ));
                rangeSeekBar.setStepsWidth(UtilityKotlinExtentionsKt.LJIIIZ(c1603550rioLJII.LJIIJ));
                Context context5 = rangeSeekBar.getContext();
                if (context5 != null && (resources = context5.getResources()) != null) {
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, c1603550rioLJII.LJIIJJI);
                    SeekBar leftSeekBar = rangeSeekBar.getLeftSeekBar();
                    if (leftSeekBar != null) {
                        leftSeekBar.LJIJJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
                    }
                }
                SeekBar leftSeekBar2 = rangeSeekBar.getLeftSeekBar();
                if (leftSeekBar2 != null) {
                    leftSeekBar2.LJIJI = UtilityKotlinExtentionsKt.LJIIJ(c1603550rioLJII.LJIIL);
                }
                SeekBar leftSeekBar3 = rangeSeekBar.getLeftSeekBar();
                if (leftSeekBar3 != null) {
                    leftSeekBar3.LJIJ = UtilityKotlinExtentionsKt.LJIIJ(c1603550rioLJII.LJIILIIL);
                }
                SeekBar rightSeekBar = rangeSeekBar.getRightSeekBar();
                if (rightSeekBar != null) {
                    rightSeekBar.LJIJI = UtilityKotlinExtentionsKt.LJIIJ(c1603550rioLJII.LJIILJJIL);
                }
                SeekBar rightSeekBar2 = rangeSeekBar.getRightSeekBar();
                if (rightSeekBar2 != null) {
                    rightSeekBar2.LJIJ = UtilityKotlinExtentionsKt.LJIIJ(c1603550rioLJII.LJIILL);
                }
                SeekBar leftSeekBar4 = rangeSeekBar.getLeftSeekBar();
                if (leftSeekBar4 != null) {
                    leftSeekBar4.LIZ = c1603550rioLJII.LJIILLIIL;
                }
                SeekBar rightSeekBar3 = rangeSeekBar.getRightSeekBar();
                if (rightSeekBar3 != null) {
                    rightSeekBar3.LIZ = c1603550rioLJII.LJIIZILJ;
                }
                rangeSeekBar.setStepCount(c1603550rioLJII.LJIJ);
            } else {
                rangeSeekBar = null;
            }
            this.LIZLLL = rangeSeekBar;
            this.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.desc);
        }
    }
}
