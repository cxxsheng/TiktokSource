package X;

import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingArea;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingFont;

/* renamed from: X.0rdg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600370rdg extends AbstractC1600420rdl<C1600450rdo> {
    public final C1600450rdo LIZLLL;

    public C1600370rdg(BarrageSettingArea barrageSettingArea, BarrageSettingFont barrageSettingFont, float f) {
        int i;
        C1600450rdo c1600450rdo;
        super(barrageSettingArea, barrageSettingFont, f);
        if (barrageSettingFont == null) {
            i = -1;
        } else {
            i = C1600380rdh.LIZ[barrageSettingFont.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        c1600450rdo = new C1600450rdo(C1600540rdx.LIZ(16.0f), C1600540rdx.LIZ(24.0f), C1600540rdx.LIZ(42.0f));
                    } else {
                        c1600450rdo = new C1600450rdo(C1600540rdx.LIZ(16.0f), C1600540rdx.LIZ(20.0f), C1600540rdx.LIZ(38.0f));
                    }
                } else {
                    c1600450rdo = new C1600450rdo(C1600540rdx.LIZ(12.0f), C1600540rdx.LIZ(18.0f), C1600540rdx.LIZ(29.0f));
                }
            } else {
                c1600450rdo = new C1600450rdo(C1600540rdx.LIZ(16.0f), C1600540rdx.LIZ(24.0f), C1600540rdx.LIZ(42.0f));
            }
        } else {
            c1600450rdo = new C1600450rdo(C1600540rdx.LIZ(20.0f), C1600540rdx.LIZ(27.5f), C1600540rdx.LIZ(46.0f));
        }
        this.LIZLLL = c1600450rdo;
    }
}
