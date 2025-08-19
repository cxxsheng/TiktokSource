package com.alibaba.a.a;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import java.util.Map;

/* loaded from: classes33.dex */
public class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new Parcelable.Creator<g>() { // from class: com.alibaba.a.a.g.1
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
    public Integer a;
    public String b;
    public String c;
    public com.alibaba.a.a.g.d d;
    public String e;
    public Map<String, String> f;

    public static g a(Parcel parcel) {
        g gVar = new g();
        try {
            gVar.d = (com.alibaba.a.a.g.d) parcel.readParcelable(g.class.getClassLoader());
            gVar.a = Integer.valueOf(parcel.readInt());
            gVar.b = parcel.readString();
            gVar.c = parcel.readString();
            gVar.e = parcel.readString();
            gVar.f = parcel.readHashMap(g.class.getClassLoader());
            return gVar;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return gVar;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.d, i);
        parcel.writeInt(this.a.intValue());
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.e);
        parcel.writeMap(this.f);
    }
}
