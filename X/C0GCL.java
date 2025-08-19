package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GCL, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GCL {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        if (!Intrinsics.areEqual(str, NearbyPageType.TAB_GROUP_BUY.getFreshType()) && !Intrinsics.areEqual(str, NearbyPageType.PAGE_GROUP_BUY.getFreshType())) {
            return false;
        }
        return true;
    }
}
