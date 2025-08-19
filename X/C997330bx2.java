package X;

import com.bytedance.locallife.aweme.groupon.container.impl.GroupBuyPageActivity;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;

/* renamed from: X.0bx2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997330bx2 {
    public static final NearbyPageType LIZ(NearbyPageType nearbyPageType) {
        if (C980830bWQ.LIZ()) {
            return NearbyPageType.TAB_GROUP_BUY;
        }
        if (C980830bWQ.LIZIZ()) {
            return NearbyPageType.TAB_NEARBY;
        }
        if (nearbyPageType != null) {
            return nearbyPageType;
        }
        Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
        while (it.hasNext() && !(it.next() instanceof GroupBuyPageActivity)) {
        }
        return null;
    }
}
