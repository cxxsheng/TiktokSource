package com.bytedance.android.live.core.tetris.template.config;

import X.C06LK;
import X.InterfaceC15965066u;
import X.InterfaceC16002068f;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class IWidgetElementConfig<T extends LayerContext> extends IElementConfig<T> implements C06LK {
    @Override // X.C06LK
    public /* bridge */ /* synthetic */ Object[] getArgs() {
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.template.config.IElementConfig
    public C06LK getElementAttribute() {
        return this;
    }

    @Override // X.C06LK
    public boolean isHighPriorityAsyncLoad() {
        return false;
    }

    @Override // X.C06LK
    public boolean isServiceWidget() {
        return false;
    }

    public boolean loadAsync() {
        return true;
    }

    public /* bridge */ /* synthetic */ boolean mergeMode() {
        return false;
    }

    @Override // X.C06LK
    public /* bridge */ /* synthetic */ boolean needBuildContainer() {
        return true;
    }

    public void setArgs(Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
    }

    @Override // X.C06LK
    public ViewGroup widgetContainer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public /* bridge */ /* synthetic */ InterfaceC15965066u widgetFactory() {
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.template.config.IElementConfig
    public /* bridge */ /* synthetic */ InterfaceC16002068f getElementAttribute() {
        getElementAttribute();
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IWidgetElementConfig(T layerContext) {
        super(layerContext);
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
    }
}
