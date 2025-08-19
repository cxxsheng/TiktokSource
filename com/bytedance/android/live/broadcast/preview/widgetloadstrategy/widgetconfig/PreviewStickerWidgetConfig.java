package com.bytedance.android.live.broadcast.preview.widgetloadstrategy.widgetconfig;

import X.InterfaceC1444970nb2;
import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetPriority;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* loaded from: classes25.dex */
public final class PreviewStickerWidgetConfig implements InterfaceC1444970nb2 {
    public final Lazy LIZ;

    @Override // X.InterfaceC1444970nb2
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC1444970nb2
    public final Integer getContainerId() {
        return null;
    }

    @Override // X.InterfaceC1444970nb2
    public final String getIdentity() {
        return "STICKER";
    }

    @Override // X.InterfaceC1444970nb2
    public final Widget LIZJ() {
        return (Widget) this.LIZ.getValue();
    }

    public PreviewStickerWidgetConfig() {
        PreviewWidgetPriority previewWidgetPriority = PreviewWidgetPriority.P0;
        this.LIZ = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(167));
    }
}
