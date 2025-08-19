package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Y0, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06Y0 {
    @JvmStatic
    public static C1666106Xo LIZ(DataCenter dataCenter) {
        if (dataCenter == null) {
            return new C1666106Xo(null);
        }
        if (!dataCenter.has("data_center_vs_config_key")) {
            dataCenter.lambda$put$1("data_center_vs_config_key", new C1666106Xo(dataCenter));
        }
        Object obj = dataCenter.get("data_center_vs_config_key", (String) new C1666106Xo(null));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (C1666106Xo) obj;
    }
}
