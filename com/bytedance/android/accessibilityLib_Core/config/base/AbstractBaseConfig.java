package com.bytedance.android.accessibilityLib_Core.config.base;

import X.C563140Lw5;
import X.C563350LwQ;
import com.bytedance.android.accessibilityLib_Core.base.AccessiblityScope;
import com.bytedance.android.accessibilityLib_Core.config.base.AbstractBaseConfig;
import com.bytedance.android.accessibilityLib_Core.config.bean.ViewVirtualNode;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS65S0201000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class AbstractBaseConfig implements IBaseConfig {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(3));
    public final C563350LwQ LIZIZ = new C563350LwQ(this);

    @Override // com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig
    public int LIZJ() {
        return -1;
    }

    @Override // com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig
    public boolean LIZLLL() {
        return true;
    }

    @Override // com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig
    public String name() {
        return "default";
    }

    @Override // com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig
    public AccessiblityScope getScope() {
        return AccessiblityScope.View;
    }

    @Override // com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig
    public final ViewVirtualNode LIZIZ() {
        return (ViewVirtualNode) this.LIZ.getValue();
    }

    @Override // com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig
    public final void build() {
        int iLIZJ = LIZJ();
        LIZIZ().LIZ = Integer.valueOf(iLIZJ);
        LIZ(LIZIZ());
    }

    public static void LJ(final AbstractBaseConfig abstractBaseConfig) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(abstractBaseConfig.name());
        sb.append(" >>> really screenReaderFocusable id = ");
        sb.append(R.id._4kn_res_0x7f0ac656);
        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
        final ALambdaS65S0201000_13 aLambdaS65S0201000_13 = new ALambdaS65S0201000_13(R.id._4kn_res_0x7f0ac656, (C563140Lw5[]) null, abstractBaseConfig, 0);
        AbstractBaseConfig abstractBaseConfig2 = new AbstractBaseConfig(abstractBaseConfig) { // from class: X.0LwF
            public final /* synthetic */ String LIZJ = "screenReaderFocusable";
            public final /* synthetic */ AbstractBaseConfig LJ;

            @Override // com.bytedance.android.accessibilityLib_Core.config.base.AbstractBaseConfig, com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig
            public final String name() {
                return this.LIZJ;
            }

            @Override // com.bytedance.android.accessibilityLib_Core.config.base.AbstractBaseConfig, com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig
            public final int LIZJ() {
                return this.LJ.LIZJ();
            }

            @Override // com.bytedance.android.accessibilityLib_Core.config.base.AbstractBaseConfig, com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig
            public final boolean LIZLLL() {
                return this.LJ.LIZLLL();
            }

            @Override // com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig
            public final void LIZ(ViewVirtualNode viewVirtualNode) {
                Intrinsics.checkNotNullParameter(viewVirtualNode, "<this>");
                aLambdaS65S0201000_13.invoke(viewVirtualNode);
            }

            {
                this.LJ = abstractBaseConfig;
            }
        };
        abstractBaseConfig2.build();
        C563350LwQ c563350LwQ = new C563350LwQ(abstractBaseConfig2);
        C563350LwQ c563350LwQ2 = abstractBaseConfig.LIZIZ;
        c563350LwQ2.getClass();
        boolean zAdd = c563350LwQ2.LIZIZ.add(c563350LwQ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("addNode success = ");
        sb2.append(zAdd);
        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
        AccessibilityCommonToolExtKt.LJ("after build,print treeinfo");
        abstractBaseConfig.LIZIZ.getClass();
    }
}
