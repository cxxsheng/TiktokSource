package com.bytedance.android.livesdk.dsl.api;

import X.AbstractC1778606r7;
import X.C1689606cl;
import com.bytedance.android.live.componentsmarket.impl.components.anchorinfo.CommonMergeAnchorInfoWidget;
import com.bytedance.android.live.componentsmarket.impl.components.anchorinfo.MediaAnchorInfoWidget;
import com.bytedance.android.live.componentsmarket.impl.components.kmp.KmpElementWrapper;
import com.bytedance.android.live.componentsmarket.impl.components.titledetail.LiveTitleDetailWidget;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes34.dex */
public class NativeWidgetMap_livecomponentsmarketimpl {
    public static Map<String, Class> collectWidgetClassMap() {
        HashMap map = new HashMap();
        map.put("BaseComponentsWidget", AbstractC1778606r7.class);
        map.put("CommonMergeAnchorInfoWidget", CommonMergeAnchorInfoWidget.class);
        map.put("MediaAnchorInfoWidget", MediaAnchorInfoWidget.class);
        map.put("KmpElementWrapper", KmpElementWrapper.class);
        map.put("LiveTitleDetailWidget", LiveTitleDetailWidget.class);
        map.put("RoomCountWidget", C1689606cl.class);
        return map;
    }
}
