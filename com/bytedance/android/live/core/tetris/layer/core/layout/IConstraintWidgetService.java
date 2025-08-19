package com.bytedance.android.live.core.tetris.layer.core.layout;

import X.C1633906Le;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.tetris.ConstraintWidgetService")
/* loaded from: classes34.dex */
public interface IConstraintWidgetService extends IService {
    C1633906Le getViewWidget(ConstraintLayout constraintLayout, View view);
}
