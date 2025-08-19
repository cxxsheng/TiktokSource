package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bO5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975660bO5 {
    public static final RefreshType LIZ(RefreshType refreshType) {
        Intrinsics.checkNotNullParameter(refreshType, "<this>");
        int i = C975650bO4.LIZ[refreshType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return RefreshType.JSB_TRIGGER_RESOURCE_SETTING;
                    }
                    return refreshType;
                }
                return RefreshType.JSB_TRIGGER_RESOURCE;
            }
            return RefreshType.JSB_TRIGGER_SETTING;
        }
        return null;
    }

    public static final RefreshType LIZIZ(int i) {
        switch (i) {
            case 1:
                return RefreshType.JSB_TRIGGER_FEED;
            case 2:
                return RefreshType.JSB_TRIGGER_RESOURCE;
            case 3:
                return RefreshType.JSB_TRIGGER_FEED_RESOURCE;
            case 4:
                return RefreshType.JSB_TRIGGER_SETTING;
            case 5:
                return RefreshType.JSB_TRIGGER_FEED_SETTING;
            case 6:
                return RefreshType.JSB_TRIGGER_RESOURCE_SETTING;
            case 7:
                return RefreshType.JSB_TRIGGER_FEED_RESOURCE_SETTING;
            default:
                return null;
        }
    }
}
