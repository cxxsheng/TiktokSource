package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey("listen_feed_guide_block_list")
/* renamed from: X.0123, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0123 {

    @Group(isDefault = true, value = "线上对照")
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();

    public static boolean LIZ(String guideId) {
        Intrinsics.checkNotNullParameter(guideId, "guideId");
        ABManager aBManager = ABManager.getInstance();
        List<String> list = LIZ;
        List<String> list2 = (List) aBManager.getValueSafely(true, "listen_feed_guide_block_list", 31744, List.class, list);
        if (list2 != null) {
            list = list2;
        }
        return list.contains(guideId);
    }
}
