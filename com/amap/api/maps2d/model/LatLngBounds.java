package com.amap.api.maps2d.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.cm;
import com.amap.api.maps2d.AMapException;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public final class LatLngBounds implements Parcelable {
    public static final e CREATOR = new e();
    public final int a;
    public final LatLng northeast;
    public final LatLng southwest;

    public static double c(double d, double d2) {
        return ((d - d2) + 360.0d) % 360.0d;
    }

    public static double d(double d, double d2) {
        return ((d2 - d) + 360.0d) % 360.0d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int a() {
        return this.a;
    }

    public static Builder builder() {
        return new Builder();
    }

    public int hashCode() {
        return cm.a(new Object[]{this.southwest, this.northeast});
    }

    public String toString() {
        return cm.a(cm.a("southwest", this.southwest), cm.a("northeast", this.northeast));
    }

    public static final class Builder {
        public double a = Double.POSITIVE_INFINITY;
        public double b = Double.NEGATIVE_INFINITY;
        public double c = Double.NaN;
        public double d = Double.NaN;

        public LatLngBounds build() {
            try {
                if (Double.isNaN(this.c)) {
                    return null;
                }
                double d = this.c;
                double d2 = this.d;
                if (d > d2) {
                    this.c = d2;
                    this.d = d;
                }
                double d3 = this.a;
                double d4 = this.b;
                if (d3 > d4) {
                    this.a = d4;
                    this.b = d3;
                }
                return new LatLngBounds(new LatLng(this.a, this.c), new LatLng(this.b, this.d));
            } catch (Throwable th) {
                cm.a(th, "LatLngBounds", "build");
                return null;
            }
        }

        private boolean a(double d) {
            double d2 = this.c;
            double d3 = this.d;
            if (d2 <= d3) {
                if (d2 > d || d > d3) {
                    return false;
                }
                return true;
            }
            if (d2 > d && d > d3) {
                return false;
            }
            return true;
        }

        public Builder include(LatLng latLng) {
            if (latLng == null) {
                return this;
            }
            this.a = Math.min(this.a, latLng.latitude);
            this.b = Math.max(this.b, latLng.latitude);
            double d = latLng.longitude;
            if (Double.isNaN(this.c)) {
                this.c = d;
                this.d = d;
            } else if (!a(d)) {
                if (LatLngBounds.c(this.c, d) < LatLngBounds.d(this.d, d)) {
                    this.c = d;
                    return this;
                }
                this.d = d;
                return this;
            }
            return this;
        }
    }

    private boolean a(double d) {
        if (this.southwest.latitude <= d && d <= this.northeast.latitude) {
            return true;
        }
        return false;
    }

    public boolean contains(LatLng latLng) {
        if (latLng == null || !a(latLng.latitude) || !b(latLng.longitude)) {
            return false;
        }
        return true;
    }

    public boolean intersects(LatLngBounds latLngBounds) {
        if (latLngBounds == null) {
            return false;
        }
        if (!a(latLngBounds) && !latLngBounds.a(this)) {
            return false;
        }
        return true;
    }

    private boolean b(double d) {
        double d2 = this.southwest.longitude;
        double d3 = this.northeast.longitude;
        if (d2 <= d3) {
            if (d2 > d || d > d3) {
                return false;
            }
            return true;
        }
        if (d2 > d && d > d3) {
            return false;
        }
        return true;
    }

    public boolean contains(LatLngBounds latLngBounds) {
        if (latLngBounds == null || !contains(latLngBounds.southwest) || !contains(latLngBounds.northeast)) {
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        if (this.southwest.equals(latLngBounds.southwest) && this.northeast.equals(latLngBounds.northeast)) {
            return true;
        }
        return false;
    }

    private boolean a(LatLngBounds latLngBounds) {
        LatLng latLng;
        LatLng latLng2;
        LatLng latLng3;
        LatLng latLng4;
        if (latLngBounds == null || (latLng = latLngBounds.northeast) == null || (latLng2 = latLngBounds.southwest) == null || (latLng3 = this.northeast) == null || (latLng4 = this.southwest) == null) {
            return false;
        }
        double d = latLng.longitude;
        double d2 = latLng2.longitude + d;
        double d3 = latLng3.longitude;
        double d4 = latLng4.longitude;
        double d5 = (d2 - d3) - d4;
        double d6 = ((d3 - d4) + d) - d4;
        double d7 = latLng.latitude;
        double d8 = latLng2.latitude;
        double d9 = latLng3.latitude;
        double d10 = latLng4.latitude;
        double d11 = ((d7 + d8) - d9) - d10;
        double d12 = ((d9 - d10) + d7) - d8;
        if (Math.abs(d5) >= d6 || Math.abs(d11) >= d12) {
            return false;
        }
        return true;
    }

    public LatLngBounds including(LatLng latLng) {
        if (latLng == null) {
            return this;
        }
        double dMin = Math.min(this.southwest.latitude, latLng.latitude);
        double dMax = Math.max(this.northeast.latitude, latLng.latitude);
        double d = this.northeast.longitude;
        double d2 = this.southwest.longitude;
        double d3 = latLng.longitude;
        if (!b(d3)) {
            c(d2, d3);
            d(d, d3);
        }
        try {
            return new LatLngBounds(new LatLng(dMin, d3), new LatLng(dMax, d3));
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return this;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        e.a(this, parcel, i);
    }

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        this(1, latLng, latLng2);
    }

    public LatLngBounds(int i, LatLng latLng, LatLng latLng2) throws AMapException {
        if (latLng != null) {
            if (latLng2 != null) {
                if (latLng2.latitude >= latLng.latitude) {
                    this.a = i;
                    this.southwest = latLng;
                    this.northeast = latLng2;
                    return;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("southern latitude exceeds northern latitude (");
                    sb.append(latLng.latitude);
                    sb.append(" > ");
                    sb.append(latLng2.latitude);
                    sb.append(")");
                    throw new AMapException(StringBuilderCache.release(sb));
                }
            }
            throw new AMapException("null northeast");
        }
        throw new AMapException("null southwest");
    }
}
