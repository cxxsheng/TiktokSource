package com.bytedance.android.live.broadcast.view;

import X.C1442150nWU;
import X.C289910BHu;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewDailyAddPoiSelectDialog extends PreviewAddPoiSelectDialog {
    public static final C1442150nWU Companion = new Object() { // from class: X.0nWU
    };

    @Override // com.bytedance.android.live.broadcast.view.PreviewAddPoiSelectDialog
    public int getLocationShowState() {
        Integer numLIZ = LivePluginProperties.LIZJ.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        return numLIZ.intValue();
    }

    @Override // com.bytedance.android.live.broadcast.view.PreviewAddPoiSelectDialog
    public void setLocationShowState(int i) {
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LIZJ;
        Integer numValueOf = Integer.valueOf(i);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, numValueOf);
    }
}
