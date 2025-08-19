package X;

import com.bytedance.ies.motion.MotionAlgorithm;
import com.bytedance.ies.motion.config.AccelerationSensorStrategy;
import com.bytedance.ies.motion.config.AlgorithmDetail;
import com.bytedance.ies.motion.config.SensorDetail;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HQU, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HQU {
    public static SensorDetail LIZIZ(AccelerationSensorStrategy sensorStrategy) {
        Intrinsics.checkNotNullParameter(sensorStrategy, "sensorStrategy");
        SensorDetail sensorDetail = new SensorDetail();
        sensorDetail.setSensorStrategy(sensorStrategy);
        sensorDetail.setAlgorithm(MotionAlgorithm.UTurn);
        return sensorDetail;
    }

    public static SensorDetail LIZ(AlgorithmDetail alg) {
        Intrinsics.checkNotNullParameter(alg, "alg");
        SensorDetail sensorDetail = new SensorDetail();
        C2361651HQa c2361651HQa = AccelerationSensorStrategy.Companion;
        String sensorStrategyName = alg.getSensorStrategyName();
        c2361651HQa.getClass();
        AccelerationSensorStrategy[] accelerationSensorStrategyArrValues = AccelerationSensorStrategy.values();
        int length = accelerationSensorStrategyArrValues.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            AccelerationSensorStrategy accelerationSensorStrategy = accelerationSensorStrategyArrValues[i2];
            if (Intrinsics.areEqual(accelerationSensorStrategy.getId(), sensorStrategyName)) {
                sensorDetail.setSensorStrategy(accelerationSensorStrategy);
                break;
            }
            i2++;
        }
        C1HQY c1hqy = MotionAlgorithm.Companion;
        String algorithmName = alg.getAlgorithmName();
        c1hqy.getClass();
        MotionAlgorithm[] motionAlgorithmArrValues = MotionAlgorithm.values();
        int length2 = motionAlgorithmArrValues.length;
        while (true) {
            if (i >= length2) {
                break;
            }
            MotionAlgorithm motionAlgorithm = motionAlgorithmArrValues[i];
            if (Intrinsics.areEqual(motionAlgorithm.getKey(), algorithmName)) {
                sensorDetail.setAlgorithm(motionAlgorithm);
                break;
            }
            i++;
        }
        sensorDetail.setSensitivityParam(alg.getSensitivityParam());
        return sensorDetail;
    }
}
