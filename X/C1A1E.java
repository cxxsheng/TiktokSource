package X;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import com.amap.api.maps2d.model.BitmapDescriptor;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.Marker;
import com.bytedane.aweme.map.api.IMarker;
import com.bytedane.aweme.map.api.data.SimpleLatLng;
import com.bytedane.aweme.map.api.service.MarkerClickListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1A1E, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A1E implements IMarker {
    public final Marker LIZ;
    public boolean LIZIZ;
    public MarkerClickListener LIZJ;
    public Function0<? extends Point> LIZLLL;

    @Override // com.bytedane.aweme.map.api.IMarker
    public final void setAlpha(float f) {
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final void setClickable(boolean z) {
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final void startAnimation(Object obj) {
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final MarkerClickListener getMarkerClickListener() {
        return this.LIZJ;
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final boolean getVisible() {
        return this.LIZIZ;
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final void destroy() {
        this.LIZ.destroy();
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final Object getData() {
        return this.LIZ.getObject();
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final float getZIndex() {
        return this.LIZ.getZIndex();
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final double getLat() {
        LatLng position = this.LIZ.getPosition();
        if (position != null) {
            return position.latitude;
        }
        return -1.0d;
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final double getLng() {
        LatLng position = this.LIZ.getPosition();
        if (position != null) {
            return position.longitude;
        }
        return -1.0d;
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final Rect getVisibleRect() {
        Point pointInvoke;
        BitmapDescriptor bitmapDescriptor;
        Bitmap bitmap;
        Function0<? extends Point> function0 = this.LIZLLL;
        if (function0 != null && (pointInvoke = function0.invoke()) != null) {
            ArrayList<BitmapDescriptor> icons = this.LIZ.getIcons();
            if (icons != null && (bitmapDescriptor = (BitmapDescriptor) CollectionsKt___CollectionsKt.firstOrNull((List) icons)) != null && (bitmap = bitmapDescriptor.getBitmap()) != null) {
                Rect rect = new Rect();
                rect.left = pointInvoke.x - (bitmap.getWidth() / 2);
                rect.right = pointInvoke.x + (bitmap.getWidth() / 2);
                rect.top = pointInvoke.y - bitmap.getHeight();
                rect.bottom = pointInvoke.y;
                return rect;
            }
            return new Rect();
        }
        return new Rect();
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final void setMarkerClickListener(MarkerClickListener markerClickListener) {
        this.LIZJ = markerClickListener;
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final void setVisible(boolean z) {
        this.LIZIZ = z;
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final void addClickListener(MarkerClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final void setData(Object obj) {
        this.LIZ.setObject(obj);
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final void setRotateAngle(float f) {
        this.LIZ.setRotateAngle(f);
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final void setZIndex(float f) {
        this.LIZ.setZIndex(f);
    }

    public C1A1E(Marker marker) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        this.LIZ = marker;
        this.LIZIZ = true;
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final void updateMarkerIcon(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.LIZ.setIcon(BitmapDescriptorFactory.fromBitmap(bitmap));
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final void setPosition(SimpleLatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        this.LIZ.setPosition(new LatLng(latLng.lat, latLng.lng));
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final void updateMarkerIcon(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.setIcon(BitmapDescriptorFactory.fromView(view));
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final void setAnchor(float f, float f2) {
        this.LIZ.setAnchor(f, f2);
    }

    @Override // com.bytedane.aweme.map.api.IMarker
    public final void setVisible(boolean z, boolean z2) {
        this.LIZIZ = z;
        this.LIZ.setVisible(z);
    }
}
