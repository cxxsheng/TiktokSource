package com.bytedance.android.live.core.tetris.layer;

import X.InterfaceC1572905z2;
import android.content.Context;
import com.bytedance.android.live.core.tetris.componentx.ability.AbilityCenter;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class LayerContext {
    public final Context LIZ;
    public final InterfaceC1572905z2 LIZIZ;
    public ITemplateContext LIZJ;

    public InterfaceC1572905z2 LIZ() {
        return this.LIZIZ;
    }

    public final ITemplateContext getTemplateContext() {
        return this.LIZJ;
    }

    public final void setTemplateContext(ITemplateContext iTemplateContext) {
        this.LIZJ = iTemplateContext;
    }

    public LayerContext(Context context) {
        AbilityCenter abilityCenter = new AbilityCenter();
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = abilityCenter;
    }
}
