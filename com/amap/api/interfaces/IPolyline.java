package com.amap.api.interfaces;

import com.amap.api.maps2d.model.LatLng;
import java.util.List;

/* loaded from: classes41.dex */
public interface IPolyline extends IOverlay {
    int getColor();

    List<LatLng> getPoints();

    float getWidth();

    boolean isDottedLine();

    boolean isGeodesic();

    void setColor(int i);

    void setDottedLine(boolean z);

    void setGeodesic(boolean z);

    void setPoints(List<LatLng> list);

    void setWidth(float f);
}
