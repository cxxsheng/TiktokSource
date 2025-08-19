package X;

import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.live.alphaplayer.model.Radio;

/* renamed from: X.1Gzo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354771Gzo {
    public static void LIZIZ(DataSource.Area area) {
        area.offset(-0.5f, -0.5f);
        area.scale(2.0f);
        area.flipY();
    }

    public static void LIZ(DataSource.Area area, Radio radio) {
        if (radio.isClear()) {
            return;
        }
        float f = 1.0f - (radio.leftRadio + radio.rightRadio);
        float f2 = 1.0f - (radio.topRadio + radio.bottomRadio);
        area.scaleX(f);
        area.scaleY(f2);
        area.offset(radio.leftRadio, radio.topRadio);
    }

    public static void LIZJ(float[] fArr, float f, float f2, float f3, float f4) {
        if (fArr != null && fArr.length >= 8) {
            fArr[0] = f;
            fArr[1] = f4;
            fArr[2] = f3;
            fArr[3] = f4;
            fArr[4] = f;
            fArr[5] = f2;
            fArr[6] = f3;
            fArr[7] = f2;
            return;
        }
        throw new RuntimeException("data is invalid");
    }
}
