package X;

import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Eq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1616906Eq {
    public static final boolean LIZ(MiddlewareBaseLayerContext middlewareBaseLayerContext) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(middlewareBaseLayerContext, "<this>");
        DataCenter dataCenter = middlewareBaseLayerContext.getDataCenter();
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
            return bool.booleanValue();
        }
        return true;
    }
}
