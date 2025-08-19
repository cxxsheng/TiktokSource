package com.bytedance.android.livesdk.dsl.api;

import X.AbstractC1183704dM;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes23.dex */
public class NativeWidgetMap_tetris {
    public static Map<String, Class> collectWidgetClassMap() {
        HashMap map = new HashMap();
        map.put("LiveBackgroundRecyclableWidget", AbstractC1183704dM.class);
        map.put("LiveRecyclableWidget", LiveRecyclableWidget.class);
        map.put("LiveWidget", LiveWidget.class);
        return map;
    }
}
