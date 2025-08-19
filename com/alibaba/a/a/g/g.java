package com.alibaba.a.a.g;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;

/* loaded from: classes41.dex */
public class g implements Parcelable, com.alibaba.a.a.c.b {
    public static final Parcelable.Creator<g> CREATOR = new Parcelable.Creator<g>() { // from class: com.alibaba.a.a.g.g.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public g createFromParcel(Parcel parcel) {
            return g.a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public g[] newArray(int i) {
            return new g[i];
        }
    };
    public boolean a;
    public Double b;
    public double c;

    public static g a() {
        return (g) com.alibaba.a.a.c.a.a().a(g.class, new Object[0]);
    }

    public static g a(Parcel parcel) {
        g gVarA = null;
        try {
            boolean z = parcel.readInt() != 0;
            Double dValueOf = Double.valueOf(parcel.readDouble());
            double d = parcel.readDouble();
            gVarA = a();
            gVarA.a = z;
            gVarA.b = dValueOf;
            gVarA.c = d;
            return gVarA;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return gVarA;
        }
    }

    public void a(double d) {
        this.b = Double.valueOf(d);
    }

    public synchronized void a(g gVar) {
        if (gVar == null) {
            return;
        }
        try {
            this.c += gVar.e();
            if (gVar.b() != null) {
                if (this.b == null) {
                    this.b = Double.valueOf(0.0d);
                }
                this.b = Double.valueOf(this.b.doubleValue() + gVar.b().doubleValue());
            }
        } catch (Throwable unused) {
        }
    }

    public void a(boolean z) {
        this.a = z;
    }

    @Override // com.alibaba.a.a.c.b
    public synchronized void a(Object... objArr) {
        if (objArr == null) {
            return;
        }
        if (objArr.length > 0) {
            this.c = ((Double) objArr[0]).doubleValue();
        }
        if (objArr.length > 1) {
            this.b = (Double) objArr[1];
            this.a = false;
        }
    }

    public Double b() {
        return this.b;
    }

    public void b(double d) {
        this.c = d;
    }

    public boolean c() {
        return this.a;
    }

    @Override // com.alibaba.a.a.c.b
    public synchronized void d() {
        this.c = 0.0d;
        this.b = null;
        this.a = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double e() {
        return this.c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        try {
            parcel.writeInt(this.a ? 1 : 0);
            Double d = this.b;
            parcel.writeDouble(d == null ? 0.0d : d.doubleValue());
            parcel.writeDouble(this.c);
        } catch (Throwable unused) {
        }
    }
}
