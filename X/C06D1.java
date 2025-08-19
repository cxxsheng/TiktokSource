package X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.06D1, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C06D1 {
    LayerDescriptor<? extends LayerContext> getAnchorStatusPanelDescriptor();

    LayerDescriptor<? extends LayerContext> getAnchorStatusPanelEntranceDescriptor();

    LayerDescriptor<? extends LayerContext> getMockPanelEntranceDescriptor();

    ViewModel provideStatusPanelContext(Context context, DataCenter dataCenter);
}
