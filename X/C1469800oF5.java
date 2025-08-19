package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAudienceServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oF5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469800oF5 extends LiveWidget {
    public InterfaceC1470050oFU a;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC1470050oFU interfaceC1470050oFU = this.a;
        if (interfaceC1470050oFU != null) {
            interfaceC1470050oFU.onDestroy();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C1473370oKq.LIZIZ(PerformanceScene.MINI_APP_CONTEXT).LJIIL(null, "widget_created");
        OpenPlatformAudienceServiceImpl.Companion.getClass();
        C1469280oEF c1469280oEF = (C1469280oEF) OpenPlatformAudienceServiceImpl.diComponent;
        c1469280oEF.getClass();
        InterfaceC1470050oFU interfaceC1470050oFU = c1469280oEF.LIZ.LIZLLL.get();
        this.a = interfaceC1470050oFU;
        if (interfaceC1470050oFU != null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            interfaceC1470050oFU.LJFF(context, dataCenter);
        }
    }
}
