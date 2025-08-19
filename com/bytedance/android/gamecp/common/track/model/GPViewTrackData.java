package com.bytedance.android.gamecp.common.track.model;

import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GPViewTrackData {
    public Map<String, ? extends Object> attrs;
    public final GPTrackDataType dataType;
    public Map<String, ? extends Object> locationData;
    public final String name;
    public boolean needReportRouterAttr;
    public Map<String, ? extends Object> routerData;
    public WeakReference<TrackRegisterStrategy> trackStrategy;
    public final GPViewTrackType type;

    public final Map<String, Object> getAttrs() {
        return this.attrs;
    }

    public final GPTrackDataType getDataType() {
        return this.dataType;
    }

    public final Map<String, Object> getLocationData() {
        return this.locationData;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getNeedReportRouterAttr() {
        return this.needReportRouterAttr;
    }

    public final Map<String, Object> getRouterData() {
        return this.routerData;
    }

    public final WeakReference<TrackRegisterStrategy> getTrackStrategy() {
        return this.trackStrategy;
    }

    public final GPViewTrackType getType() {
        return this.type;
    }

    public final boolean isModuleData() {
        if (this.dataType == GPTrackDataType.MODULE) {
            return true;
        }
        return false;
    }

    public final boolean isPageData() {
        if (this.dataType == GPTrackDataType.PAGE) {
            return true;
        }
        return false;
    }

    public final boolean isRootView() {
        if (this.type == GPViewTrackType.ROOT_VIEW) {
            return true;
        }
        return false;
    }

    public final void setNeedReportRouterAttr(boolean z) {
        this.needReportRouterAttr = z;
    }

    public final void setTrackStrategy(WeakReference<TrackRegisterStrategy> weakReference) {
        this.trackStrategy = weakReference;
    }

    public final void setAttrs(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.attrs = map;
    }

    public final void setLocationData(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.locationData = map;
    }

    public final void setRouterData(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.routerData = map;
    }

    public GPViewTrackData(String name, Map<String, ? extends Object> attrs, GPViewTrackType type, GPTrackDataType dataType, Map<String, ? extends Object> routerData, Map<String, ? extends Object> locationData, boolean z, WeakReference<TrackRegisterStrategy> weakReference) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(routerData, "routerData");
        Intrinsics.checkNotNullParameter(locationData, "locationData");
        this.name = name;
        this.attrs = attrs;
        this.type = type;
        this.dataType = dataType;
        this.routerData = routerData;
        this.locationData = locationData;
        this.needReportRouterAttr = z;
        this.trackStrategy = weakReference;
    }
}
