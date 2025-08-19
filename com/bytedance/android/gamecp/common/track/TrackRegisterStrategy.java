package com.bytedance.android.gamecp.common.track;

import X.C11H5;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes35.dex */
public abstract class TrackRegisterStrategy {
    public boolean enablePageAutoRouteData() {
        return false;
    }

    public boolean enableViewEffectiveDetachCheck() {
        return false;
    }

    public int getAutoReportStrategy() {
        return 0;
    }

    public C11H5 getGPTrackShowConfig() {
        return null;
    }

    public float getViewAppearRectLimit() {
        return 0.5f;
    }

    public Map<String, Object> getClickTempExtraAttrs() {
        return new HashMap();
    }

    public Map<String, Object> getDurationTempExtraAttrs() {
        return new HashMap();
    }

    public Map<String, Object> getShowExtraAttrs() {
        return new HashMap();
    }
}
