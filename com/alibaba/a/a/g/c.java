package com.alibaba.a.a.g;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new Parcelable.Creator<c>() { // from class: com.alibaba.a.a.g.c.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return c.a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i) {
            return new c[i];
        }
    };
    public List<b> a = new ArrayList(3);

    public static c a() {
        return new c();
    }

    public static c a(Parcel parcel) {
        c cVarA = a();
        try {
            Parcelable[] parcelableArray = parcel.readParcelableArray(c.class.getClassLoader());
            if (parcelableArray != null) {
                if (cVarA.a == null) {
                    cVarA.a = new ArrayList();
                }
                for (int i = 0; i < parcelableArray.length; i++) {
                    Parcelable parcelable = parcelableArray[i];
                    if (parcelable == null || !(parcelable instanceof b)) {
                        com.alibaba.a.b.d.i.a("DimensionSet", "parcelables[i]:", parcelableArray[i]);
                    } else {
                        cVarA.a.add((b) parcelable);
                    }
                }
            }
        } catch (Throwable th) {
            com.alibaba.a.b.d.i.a("DimensionSet", "[readFromParcel]", th);
        }
        return cVarA;
    }

    public boolean a(d dVar) {
        List<b> list = this.a;
        if (list == null) {
            return true;
        }
        if (dVar != null) {
            Iterator<b> it = list.iterator();
            while (it.hasNext()) {
                if (!dVar.a(it.next().a())) {
                }
            }
            return true;
        }
        return false;
    }

    public void b(d dVar) {
        List<b> list = this.a;
        if (list == null || dVar == null) {
            return;
        }
        for (b bVar : list) {
            if (bVar.b() != null && dVar.b(bVar.a()) == null) {
                dVar.a(bVar.a(), bVar.b());
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        b[] bVarArr;
        List<b> list = this.a;
        if (list != null) {
            try {
                Object[] array = list.toArray();
                if (array != null) {
                    bVarArr = new b[array.length];
                    for (int i2 = 0; i2 < array.length; i2++) {
                        bVarArr[i2] = (b) array[i2];
                    }
                } else {
                    bVarArr = null;
                }
                parcel.writeParcelableArray(bVarArr, i);
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
