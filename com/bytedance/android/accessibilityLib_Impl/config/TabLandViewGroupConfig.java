package com.bytedance.android.accessibilityLib_Impl.config;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.android.accessibilityLib_Core.base.AccessiblityScope;
import com.bytedance.android.accessibilityLib_Core.config.base.AbstractBaseConfig;
import com.bytedance.android.accessibilityLib_Core.config.bean.ViewVirtualNode;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TabLandViewGroupConfig extends AbstractBaseConfig {
    public static TabLandViewGroupConfig LJFF() {
        return new TabLandViewGroupConfig();
    }

    @Override // com.bytedance.android.accessibilityLib_Core.config.base.AbstractBaseConfig, com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig
    public final int LIZJ() {
        return R.layout.__res_0x7f0d09d1;
    }

    @Override // com.bytedance.android.accessibilityLib_Core.config.base.AbstractBaseConfig, com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig
    public final String name() {
        return "TabLandViewGroupConfig";
    }

    @Override // com.bytedance.android.accessibilityLib_Core.config.base.AbstractBaseConfig, com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig
    public final AccessiblityScope getScope() {
        return AccessiblityScope.ViewGroup;
    }

    @Override // com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig
    public final void LIZ(ViewVirtualNode viewVirtualNode) {
        Intrinsics.checkNotNullParameter(viewVirtualNode, "<this>");
        AbstractBaseConfig.LJ(this);
        Object value = viewVirtualNode.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((AccessibilityNodeInfoCompat) value).setContentDescription("");
    }
}
