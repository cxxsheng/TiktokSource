package X;

import com.bytedance.android.livesdk.config.link.InteractFrequencyConfig;
import com.bytedance.common.utility.Lists;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0BTK, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BTK {
    public final InteractFrequencyConfig LIZ;
    public final List<Long> LIZIZ = new ArrayList();
    public long LIZJ = 0;

    public final boolean LIZ() {
        if (this.LIZ != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.LIZJ <= this.LIZ.cdTime * 1000) {
                return false;
            }
            ((ArrayList) this.LIZIZ).add(Long.valueOf(jCurrentTimeMillis));
            if (!Lists.isEmpty(this.LIZIZ) && ((ArrayList) this.LIZIZ).size() > this.LIZ.maxCount) {
                List<Long> list = this.LIZIZ;
                if (jCurrentTimeMillis - ((Long) ((ArrayList) list).get(((ArrayList) list).size() - this.LIZ.maxCount)).longValue() < this.LIZ.gapTime * 1000) {
                    this.LIZJ = jCurrentTimeMillis;
                    return false;
                }
                List<Long> list2 = this.LIZIZ;
                ((ArrayList) list2).subList(0, ((ArrayList) list2).size() - this.LIZ.maxCount).clear();
            }
        }
        return true;
    }

    public C0BTK(InteractFrequencyConfig interactFrequencyConfig) {
        this.LIZ = interactFrequencyConfig;
    }
}
