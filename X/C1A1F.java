package X;

import android.graphics.Bitmap;
import android.view.View;
import com.amap.api.maps2d.model.BitmapDescriptor;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.Marker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.map.api.model.BDLatLng;
import com.bytedance.map.api.model.IMarker;
import com.bytedance.map.api.monitor.MapMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* renamed from: X.1A1F, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A1F implements IMarker {
    public final Marker LIZ;
    public final String LIZIZ;
    public boolean LIZJ;

    @Override // com.bytedance.map.api.model.IMarker
    public final Object getData() {
        return null;
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final void setAlpha(float f) {
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final void setClickable(boolean z) {
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final void setData(Object obj) {
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final void setToTop() {
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final void startAnimation(Object obj) {
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final boolean isSelected() {
        return this.LIZJ;
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final void destroy() throws JSONException {
        try {
            this.LIZ.destroy();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DMarker", "des", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final String getSnippet() throws JSONException {
        try {
            return this.LIZ.getSnippet();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DMarker", "getSnippet", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
            return null;
        }
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final String getTitle() throws JSONException {
        try {
            return this.LIZ.getTitle();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DMarker", "gtit", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
            return null;
        }
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final void hideInfoWindow() throws JSONException {
        try {
            this.LIZ.hideInfoWindow();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DMarker", "hideInfoWindow", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final boolean isInfoWindowShown() throws JSONException {
        try {
            return this.LIZ.isInfoWindowShown();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DMarker", "isInfoWindowShown", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
            return false;
        }
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final boolean isVisible() throws JSONException {
        try {
            return this.LIZ.isVisible();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DMarker", "isvis", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
            return false;
        }
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final void remove() throws JSONException {
        try {
            this.LIZ.remove();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DMarker", "rem", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final void showInfoWindow() throws JSONException {
        try {
            this.LIZ.showInfoWindow();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DMarker", "showInfoWindow", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final BDLatLng getPosition() throws JSONException {
        try {
            LatLng position = this.LIZ.getPosition();
            return new BDLatLng(position.latitude, position.longitude);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DMarker", "gpos", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
            return new BDLatLng(0.0d, 0.0d);
        }
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final void setSelected(boolean z) {
        this.LIZJ = z;
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final void setRotateAngle(float f) throws JSONException {
        try {
            this.LIZ.setRotateAngle(f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DMarker", "setRotateAngle", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final void setVisible(boolean z) throws JSONException {
        try {
            this.LIZ.setVisible(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DMarker", "setVisible", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final void setZIndex(float f) throws JSONException {
        try {
            this.LIZ.setZIndex(f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DMarker", "setZIndex", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final void updateMarkerIcon(View view) throws JSONException {
        try {
            this.LIZ.setIcon(BitmapDescriptorFactory.fromView(view));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DMarker", "updateMarkerIcon", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final void setIcons(List<Bitmap> list) throws JSONException {
        try {
            ArrayList<BitmapDescriptor> arrayList = new ArrayList<>();
            Iterator<Bitmap> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(BitmapDescriptorFactory.fromBitmap(it.next()));
            }
            this.LIZ.setIcons(arrayList);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DMarker", "setIcons", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final void updateMarkerIcon(Bitmap bitmap) throws JSONException {
        try {
            this.LIZ.setIcon(BitmapDescriptorFactory.fromBitmap(bitmap));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DMarker", "updateMarkerIcon", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    @Override // com.bytedance.map.api.model.IMarker
    public final void updatePosition(BDLatLng bDLatLng) throws JSONException {
        try {
            this.LIZ.setPosition(new LatLng(bDLatLng.getLatitude(), bDLatLng.getLongitude()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.amap2d.mo.Ali2DMarker", "upos", "java/lang/Exception", ProfileManager.VERSION);
            MapMonitor.amapExceptionMonitor(e);
        }
    }

    public C1A1F(Marker marker, String str) {
        this.LIZ = marker;
        this.LIZIZ = str;
    }
}
