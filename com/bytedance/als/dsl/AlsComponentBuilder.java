package com.bytedance.als.dsl;

import X.AbstractC1386510m4k;
import X.C0GW1;
import X.C2269431DlS;
import X.C682400Qix;
import X.InterfaceC419010GOi;
import com.bytedance.als.AttachOption;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AlsComponentBuilder {
    public final AbstractC1386510m4k LIZ;

    public final AbstractC1386510m4k LIZIZ() {
        return this.LIZ;
    }

    public AlsComponentBuilder(AbstractC1386510m4k alsLogicContainer) {
        Intrinsics.checkNotNullParameter(alsLogicContainer, "alsLogicContainer");
        this.LIZ = alsLogicContainer;
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(C682400Qix.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC419010GOi.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        alsLogicContainer.LIZ(null, attachOption, null, InterfaceC419010GOi.class, C682400Qix.class, new ALambdaS489S0200000_16(new C0GW1(), this, 0));
    }

    public static void LIZ(LogicComponent component, long j) {
        Intrinsics.checkNotNullParameter(component, "component");
        component.afterInit$als_release(j);
    }
}
