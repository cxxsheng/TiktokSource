package com.bytedance.android.live.broadcast.preview.v2.component.listener;

import X.C0QKM;
import X.InterfaceC1444520naJ;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ComponentLoadedWithRoomCreateInfoHandler implements InterfaceC1444520naJ {
    public final PreviewWidgetContext LIZ;

    public ComponentLoadedWithRoomCreateInfoHandler(PreviewWidgetContext previewWidgetContext) {
        Intrinsics.checkNotNullParameter(previewWidgetContext, "previewWidgetContext");
        this.LIZ = previewWidgetContext;
    }

    @Override // X.InterfaceC1444520naJ
    public final void LIZ(C0QKM desc, Widget widget) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(widget, "widget");
        DataContextExtensionKt.LIZIZ(this.LIZ.kl1(), new ALambdaS914S0100000_30(widget, 242));
    }
}
