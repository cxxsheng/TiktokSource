package X;

import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;

/* renamed from: X.06I8, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06I8 {
    public static final Boolean LIZ = C06I9.LIZ.getValue();

    @JvmStatic
    public static final boolean LIZ(DataCenter dataCenter) {
        if (!LIZ.booleanValue() || dataCenter == null || DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false) || !DataCenterMiddlewareExKt.isMiddlewarePortrait(dataCenter, true) || DataCenterMiddlewareExKt.isInPreview(dataCenter)) {
            return false;
        }
        return true;
    }
}
