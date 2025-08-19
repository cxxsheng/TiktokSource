package X;

import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingArea;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingFont;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0rdY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600290rdY extends AbstractC1600420rdl<C1600330rdc> {
    public int[] LIZLLL;
    public final C1600330rdc LJ;

    public final void LIZ(int i, boolean z) {
        int[] iArr;
        if (z) {
            this.LIZLLL = new int[]{0, 1};
            return;
        }
        if (i < 4) {
            iArr = new int[]{0, RangesKt___RangesKt.coerceAtMost(2, i - 1)};
        } else {
            iArr = new int[]{1, RangesKt___RangesKt.coerceAtMost(3, i - 1)};
        }
        this.LIZLLL = iArr;
    }

    public C1600290rdY(BarrageSettingArea barrageSettingArea, BarrageSettingFont barrageSettingFont, float f) {
        int i;
        C1600330rdc c1600330rdc;
        super(barrageSettingArea, barrageSettingFont, f);
        this.LIZLLL = new int[0];
        if (barrageSettingFont == null) {
            i = -1;
        } else {
            i = C1599050rbY.LIZ[barrageSettingFont.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    c1600330rdc = new C1600330rdc(C1600540rdx.LIZ(16.0f), C1600540rdx.LIZ(24.0f), C1600540rdx.LIZ(20.0f), C1600540rdx.LIZ(18.0f), C1600540rdx.LIZ(10.0f), C1600540rdx.LIZ(24.0f));
                } else {
                    c1600330rdc = new C1600330rdc(C1600540rdx.LIZ(12.0f), C1600540rdx.LIZ(18.0f), C1600540rdx.LIZ(17.0f), C1600540rdx.LIZ(15.0f), C1600540rdx.LIZ(8.0f), C1600540rdx.LIZ(21.0f));
                }
            } else {
                c1600330rdc = new C1600330rdc(C1600540rdx.LIZ(16.0f), C1600540rdx.LIZ(24.0f), C1600540rdx.LIZ(20.0f), C1600540rdx.LIZ(18.0f), C1600540rdx.LIZ(10.0f), C1600540rdx.LIZ(24.0f));
            }
        } else {
            c1600330rdc = new C1600330rdc(C1600540rdx.LIZ(20.0f), C1600540rdx.LIZ(30.0f), C1600540rdx.LIZ(28.0f), C1600540rdx.LIZ(24.0f), C1600540rdx.LIZ(10.0f), C1600540rdx.LIZ(32.0f));
        }
        this.LJ = c1600330rdc;
    }
}
