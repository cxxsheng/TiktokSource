package com.amap.api.maps2d.model;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.mapcore2d.cm;

/* loaded from: classes41.dex */
public class l implements Parcelable.Creator<VisibleRegion> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VisibleRegion[] newArray(int i) {
        return new VisibleRegion[i];
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VisibleRegion createFromParcel(Parcel parcel) {
        LatLng latLng;
        LatLng latLng2;
        LatLng latLng3;
        LatLng latLng4;
        LatLngBounds latLngBounds;
        int i = parcel.readInt();
        try {
            latLng = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
            try {
                latLng2 = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
                try {
                    latLng3 = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
                    try {
                        latLng4 = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
                    } catch (BadParcelableException e) {
                        e = e;
                        latLng4 = null;
                    }
                } catch (BadParcelableException e2) {
                    e = e2;
                    latLng3 = null;
                    latLng4 = null;
                    cm.a(e, "VisibleRegionCreator", "createFromParcel");
                    latLngBounds = null;
                    return new VisibleRegion(i, latLng, latLng2, latLng3, latLng4, latLngBounds);
                }
            } catch (BadParcelableException e3) {
                e = e3;
                latLng2 = null;
                latLng3 = null;
                latLng4 = null;
                cm.a(e, "VisibleRegionCreator", "createFromParcel");
                latLngBounds = null;
                return new VisibleRegion(i, latLng, latLng2, latLng3, latLng4, latLngBounds);
            }
            try {
                latLngBounds = (LatLngBounds) parcel.readParcelable(LatLngBounds.class.getClassLoader());
            } catch (BadParcelableException e4) {
                e = e4;
                cm.a(e, "VisibleRegionCreator", "createFromParcel");
                latLngBounds = null;
                return new VisibleRegion(i, latLng, latLng2, latLng3, latLng4, latLngBounds);
            }
        } catch (BadParcelableException e5) {
            e = e5;
            latLng = null;
            latLng2 = null;
        }
        return new VisibleRegion(i, latLng, latLng2, latLng3, latLng4, latLngBounds);
    }

    public static void a(VisibleRegion visibleRegion, Parcel parcel, int i) {
        parcel.writeInt(visibleRegion.a());
        parcel.writeParcelable(visibleRegion.nearLeft, i);
        parcel.writeParcelable(visibleRegion.nearRight, i);
        parcel.writeParcelable(visibleRegion.farLeft, i);
        parcel.writeParcelable(visibleRegion.farRight, i);
        parcel.writeParcelable(visibleRegion.latLngBounds, i);
    }
}
