package com.alibaba.a.a.g;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public class d implements Parcelable, com.alibaba.a.a.c.b {
    public static final Parcelable.Creator<d> CREATOR = new Parcelable.Creator<d>() { // from class: com.alibaba.a.a.g.d.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return d.a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i) {
            return new d[i];
        }
    };
    public Map<String, String> a;

    public d() {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
    }

    public static d a() {
        return (d) com.alibaba.a.a.c.a.a().a(d.class, new Object[0]);
    }

    public static d a(Parcel parcel) {
        d dVarA;
        try {
            dVarA = a();
            try {
                dVarA.a = parcel.readHashMap(d.class.getClassLoader());
                return dVarA;
            } catch (Throwable th) {
                th = th;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return dVarA;
            }
        } catch (Throwable th2) {
            th = th2;
            dVarA = null;
        }
    }

    public d a(d dVar) {
        Map<String, String> mapB;
        if (dVar != null && (mapB = dVar.b()) != null) {
            for (Map.Entry<String, String> entry : mapB.entrySet()) {
                this.a.put(entry.getKey(), entry.getValue() != null ? entry.getValue() : "null");
            }
        }
        return this;
    }

    public d a(String str, String str2) {
        Map<String, String> map = this.a;
        if (str2 == null) {
            str2 = "null";
        }
        map.put(str, str2);
        return this;
    }

    public void a(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.a.put(entry.getKey(), entry.getValue() != null ? entry.getValue() : "null");
        }
    }

    @Override // com.alibaba.a.a.c.b
    public void a(Object... objArr) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
    }

    public boolean a(String str) {
        return this.a.containsKey(str);
    }

    public String b(String str) {
        return this.a.get(str);
    }

    public Map<String, String> b() {
        return this.a;
    }

    @Override // com.alibaba.a.a.c.b
    public void d() {
        this.a.clear();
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
        Map<String, String> map = this.a;
        Map<String, String> map2 = ((d) obj).a;
        if (map == null) {
            if (map2 != null) {
                return false;
            }
        } else if (!map.equals(map2)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        Map<String, String> map = this.a;
        return 31 + (map == null ? 0 : map.hashCode());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.a);
    }
}
