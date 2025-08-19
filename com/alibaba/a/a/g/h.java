package com.alibaba.a.a.g;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public class h implements Parcelable, com.alibaba.a.a.c.b {
    public static final Parcelable.Creator<h> CREATOR = new Parcelable.Creator<h>() { // from class: com.alibaba.a.a.g.h.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public h createFromParcel(Parcel parcel) {
            return h.a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public h[] newArray(int i) {
            return new h[i];
        }
    };
    public Map<String, g> a = new LinkedHashMap();

    public static h a() {
        return (h) com.alibaba.a.a.c.a.a().a(h.class, new Object[0]);
    }

    public static h a(Parcel parcel) {
        try {
            h hVarA = a();
            try {
                hVarA.a = parcel.readHashMap(d.class.getClassLoader());
                return hVarA;
            } catch (Throwable unused) {
                return hVarA;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public g a(String str) {
        return this.a.get(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h a(String str, double d) {
        this.a.put(str, com.alibaba.a.a.c.a.a().a(g.class, Double.valueOf(d)));
        return this;
    }

    public void a(h hVar) {
        for (String str : this.a.keySet()) {
            this.a.get(str).a(hVar.a(str));
        }
    }

    public void a(String str, g gVar) {
        this.a.put(str, gVar);
    }

    @Override // com.alibaba.a.a.c.b
    public void a(Object... objArr) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
    }

    public Map<String, g> b() {
        return this.a;
    }

    public boolean b(String str) {
        return this.a.containsKey(str);
    }

    @Override // com.alibaba.a.a.c.b
    public void d() {
        Iterator<g> it = this.a.values().iterator();
        while (it.hasNext()) {
            com.alibaba.a.a.c.a.a().a((com.alibaba.a.a.c.a) it.next());
        }
        this.a.clear();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.a);
    }
}
