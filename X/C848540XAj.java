package X;

import android.graphics.Paint;
import com.bytedance.common.ultra.danmaku.DanmakuConfig;
import com.bytedance.common.ultra.danmaku.theme.IDanmakuTheme;
import com.bytedance.common.ultra.danmaku.theme.IDanmakuThemeFactory;
import kotlin.jvm.internal.ALambdaS71S0201000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0XAj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848540XAj implements IDanmakuThemeFactory<C848590XAo<Paint>> {
    public static void LIZ(Paint paint) {
        paint.setFlags(5);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    @Override // com.bytedance.common.ultra.danmaku.theme.IDanmakuThemeFactory
    public final IDanmakuTheme createTheme(DanmakuConfig config, IDanmakuTheme.Mode mode) {
        int iCoerceIn;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = C848570XAm.LIZ[mode.ordinal()];
        if (i != 1) {
            iCoerceIn = 255;
            if (i != 2) {
                iCoerceIn = RangesKt___RangesKt.coerceIn(config.getAlpha(), 0, 255);
            }
        } else {
            iCoerceIn = 128;
        }
        return new C848590XAo(config, new ALambdaS71S0201000_20(config, iCoerceIn, this, 2));
    }
}
