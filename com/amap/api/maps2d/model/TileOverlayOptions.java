package com.amap.api.maps2d.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes41.dex */
public final class TileOverlayOptions implements Parcelable {
    public static final k CREATOR = new k();
    public final int a;
    public TileProvider b;
    public boolean c;
    public float d;
    public int e;
    public int f;
    public String g;
    public boolean h;
    public boolean i;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDiskCacheDir() {
        return this.g;
    }

    public boolean getDiskCacheEnabled() {
        return this.i;
    }

    public int getDiskCacheSize() {
        return this.f;
    }

    public int getMemCacheSize() {
        return this.e;
    }

    public boolean getMemoryCacheEnabled() {
        return this.h;
    }

    public TileProvider getTileProvider() {
        return this.b;
    }

    public float getZIndex() {
        return this.d;
    }

    public boolean isVisible() {
        return this.c;
    }

    public TileOverlayOptions() {
        this.c = true;
        this.e = 5120;
        this.f = 20480;
        this.h = true;
        this.i = true;
        this.a = 1;
    }

    public TileOverlayOptions diskCacheDir(String str) {
        this.g = str;
        return this;
    }

    public TileOverlayOptions diskCacheEnabled(boolean z) {
        this.i = z;
        return this;
    }

    public TileOverlayOptions memCacheSize(int i) {
        this.e = i;
        return this;
    }

    public TileOverlayOptions memoryCacheEnabled(boolean z) {
        this.h = z;
        return this;
    }

    public TileOverlayOptions tileProvider(TileProvider tileProvider) {
        this.b = tileProvider;
        return this;
    }

    public TileOverlayOptions visible(boolean z) {
        this.c = z;
        return this;
    }

    public TileOverlayOptions zIndex(float f) {
        this.d = f;
        return this;
    }

    public TileOverlayOptions diskCacheSize(int i) {
        this.f = i * 1024;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeValue(this.b);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeString(this.g);
        parcel.writeByte(this.h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
    }

    public TileOverlayOptions(int i, IBinder iBinder, boolean z, float f) {
        this.e = 5120;
        this.f = 20480;
        this.h = true;
        this.i = true;
        this.a = i;
        this.c = z;
        this.d = f;
    }
}
