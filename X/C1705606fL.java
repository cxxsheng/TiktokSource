package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.ies.sdk.widgets.Widget;

/* renamed from: X.06fL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1705606fL extends RecyclableWidgetManager {
    public static final /* synthetic */ int k = 0;
    public InterfaceC1705506fK j;

    @Override // com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager, com.bytedance.ies.sdk.widgets.WidgetManager
    public final void continueLoad(Widget widget, ViewGroup viewGroup, View view) {
        InterfaceC1705506fK interfaceC1705506fK = this.j;
        if (interfaceC1705506fK != null) {
            interfaceC1705506fK.intercept();
        } else {
            super.continueLoad(widget, viewGroup, view);
        }
    }
}
