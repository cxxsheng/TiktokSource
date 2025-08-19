package X;

import android.hardware.SensorEvent;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18sB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21462018sB {
    public static final long LJ;
    public static final long LJFF;
    public static final float LJI;
    public final long LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;

    public final boolean LIZ() {
        double d = 2;
        if (((float) Math.pow(this.LIZIZ, d)) + ((float) Math.pow(this.LIZJ, d)) + ((float) Math.pow(this.LIZLLL, d)) >= LJI) {
            return true;
        }
        return false;
    }

    static {
        C19910612oX c19910612oX;
        BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
        if (settings == null || (c19910612oX = settings.LJJIIZI()) == null) {
            c19910612oX = new C19910612oX(2, 1, 3, 100, 15.0f);
        }
        LJ = c19910612oX.LIZLLL() * 1000 * 1000 * 1000;
        LJFF = c19910612oX.LIZJ() * 1000 * 1000;
        LJI = (float) Math.pow(c19910612oX.LIZ(), 2);
    }

    public C21462018sB(SensorEvent sensorEvent) {
        Intrinsics.checkNotNullParameter(sensorEvent, "sensorEvent");
        this.LIZ = sensorEvent.timestamp;
        float[] fArr = sensorEvent.values;
        this.LIZIZ = fArr[0];
        this.LIZJ = fArr[1];
        this.LIZLLL = fArr[2];
    }
}
