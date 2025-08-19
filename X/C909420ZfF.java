package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZfF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909420ZfF {
    public static final boolean LIZ(DataCenter dataCenter) {
        if (dataCenter == null) {
            return false;
        }
        Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        LiveMode liveMode = LiveMode.VIDEO;
        Object obj2 = dataCenter.get("data_live_mode", (String) liveMode);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        if (!zBooleanValue || obj2 != liveMode) {
            return false;
        }
        return true;
    }
}
