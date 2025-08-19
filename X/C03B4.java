package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.monitor.SequenceStatisticConfig;
import kotlin.collections.CollectionsKt__CollectionsKt;

@ABKey("sequence_statistic_extra_ab")
/* renamed from: X.03B4, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03B4 {

    @Group(isDefault = true, value = "default")
    public static SequenceStatisticConfig LIZ = new SequenceStatisticConfig(null, null, CollectionsKt__CollectionsKt.emptyList());
    public static boolean LIZIZ;

    public static SequenceStatisticConfig LIZ() {
        if (LIZIZ) {
            return LIZ;
        }
        SequenceStatisticConfig sequenceStatisticConfig = (SequenceStatisticConfig) ABManager.getInstance().getValueSafely(true, "sequence_statistic_extra_ab", 31744, SequenceStatisticConfig.class, LIZ);
        if (sequenceStatisticConfig == null) {
            sequenceStatisticConfig = new SequenceStatisticConfig(null, null, CollectionsKt__CollectionsKt.emptyList());
        }
        LIZ = sequenceStatisticConfig;
        LIZIZ = true;
        return sequenceStatisticConfig;
    }
}
