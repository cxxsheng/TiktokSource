package com.amap.api.maps2d.model;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.cm;

/* loaded from: classes41.dex */
public final class BitmapDescriptor implements Parcelable, Cloneable {
    public static final a a = new a();
    public int b;
    public int c;
    public Bitmap d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bitmap getBitmap() {
        return this.d;
    }

    public int getHeight() {
        return this.c;
    }

    public int getWidth() {
        return this.b;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public BitmapDescriptor m192clone() {
        try {
            return new BitmapDescriptor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(this.d), this.b, this.c);
        } catch (Throwable th) {
            cm.a(th, "BitmapDescriptor", "clone");
            return null;
        }
    }

    public void recycle() {
        Bitmap bitmap = this.d;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.d.recycle();
            this.d = null;
        }
    }

    public BitmapDescriptor(Bitmap bitmap) {
        if (bitmap != null) {
            this.b = bitmap.getWidth();
            this.c = bitmap.getHeight();
            this.d = bitmap;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.d, i);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
    }

    public BitmapDescriptor(Bitmap bitmap, int i, int i2) {
        this.b = i;
        this.c = i2;
        this.d = bitmap;
    }
}
