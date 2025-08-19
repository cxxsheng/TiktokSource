package com.amap.api.maps2d.model;

import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.amap.api.interfaces.IMarker;
import com.amap.api.mapcore2d.cm;
import java.util.ArrayList;

/* loaded from: classes41.dex */
public final class Marker {
    public IMarker a;

    public void hideInfoWindow() {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.hideInfoWindow();
        }
    }

    public void showInfoWindow() {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.showInfoWindow();
        }
    }

    public String getId() {
        IMarker iMarker = this.a;
        if (iMarker == null) {
            return null;
        }
        return iMarker.getId();
    }

    public Object getObject() {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            return iMarker.getObject();
        }
        return null;
    }

    public LatLng getPosition() {
        IMarker iMarker = this.a;
        if (iMarker == null) {
            return null;
        }
        return iMarker.getPosition();
    }

    public String getSnippet() {
        IMarker iMarker = this.a;
        if (iMarker == null) {
            return null;
        }
        return iMarker.getSnippet();
    }

    public String getTitle() {
        IMarker iMarker = this.a;
        if (iMarker == null) {
            return null;
        }
        return iMarker.getTitle();
    }

    public float getZIndex() {
        IMarker iMarker = this.a;
        if (iMarker == null) {
            return 0.0f;
        }
        return iMarker.getZIndex();
    }

    public int hashCode() {
        IMarker iMarker = this.a;
        if (iMarker == null) {
            return super.hashCode();
        }
        return iMarker.hashCodeRemote();
    }

    public boolean isDraggable() {
        IMarker iMarker = this.a;
        if (iMarker == null) {
            return false;
        }
        return iMarker.isDraggable();
    }

    public boolean isInfoWindowShown() {
        IMarker iMarker = this.a;
        if (iMarker == null) {
            return false;
        }
        return iMarker.isInfoWindowShown();
    }

    public boolean isVisible() {
        IMarker iMarker = this.a;
        if (iMarker == null) {
            return false;
        }
        return iMarker.isVisible();
    }

    public void destroy() {
        try {
            IMarker iMarker = this.a;
            if (iMarker != null) {
                iMarker.destroy();
            }
        } catch (Exception e) {
            cm.a(e, "Marker", "destroy");
        }
    }

    public ArrayList<BitmapDescriptor> getIcons() {
        try {
            return this.a.getIcons();
        } catch (RemoteException e) {
            cm.a(e, "Marker", "getIcons");
            throw new RuntimeRemoteException(e);
        }
    }

    public int getPeriod() {
        try {
            return this.a.getPeriod();
        } catch (RemoteException e) {
            cm.a(e, "Marker", "getPeriod");
            throw new RuntimeRemoteException(e);
        }
    }

    public void remove() {
        try {
            IMarker iMarker = this.a;
            if (iMarker != null) {
                iMarker.remove();
            }
        } catch (Exception e) {
            cm.a(e, "Marker", "remove");
        }
    }

    public Marker(MarkerOptions markerOptions) {
    }

    public Marker(IMarker iMarker) {
        this.a = iMarker;
    }

    public void setDraggable(boolean z) {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.setDraggable(z);
        }
    }

    public void setObject(Object obj) {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.setObject(obj);
        }
    }

    public void setPosition(LatLng latLng) {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.setPosition(latLng);
        }
    }

    public void setSnippet(String str) {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.setSnippet(str);
        }
    }

    public void setTitle(String str) {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.setTitle(str);
        }
    }

    public void setVisible(boolean z) {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.setVisible(z);
        }
    }

    public void setZIndex(float f) {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.setZIndex(f);
        }
    }

    public void setIcon(BitmapDescriptor bitmapDescriptor) {
        IMarker iMarker = this.a;
        if (iMarker != null && bitmapDescriptor != null) {
            iMarker.setIcon(bitmapDescriptor);
        }
    }

    public boolean equals(Object obj) {
        IMarker iMarker;
        if (!(obj instanceof Marker) || (iMarker = this.a) == null) {
            return false;
        }
        return iMarker.equalsRemote(((Marker) obj).a);
    }

    public void setIcons(ArrayList<BitmapDescriptor> arrayList) {
        try {
            this.a.setIcons(arrayList);
        } catch (RemoteException e) {
            cm.a(e, "Marker", "setIcons");
            throw new RuntimeRemoteException(e);
        }
    }

    public void setPeriod(int i) {
        try {
            IMarker iMarker = this.a;
            if (iMarker != null) {
                iMarker.setPeriod(i);
            }
        } catch (RemoteException e) {
            cm.a(e, "Marker", "setPeriod");
            throw new RuntimeRemoteException(e);
        }
    }

    public void setRotateAngle(float f) {
        try {
            this.a.setRotateAngle(f);
        } catch (RemoteException e) {
            cm.a(e, "Marker", "setRotateAngle");
            throw new RuntimeRemoteException(e);
        }
    }

    public void setAnchor(float f, float f2) {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.setAnchor(f, f2);
        }
    }

    public void setPositionByPixels(int i, int i2) {
        try {
            IMarker iMarker = this.a;
            if (iMarker != null) {
                iMarker.setPositionByPixels(i, i2);
            }
        } catch (RemoteException e) {
            cm.a(e, "Marker", "setPositionByPixels");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
