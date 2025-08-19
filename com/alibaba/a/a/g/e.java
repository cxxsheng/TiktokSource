package com.alibaba.a.a.g;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;

/* loaded from: classes41.dex */
public class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new Parcelable.Creator<e>() { // from class: com.alibaba.a.a.g.e.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e createFromParcel(Parcel parcel) {
            return e.a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e[] newArray(int i) {
            return new e[i];
        }
    };
    public Double a;
    public Double b;
    public String c;
    public Double d;

    public e(String str, Double d, Double d2, Double d3) {
        Double dValueOf = Double.valueOf(0.0d);
        this.a = dValueOf;
        this.b = dValueOf;
        this.d = dValueOf;
        this.a = d2;
        this.b = d3;
        this.c = str;
        this.d = Double.valueOf(d != null ? d.doubleValue() : 0.0d);
    }

    public static e a(Parcel parcel) {
        try {
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            return new e(parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), dValueOf);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public Double a() {
        return this.b;
    }

    public boolean a(g gVar) {
        Double dValueOf = Double.valueOf(gVar.e());
        if (dValueOf == null) {
            return false;
        }
        if (this.a == null || dValueOf.doubleValue() >= this.a.doubleValue()) {
            return this.b == null || dValueOf.doubleValue() <= this.b.doubleValue();
        }
        return false;
    }

    public String b() {
        return this.c;
    }

    public Double c() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        String str = this.c;
        String str2 = ((e) obj).c;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.c;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        try {
            parcel.writeInt(this.b == null ? 0 : 1);
            Double d = this.b;
            if (d != null) {
                parcel.writeDouble(d.doubleValue());
            }
            parcel.writeInt(this.a == null ? 0 : 1);
            Double d2 = this.a;
            if (d2 != null) {
                parcel.writeDouble(d2.doubleValue());
            }
            parcel.writeString(this.c);
            parcel.writeInt(this.d != null ? 1 : 0);
            Double d3 = this.d;
            if (d3 != null) {
                parcel.writeDouble(d3.doubleValue());
            }
        } catch (Throwable unused) {
        }
    }
}
