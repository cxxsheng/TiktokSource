package com.amap.api.maps2d;

import com.amap.api.interfaces.MapCameraMessage;

/* loaded from: classes41.dex */
public final class CameraUpdate {
    public MapCameraMessage a;

    public MapCameraMessage getCameraUpdateFactoryDelegate() {
        return this.a;
    }

    public CameraUpdate(MapCameraMessage mapCameraMessage) {
        this.a = mapCameraMessage;
    }
}
