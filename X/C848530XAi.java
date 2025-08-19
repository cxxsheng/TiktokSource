package X;

import com.bytedance.common.ultra.danmaku.DanmakuConfig;
import com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme;
import com.bytedance.common.ultra.danmaku.theme.IDanmakuThemeFactory;
import com.bytedance.skity.graphics.Paint;
import com.bytedance.skity.graphics.StrokeJoin;
import kotlin.jvm.internal.ALambdaS71S0201000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0XAi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848530XAi implements IDanmakuThemeFactory<C848590XAo<Paint>> {
    public static void LIZ(Paint paint) {
        paint.setStrokeJoin(StrokeJoin.Round);
    }

    @Override // com.bytedance.common.ultra.danmaku.theme.IDanmakuThemeFactory
    public final IDanmakuTheme createTheme(DanmakuConfig config, IDanmakuTheme.Mode mode) {
        int iCoerceIn;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = C848580XAn.LIZ[mode.ordinal()];
        if (i != 1) {
            iCoerceIn = 255;
            if (i != 2) {
                iCoerceIn = RangesKt___RangesKt.coerceIn(config.getAlpha(), 0, 255);
            }
        } else {
            iCoerceIn = 128;
        }
        return new C848590XAo(config, new ALambdaS71S0201000_20(config, iCoerceIn, this, 3));
    }
}
