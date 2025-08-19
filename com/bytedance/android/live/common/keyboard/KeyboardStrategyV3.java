package com.bytedance.android.live.common.keyboard;

import X.C1503405np;
import X.C1582890rBU;
import X.C1621630sBy;
import X.C1752906my;
import X.C1HU8;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import com.bytedance.android.live.commonui.LIVE_COMMUNITY_FOLD_FIX_CONFIG;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PAD_KEYBOARD_V3_OPTIMIZE;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class KeyboardStrategyV3 extends BaseKeyboardStrategy {
    public final boolean LIZLLL;
    public int LJ;
    public int LJFF;
    public final C1HU8 LJI;
    public final boolean LJII;
    public final Boolean LJIIIIZZ;

    public KeyboardStrategyV3() {
        this(false);
    }

    public KeyboardStrategyV3(boolean z) {
        this.LIZLLL = z;
        this.LJI = new SettingKey<C1HU8>() { // from class: X.1HU7
            {
                new C1HU8();
                new C1HU8();
            }
        }.getValue();
        this.LJII = FoldScreenUtils.LJFF();
        this.LJIIIIZZ = new SettingKey<Boolean>() { // from class: X.080Q
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
    }

    public final void LIZJ(int i, Context context) {
        int iMin;
        if (C1621630sBy.LJI() != null && C1621630sBy.LJI().getResources().getConfiguration().orientation == 1) {
            if (new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_KEYBOARD_STATUS_BAR_HEIGHT_ADAPT
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                if (this.LJFF == 0) {
                    this.LJFF = C1503405np.LIZ(context);
                }
                if (FoldScreenUtils.LJ() && LIVE_COMMUNITY_FOLD_FIX_CONFIG.INSTANCE.getValue().getEnableInteractivity() && new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_FOLD_DEVICE_KEYBOAD_HEIGHT_FIX
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    iMin = Math.max(i, C1621630sBy.LJIL() - this.LJFF);
                } else {
                    iMin = Math.max(i, Math.max(C1621630sBy.LJIL() - this.LJFF, C1621630sBy.LJJI()));
                }
            } else {
                iMin = Math.max(i, Math.max(C1621630sBy.LJIL(), C1621630sBy.LJJI()));
            }
        } else {
            iMin = Math.min(i, Math.min(C1621630sBy.LJIL(), C1621630sBy.LJJI()));
        }
        this.LJ = iMin;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set max height: ");
        sb.append(i);
        sb.append(", after set: ");
        sb.append(this.LJ);
        C1582890rBU.LIZJ(StringBuilderCache.release(sb), this.LIZLLL);
    }

    @Override // com.bytedance.android.live.common.keyboard.BaseKeyboardStrategy, X.C1HU9
    public final KeyBoardResult onBeforeMeasure(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1582890rBU.LIZJ("--onBeforeMeasure start--", this.LIZLLL);
        int size = View.MeasureSpec.getSize(i);
        if (LIZ(size, context)) {
            C1582890rBU.LIZJ("--adapter vivo return null--", this.LIZLLL);
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lastHeight:");
        sb.append(this.LIZJ);
        sb.append("  maxHeight:");
        sb.append(this.LJ);
        sb.append("   currentHeight:");
        sb.append(size);
        sb.append(',');
        C1582890rBU.LIZJ(StringBuilderCache.release(sb), this.LIZLLL);
        if (this.LJIIIIZZ.booleanValue() && size == 0) {
            C1582890rBU.LIZJ("【one frame return height = 0, intercept it, return null】", this.LIZLLL);
            return null;
        }
        if (LiveConfigSettingKeysCollection$LIVE_PAD_KEYBOARD_V3_OPTIMIZE.INSTANCE.getValue().booleanValue() && PadConfigUtils.LIZ() && size == 0) {
            return null;
        }
        if (this.LIZJ == 0) {
            this.LIZJ = size;
            if (this.LJ == 0) {
                LIZJ(size, context);
            }
            C1582890rBU.LIZJ("--last height == 0,return null--", this.LIZLLL);
            return null;
        }
        if (size > this.LJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("on height bigger than last screent height return height : ");
            sb2.append(size);
            sb2.append(" \t lastscreenheight ");
            sb2.append(this.LJ);
            C1582890rBU.LIZJ(StringBuilderCache.release(sb2), this.LIZLLL);
            LIZJ(size, context);
        }
        if (this.LIZJ == size) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("--last height:");
            sb3.append(this.LIZJ);
            sb3.append(" equals height, return null--");
            C1582890rBU.LIZJ(StringBuilderCache.release(sb3), this.LIZLLL);
            return null;
        }
        int i2 = this.LJ - size;
        this.LIZJ = size;
        Float value = new SettingKey<Float>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_KEYBOARD_CHECK_THRESHOLD
            {
                Float.valueOf(80.0f);
            }
        }.getValue();
        if (this.LJII && this.LJI.LIZ) {
            value = FoldScreenUtils.LIZ() == 0 ? Float.valueOf(this.LJI.LIZJ) : Float.valueOf(this.LJI.LIZIZ);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("offset(keyboard height):");
        sb4.append(i2);
        sb4.append(", threshold:");
        Intrinsics.checkNotNull(value);
        sb4.append(C1752906my.LIZ(context, value.floatValue()));
        sb4.append(", lastHeight:");
        sb4.append(this.LIZJ);
        sb4.append(", height:");
        sb4.append(size);
        C1582890rBU.LIZJ(StringBuilderCache.release(sb4), this.LIZLLL);
        float f = i2;
        Intrinsics.checkNotNull(value);
        boolean z = true;
        if (f > C1752906my.LIZ(context, value.floatValue())) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("软键盘显示,高度是:");
            sb5.append(i2);
            C1582890rBU.LIZJ(StringBuilderCache.release(sb5), this.LIZLLL);
        } else {
            Configuration configuration = context.getResources().getConfiguration();
            Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
            if (PadConfigUtils.LIZ() && new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$JUDGE_KEYBOARD_QWERTY
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue() && configuration.keyboard == 2 && f > C1752906my.LIZ(context, 48.0f)) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("软键盘显示，连接外接键盘，高度是");
                sb6.append(i2);
                C1582890rBU.LIZJ(StringBuilderCache.release(sb6), this.LIZLLL);
            } else {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("软键盘隐藏,高度是:");
                sb7.append(i2);
                C1582890rBU.LIZJ(StringBuilderCache.release(sb7), this.LIZLLL);
                z = false;
            }
        }
        int iAbs = Math.abs(i2);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("软键盘显示结果：");
        sb8.append(z);
        C1582890rBU.LIZJ(StringBuilderCache.release(sb8), this.LIZLLL);
        return new KeyBoardResult(z, iAbs);
    }
}
