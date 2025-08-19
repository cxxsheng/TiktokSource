package com.alibaba.a.a.g;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public class f implements Parcelable {
    public static final Parcelable.Creator<f> CREATOR = new Parcelable.Creator<f>() { // from class: com.alibaba.a.a.g.f.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public f createFromParcel(Parcel parcel) {
            return f.a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public f[] newArray(int i) {
            return new f[i];
        }
    };
    public List<e> a = new ArrayList(3);

    public static f a() {
        return new f();
    }

    public static f a(Parcel parcel) {
        f fVarA = a();
        try {
            Parcelable[] parcelableArray = parcel.readParcelableArray(f.class.getClassLoader());
            if (parcelableArray != null) {
                ArrayList arrayList = new ArrayList(parcelableArray.length);
                for (Parcelable parcelable : parcelableArray) {
                    arrayList.add((e) parcelable);
                }
                fVarA.a = arrayList;
                return fVarA;
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return fVarA;
    }

    public e a(String str) {
        for (e eVar : this.a) {
            if (eVar.b().equals(str)) {
                return eVar;
            }
        }
        return null;
    }

    public f a(e eVar) {
        if (!this.a.contains(eVar)) {
            this.a.add(eVar);
        }
        return this;
    }

    public boolean a(h hVar) {
        if (this.a == null) {
            return true;
        }
        if (hVar == null) {
            return false;
        }
        for (int i = 0; i < this.a.size(); i++) {
            e eVar = this.a.get(i);
            if (eVar != null) {
                String strB = eVar.b();
                if (!hVar.b(strB) || !eVar.a(hVar.a(strB))) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<e> b() {
        return this.a;
    }

    public void b(h hVar) {
        List<e> list = this.a;
        if (list == null || hVar == null) {
            return;
        }
        for (e eVar : list) {
            if (eVar.c() != null && hVar.a(eVar.b()) == null) {
                hVar.a(eVar.b(), eVar.c().doubleValue());
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        e[] eVarArr;
        List<e> list = this.a;
        if (list != null) {
            try {
                Object[] array = list.toArray();
                if (array != null) {
                    eVarArr = new e[array.length];
                    for (int i2 = 0; i2 < array.length; i2++) {
                        eVarArr[i2] = (e) array[i2];
                    }
                } else {
                    eVarArr = null;
                }
                parcel.writeParcelableArray(eVarArr, i);
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
