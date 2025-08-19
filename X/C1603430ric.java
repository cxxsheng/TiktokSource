package X;

import com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.setting.SimpleZDanmakuSettingDialogFragment;
import com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener;
import com.bytedance.android.livesdk.widget.rangeseekbar.RangeSeekBar;
import com.bytedance.android.livesdkapi.barrage.ChangeSettingSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0ric, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603430ric extends AbstractC1603540rin {
    public Integer LJFF;

    @Override // X.AbstractC1602330rgq
    public final int LIZ() {
        return R.id.akr;
    }

    @Override // X.AbstractC1603540rin
    public final OnRangeChangedListener LJI() {
        return new OnRangeChangedListener() { // from class: X.0rib
            @Override // com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener
            public final void onStartTrackingTouch(RangeSeekBar rangeSeekBar, boolean z) {
            }

            @Override // com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener
            public final void onStep(RangeSeekBar rangeSeekBar, int i, boolean z) {
            }

            @Override // com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener
            public final void onStopTrackingTouch(RangeSeekBar rangeSeekBar, boolean z) {
                C1603430ric c1603430ric = this.LIZ;
                ChangeSettingSource source = ChangeSettingSource.SETTING_PANEL_ALPHA;
                c1603430ric.getClass();
                Intrinsics.checkNotNullParameter(source, "source");
                c1603430ric.LIZIZ.saveSimpleDanmakuConfigSP(source);
                this.LIZ.LIZIZ.notifySimpleDanmakuConfigChange();
                this.LIZ.LJFF(MapsKt__MapsKt.mapOf(TuplesKt.to("change_type", "slide"), TuplesKt.to("item_type", "opacity"), TuplesKt.to("old_opacity_level", String.valueOf(this.LIZ.LJFF)), TuplesKt.to("new_opacity_level", String.valueOf(MathKt__MathJVMKt.roundToInt(this.LIZ.LIZ.LIZ())))));
                C1603430ric c1603430ric2 = this.LIZ;
                c1603430ric2.LJFF = Integer.valueOf(MathKt__MathJVMKt.roundToInt(c1603430ric2.LIZ.LIZ()));
            }

            @Override // com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener
            public final void onRangeChanged(RangeSeekBar rangeSeekBar, float f, float f2, boolean z) {
                if (rangeSeekBar == null || rangeSeekBar.getStepCount() <= 0) {
                    this.LIZ.getClass();
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt((((int) f) * 0.8f) + 20.0f);
                    C1603430ric c1603430ric = this.LIZ;
                    c1603430ric.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(iRoundToInt);
                    sb.append('%');
                    c1603430ric.LJIIJ(StringBuilderCache.release(sb));
                    this.LIZ.LIZ.LJI(iRoundToInt);
                }
            }
        };
    }

    @Override // X.AbstractC1603540rin
    public final String LJIIIIZZ() {
        return C1621630sBy.LJJIII(R.string.__res_0x7f11910c);
    }

    @Override // X.AbstractC1603540rin
    public final C1603550rio LJII() {
        return new C1603550rio(0, 524287);
    }

    @Override // X.AbstractC1603540rin
    public final void LJIIIZ() {
        float fLIZ = this.LIZ.LIZ();
        int iRoundToInt = MathKt__MathJVMKt.roundToInt((fLIZ - 20.0f) / 0.8f);
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(fLIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iRoundToInt2);
        sb.append('%');
        LJIIJ(StringBuilderCache.release(sb));
        float f = iRoundToInt;
        RangeSeekBar rangeSeekBar = this.LIZLLL;
        if (rangeSeekBar != null) {
            rangeSeekBar.setProgress(f);
        }
        this.LJFF = Integer.valueOf(MathKt__MathJVMKt.roundToInt(fLIZ));
    }

    @Override // X.AbstractC1602330rgq
    public final void LIZIZ() {
        LJFF(MapsKt__MapsKt.mapOf(TuplesKt.to("change_type", "reset"), TuplesKt.to("item_type", "opacity"), TuplesKt.to("old_opacity_level", String.valueOf(this.LJFF)), TuplesKt.to("new_opacity_level", String.valueOf(MathKt__MathJVMKt.roundToInt(this.LIZ.LIZ())))));
        LJIIIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1603430ric(C1602310rgo danmakuSetting, SimpleZDanmakuSettingDialogFragment panelCallback) {
        super(danmakuSetting, panelCallback);
        Intrinsics.checkNotNullParameter(danmakuSetting, "danmakuSetting");
        Intrinsics.checkNotNullParameter(panelCallback, "panelCallback");
    }
}
