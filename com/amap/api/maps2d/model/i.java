package com.amap.api.maps2d.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes41.dex */
public class i implements Parcelable.Creator<PolylineOptions> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PolylineOptions[] newArray(int i) {
        return new PolylineOptions[i];
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PolylineOptions createFromParcel(Parcel parcel) {
        boolean z;
        boolean z2;
        PolylineOptions polylineOptions = new PolylineOptions();
        ArrayList arrayList = new ArrayList();
        parcel.readTypedList(arrayList, LatLng.CREATOR);
        float f = parcel.readFloat();
        int i = parcel.readInt();
        float f2 = parcel.readFloat();
        boolean z3 = false;
        if (parcel.readByte() == 1) {
            z = true;
        } else {
            z = false;
        }
        polylineOptions.addAll(arrayList);
        polylineOptions.width(f);
        polylineOptions.color(i);
        polylineOptions.zIndex(f2);
        polylineOptions.visible(z);
        polylineOptions.a = parcel.readString();
        if (parcel.readByte() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (parcel.readByte() == 1) {
            z3 = true;
        }
        polylineOptions.geodesic(z2);
        polylineOptions.setDottedLine(z3);
        return polylineOptions;
    }
}
