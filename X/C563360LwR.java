package X;

import com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig;
import com.bytedance.android.accessibilityLib_Core.config.bean.ViewVirtualNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LwR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563360LwR {
    public final IBaseConfig LIZ;

    public final String toString() {
        ViewVirtualNode viewVirtualNodeLIZIZ;
        String string;
        IBaseConfig iBaseConfig = this.LIZ;
        if (iBaseConfig == null || (viewVirtualNodeLIZIZ = iBaseConfig.LIZIZ()) == null || (string = viewVirtualNodeLIZIZ.toString()) == null) {
            return "null config";
        }
        return string;
    }

    public C563360LwR(IBaseConfig iBaseConfig) {
        Intrinsics.checkNotNullParameter(iBaseConfig, "iBaseConfig");
        this.LIZ = iBaseConfig;
    }
}
