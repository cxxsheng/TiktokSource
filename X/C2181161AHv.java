package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AHv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2181161AHv extends AbstractC19518711Hy {
    public final String LIZIZ;
    public long LIZJ;

    public void LIZ() {
        throw null;
    }

    public final void LIZJ() {
        if (this.LIZJ <= 0) {
            return;
        }
        LIZ();
        TrackerAttributionWrapper.mobClickHelperOnEventV3(((C2181171AHw) this).LJIIIZ, this.LIZ, "com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMobEvent", "com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMobEvent", "post", "()V", "0");
        String identifier = this.LIZIZ;
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Map<String, Long> map = C2076307y2.LIZ;
        if (map.containsKey(identifier)) {
            map.remove(identifier);
        }
    }

    public C2181161AHv(String mEventType) {
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        this.LIZIZ = mEventType;
    }

    public final void LIZIZ(long j) {
        long jLongValue;
        Long l;
        String identifier = this.LIZIZ;
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Map<String, Long> map = C2076307y2.LIZ;
        if (map.containsKey(identifier) && (l = (Long) ((LinkedHashMap) map).get(identifier)) != null) {
            jLongValue = j - l.longValue();
        } else {
            jLongValue = -1;
        }
        this.LIZJ = jLongValue;
    }
}
