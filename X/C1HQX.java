package X;

import com.bytedance.ies.motion.config.AccelerationSensorStrategy;

/* renamed from: X.1HQX, reason: invalid class name */
/* loaded from: classes48.dex */
public final /* synthetic */ class C1HQX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AccelerationSensorStrategy.values().length];
        LIZ = iArr;
        iArr[AccelerationSensorStrategy.ORIGIN_LINEAR.ordinal()] = 1;
        iArr[AccelerationSensorStrategy.ORIGIN_ACCELEROMETER.ordinal()] = 2;
        iArr[AccelerationSensorStrategy.ACCELEROMETER_GRAVITY_LINEAR.ordinal()] = 3;
        iArr[AccelerationSensorStrategy.ACCELEROMETER_ORIENTATION_LINEAR.ordinal()] = 4;
        iArr[AccelerationSensorStrategy.LOW_PASS_FILTER_LINEAR.ordinal()] = 5;
    }
}
