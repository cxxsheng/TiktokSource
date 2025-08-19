package X;

import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingArea;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingFont;

/* renamed from: X.0rdZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600300rdZ extends AbstractC1600420rdl<C1600410rdk> {
    public final C1600410rdk LIZLLL;

    public C1600300rdZ(BarrageSettingArea barrageSettingArea, BarrageSettingFont barrageSettingFont, float f) {
        int i;
        C1600410rdk c1600410rdk;
        super(barrageSettingArea, barrageSettingFont, f);
        if (barrageSettingFont == null) {
            i = -1;
        } else {
            i = C1600310rda.LIZ[barrageSettingFont.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        c1600410rdk = new C1600410rdk(C1600540rdx.LIZ(16.0f), C1600540rdx.LIZ(28.0f), new String[]{"#ffffff"}, new String[]{"#e6000000"});
                    } else {
                        c1600410rdk = new C1600410rdk(C1600540rdx.LIZ(14.0f), C1600540rdx.LIZ(22.0f), new String[]{"#ffffff"}, new String[]{"#e6000000"});
                    }
                } else {
                    c1600410rdk = new C1600410rdk(C1600540rdx.LIZ(12.0f), C1600540rdx.LIZ(24.0f), new String[]{"#ffffff"}, new String[]{"#e6000000"});
                }
            } else {
                c1600410rdk = new C1600410rdk(C1600540rdx.LIZ(16.0f), C1600540rdx.LIZ(28.0f), new String[]{"#ffffff"}, new String[]{"#e6000000"});
            }
        } else {
            c1600410rdk = new C1600410rdk(C1600540rdx.LIZ(20.0f), C1600540rdx.LIZ(32.0f), new String[]{"#ffffff"}, new String[]{"#e6000000"});
        }
        this.LIZLLL = c1600410rdk;
    }
}
