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

/* renamed from: X.0rid, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603440rid extends AbstractC1603540rin {
    public Integer LJFF;

    @Override // X.AbstractC1602330rgq
    public final int LIZ() {
        return R.id.a3s;
    }

    @Override // X.AbstractC1603540rin
    public final OnRangeChangedListener LJI() {
        return new OnRangeChangedListener() { // from class: X.0ria
            @Override // com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener
            public final void onRangeChanged(RangeSeekBar rangeSeekBar, float f, float f2, boolean z) {
            }

            @Override // com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener
            public final void onStartTrackingTouch(RangeSeekBar rangeSeekBar, boolean z) {
            }

            @Override // com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener
            public final void onStopTrackingTouch(RangeSeekBar rangeSeekBar, boolean z) {
                C1603440rid c1603440rid = this.LIZ;
                ChangeSettingSource source = ChangeSettingSource.SETTING_PANEL_LINE;
                c1603440rid.getClass();
                Intrinsics.checkNotNullParameter(source, "source");
                c1603440rid.LIZIZ.saveSimpleDanmakuConfigSP(source);
                this.LIZ.LIZIZ.notifySimpleDanmakuConfigChange();
                this.LIZ.LJFF(MapsKt__MapsKt.mapOf(TuplesKt.to("change_type", "slide"), TuplesKt.to("item_type", "show_area"), TuplesKt.to("old_show_area_level", String.valueOf(this.LIZ.LJFF)), TuplesKt.to("new_show_area_level", String.valueOf(this.LIZ.LIZ.LIZJ()))));
                C1603440rid c1603440rid2 = this.LIZ;
                c1603440rid2.LJFF = Integer.valueOf(c1603440rid2.LIZ.LIZJ());
            }

            @Override // com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener
            public final void onStep(RangeSeekBar rangeSeekBar, int i, boolean z) {
                if (!z && rangeSeekBar != null && rangeSeekBar.getStepCount() > 0) {
                    this.LIZ.getClass();
                    int i2 = 1;
                    if (i != 0) {
                        if (i != 1) {
                            i2 = 3;
                            if (i != 2 && i == 3) {
                                i2 = 4;
                            }
                        } else {
                            i2 = 2;
                        }
                    }
                    C1603440rid c1603440rid = this.LIZ;
                    c1603440rid.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i2);
                    sb.append((char) 34892);
                    c1603440rid.LJIIJ(StringBuilderCache.release(sb));
                    this.LIZ.LIZ.LJIIIZ(i2);
                }
            }
        };
    }

    @Override // X.AbstractC1603540rin
    public final String LJIIIIZZ() {
        return C1621630sBy.LJJIII(R.string.__res_0x7f11910d);
    }

    @Override // X.AbstractC1603540rin
    public final C1603550rio LJII() {
        return new C1603550rio(3, 262143);
    }

    @Override // X.AbstractC1603540rin
    public final void LJIIIZ() {
        int iLIZJ = this.LIZ.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iLIZJ);
        sb.append((char) 34892);
        LJIIJ(StringBuilderCache.release(sb));
        int i = 1;
        if (iLIZJ != 1) {
            if (iLIZJ != 2) {
                if (iLIZJ != 3) {
                    if (iLIZJ == 4) {
                        i = 3;
                    }
                } else {
                    i = 2;
                }
            }
        } else {
            i = 0;
        }
        RangeSeekBar rangeSeekBar = this.LIZLLL;
        if (rangeSeekBar != null) {
            rangeSeekBar.setStep(i);
        }
        this.LJFF = Integer.valueOf(iLIZJ);
    }

    @Override // X.AbstractC1602330rgq
    public final void LIZIZ() {
        LJFF(MapsKt__MapsKt.mapOf(TuplesKt.to("change_type", "reset"), TuplesKt.to("item_type", "show_area"), TuplesKt.to("old_show_area_level", String.valueOf(this.LJFF)), TuplesKt.to("new_show_area_level", String.valueOf(this.LIZ.LIZJ()))));
        LJIIIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1603440rid(C1602310rgo danmakuSetting, SimpleZDanmakuSettingDialogFragment panelCallback) {
        super(danmakuSetting, panelCallback);
        Intrinsics.checkNotNullParameter(danmakuSetting, "danmakuSetting");
        Intrinsics.checkNotNullParameter(panelCallback, "panelCallback");
    }
}
