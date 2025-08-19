package X;

import com.bytedance.android.livesdk.config.link.SwitchCameraFrequencyConfig;
import com.bytedance.common.utility.Lists;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0CJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315810CJk {
    public final List<Long> LIZ = new ArrayList();
    public long LIZIZ = 0;

    public final boolean LIZ() {
        SwitchCameraFrequencyConfig switchCameraFrequencyConfig = (SwitchCameraFrequencyConfig) C668970Q5s.A0.getValue(null, C668970Q5s.LIZ[311]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.LIZIZ <= switchCameraFrequencyConfig.cdTime * 1000) {
            return false;
        }
        ((ArrayList) this.LIZ).add(Long.valueOf(jCurrentTimeMillis));
        if (!Lists.isEmpty(this.LIZ) && ((ArrayList) this.LIZ).size() > switchCameraFrequencyConfig.maxCount) {
            List<Long> list = this.LIZ;
            if (jCurrentTimeMillis - ((Long) ((ArrayList) list).get(((ArrayList) list).size() - switchCameraFrequencyConfig.maxCount)).longValue() < switchCameraFrequencyConfig.gapTime * 1000) {
                this.LIZIZ = jCurrentTimeMillis;
                return false;
            }
        }
        return true;
    }
}
