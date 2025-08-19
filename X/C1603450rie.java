package X;

import com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.setting.SimpleZDanmakuSettingDialogFragment;
import com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener;
import com.bytedance.android.livesdk.widget.rangeseekbar.RangeSeekBar;
import com.bytedance.android.livesdkapi.barrage.ChangeSettingSource;
import com.ss.android.ugc.aweme.R;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603450rie extends AbstractC1603540rin {
    public String LJFF;

    @Override // X.AbstractC1602330rgq
    public final int LIZ() {
        return R.id.jfz;
    }

    public final String LJIIJJI(float f) {
        if (f == 0.8f) {
            return "小号";
        }
        if (f == 0.9f) {
            return "较小";
        }
        return !((f > 1.0f ? 1 : (f == 1.0f ? 0 : -1)) == 0) ? f == 1.2f ? "较大" : f == 1.4f ? "大" : "适中" : "适中";
    }

    @Override // X.AbstractC1603540rin
    public final OnRangeChangedListener LJI() {
        return new OnRangeChangedListener() { // from class: X.0rif
            @Override // com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener
            public final void onRangeChanged(RangeSeekBar rangeSeekBar, float f, float f2, boolean z) {
            }

            @Override // com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener
            public final void onStartTrackingTouch(RangeSeekBar rangeSeekBar, boolean z) {
            }

            @Override // com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener
            public final void onStopTrackingTouch(RangeSeekBar rangeSeekBar, boolean z) {
                C1603450rie c1603450rie = this.LIZ;
                ChangeSettingSource source = ChangeSettingSource.SETTING_PANEL_FONT_SIZE;
                c1603450rie.getClass();
                Intrinsics.checkNotNullParameter(source, "source");
                c1603450rie.LIZIZ.saveSimpleDanmakuConfigSP(source);
                this.LIZ.LIZIZ.notifySimpleDanmakuConfigChange();
                C1603450rie c1603450rie2 = this.LIZ;
                C1603450rie c1603450rie3 = this.LIZ;
                String strLJIIJJI = c1603450rie3.LJIIJJI(c1603450rie3.LIZ.LIZIZ());
                this.LIZ.LJFF = strLJIIJJI;
                c1603450rie2.LJFF(MapsKt__MapsKt.mapOf(TuplesKt.to("change_type", "slide"), TuplesKt.to("item_type", "font_size"), TuplesKt.to("old_font_size_level", String.valueOf(this.LIZ.LJFF)), TuplesKt.to("new_font_size_level", strLJIIJJI)));
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
            @Override // com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onStep(com.bytedance.android.livesdk.widget.rangeseekbar.RangeSeekBar r4, int r5, boolean r6) {
                /*
                    r3 = this;
                    if (r6 == 0) goto L3
                    return
                L3:
                    if (r4 == 0) goto L31
                    int r0 = r4.getStepCount()
                    if (r0 <= 0) goto L31
                    X.0rie r0 = r3.LIZ
                    r0.getClass()
                    if (r5 == 0) goto L3d
                    r0 = 1
                    if (r5 == r0) goto L39
                    r0 = 2
                    if (r5 == r0) goto L36
                    r0 = 3
                    if (r5 == r0) goto L32
                    r0 = 4
                    if (r5 != r0) goto L36
                    r2 = 1068708659(0x3fb33333, float:1.4)
                L21:
                    X.0rie r1 = r3.LIZ
                    java.lang.String r0 = r1.LJIIJJI(r2)
                    r1.LJIIJ(r0)
                    X.0rie r0 = r3.LIZ
                    X.0rgo r0 = r0.LIZ
                    r0.LJIIIIZZ(r2)
                L31:
                    return
                L32:
                    r2 = 1067030938(0x3f99999a, float:1.2)
                    goto L21
                L36:
                    r2 = 1065353216(0x3f800000, float:1.0)
                    goto L21
                L39:
                    r2 = 1063675494(0x3f666666, float:0.9)
                    goto L21
                L3d:
                    r2 = 1061997773(0x3f4ccccd, float:0.8)
                    goto L21
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1603460rif.onStep(com.bytedance.android.livesdk.widget.rangeseekbar.RangeSeekBar, int, boolean):void");
            }
        };
    }

    @Override // X.AbstractC1603540rin
    public final String LJIIIIZZ() {
        return C1621630sBy.LJJIII(R.string.__res_0x7f119110);
    }

    @Override // X.AbstractC1603540rin
    public final C1603550rio LJII() {
        return new C1603550rio(4, 262143);
    }

    @Override // X.AbstractC1602330rgq
    public final void LIZIZ() {
        LJFF(MapsKt__MapsKt.mapOf(TuplesKt.to("change_type", "reset"), TuplesKt.to("item_type", "font_size"), TuplesKt.to("old_font_size_level", String.valueOf(this.LJFF)), TuplesKt.to("new_font_size_level", LJIIJJI(this.LIZ.LIZIZ()))));
        LJIIIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    @Override // X.AbstractC1603540rin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() {
        /*
            r3 = this;
            X.0rgo r0 = r3.LIZ
            float r2 = r0.LIZIZ()
            java.lang.String r0 = r3.LJIIJJI(r2)
            r3.LJFF = r0
            r3.LJIIJ(r0)
            r0 = 1061997773(0x3f4ccccd, float:0.8)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            r1 = 1
            if (r0 != 0) goto L20
            r1 = 0
        L18:
            com.bytedance.android.livesdk.widget.rangeseekbar.RangeSeekBar r0 = r3.LIZLLL
            if (r0 == 0) goto L1f
            r0.setStep(r1)
        L1f:
            return
        L20:
            r0 = 1063675494(0x3f666666, float:0.9)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L18
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L3f
            r0 = 1067030938(0x3f99999a, float:1.2)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L36
            r1 = 3
            goto L18
        L36:
            r0 = 1068708659(0x3fb33333, float:1.4)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L3f
            r1 = 4
            goto L18
        L3f:
            r1 = 2
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1603450rie.LJIIIZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1603450rie(C1602310rgo danmakuSetting, SimpleZDanmakuSettingDialogFragment panelCallback) {
        super(danmakuSetting, panelCallback);
        Intrinsics.checkNotNullParameter(danmakuSetting, "danmakuSetting");
        Intrinsics.checkNotNullParameter(panelCallback, "panelCallback");
    }
}
