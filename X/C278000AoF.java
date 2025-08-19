package X;

import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0AoF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278000AoF {
    public static boolean LIZ(DataCenter dataCenter) {
        if (dataCenter != null && ((Boolean) dataCenter.get("data_live_new_feed_style", (String) Boolean.FALSE)).booleanValue() && ((Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue()) {
            return true;
        }
        return false;
    }
}
