package X;

import com.ss.ugc.aweme.NearbyVideoAttribute;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bwi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997130bwi {
    public static final boolean LIZ(NearbyVideoAttribute nearbyVideoAttribute) {
        Intrinsics.checkNotNullParameter(nearbyVideoAttribute, "<this>");
        List<NearbyVideoAttribute.NearbyTags> list = nearbyVideoAttribute.nearbyTags;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((NearbyVideoAttribute.NearbyTags) it.next()).a, "刚刚在看")) {
                    return true;
                }
            }
        }
        return nearbyVideoAttribute.isGuideAweme;
    }
}
