package com.amap.api.maps2d;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.maps2d.model.CameraPosition;

/* loaded from: classes41.dex */
public class AMapOptions implements Parcelable {
    public static final AMapOptionsCreator CREATOR = new AMapOptionsCreator();
    public int a = 1;
    public boolean b = true;
    public boolean c = true;
    public boolean d = true;
    public boolean e;
    public CameraPosition f;
    public boolean g;
    public boolean h;
    public int i;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CameraPosition getCamera() {
        return this.f;
    }

    public int getLogoPosition() {
        return this.i;
    }

    public int getMapType() {
        return this.a;
    }

    public Boolean getCompassEnabled() {
        return Boolean.valueOf(this.g);
    }

    public Boolean getScaleControlsEnabled() {
        return Boolean.valueOf(this.h);
    }

    public Boolean getScrollGesturesEnabled() {
        return Boolean.valueOf(this.b);
    }

    public Boolean getZOrderOnTop() {
        return Boolean.valueOf(this.e);
    }

    public Boolean getZoomControlsEnabled() {
        return Boolean.valueOf(this.d);
    }

    public Boolean getZoomGesturesEnabled() {
        return Boolean.valueOf(this.c);
    }

    public AMapOptions camera(CameraPosition cameraPosition) {
        this.f = cameraPosition;
        return this;
    }

    public AMapOptions compassEnabled(boolean z) {
        this.g = z;
        return this;
    }

    public AMapOptions logoPosition(int i) {
        this.i = i;
        return this;
    }

    public AMapOptions mapType(int i) {
        this.a = i;
        return this;
    }

    public AMapOptions scaleControlsEnabled(boolean z) {
        this.h = z;
        return this;
    }

    public AMapOptions scrollGesturesEnabled(boolean z) {
        this.b = z;
        return this;
    }

    public AMapOptions zOrderOnTop(boolean z) {
        this.e = z;
        return this;
    }

    public AMapOptions zoomControlsEnabled(boolean z) {
        this.d = z;
        return this;
    }

    public AMapOptions zoomGesturesEnabled(boolean z) {
        this.c = z;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f, i);
        parcel.writeInt(this.a);
        parcel.writeBooleanArray(new boolean[]{this.b, this.c, this.d, this.e, this.g, this.h});
    }
}
