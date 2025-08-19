package com.amap.api.mapcore2d;

import android.graphics.Canvas;
import android.graphics.Rect;
import com.amap.api.interfaces.IMarker;
import com.amap.api.maps2d.model.LatLng;

/* loaded from: classes41.dex */
public interface ab extends IMarker, ac {
    Rect a();

    void a(Canvas canvas, y yVar);

    void a(LatLng latLng);

    s b();
}
