package com.amap.api.col.s;

import com.amap.api.col.s.ae;
import com.amap.api.services.core.LatLonPoint;
import java.util.LinkedHashMap;

/* loaded from: classes41.dex */
public final class ag extends af {
    public double a;

    public final double a() {
        return this.a;
    }

    public ag(String... strArr) {
        super(strArr);
    }

    @Override // com.amap.api.col.s.af
    public final void a(ae.a aVar) {
        super.a(aVar);
        if (aVar != null) {
            this.a = aVar.d();
        }
    }

    public static class a {
        public LatLonPoint a;
        public double b;

        public final boolean a(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                LatLonPoint latLonPoint = this.a;
                a aVar = (a) obj;
                if (latLonPoint == aVar.a) {
                    return true;
                }
                if (latLonPoint != null && i.a(latLonPoint, r0) <= aVar.b) {
                    return true;
                }
            }
            return false;
        }

        public a(double d, double d2, double d3) {
            this.a = new LatLonPoint(d, d2);
            this.b = d3;
        }
    }

    @Override // com.amap.api.col.s.af
    public final boolean a(LinkedHashMap<ae.b, Object> linkedHashMap, ae.b bVar) {
        String str;
        if (linkedHashMap != null && bVar != null) {
            if (bVar.b == null) {
                return super.a(linkedHashMap, bVar);
            }
            for (ae.b bVar2 : linkedHashMap.keySet()) {
                if (bVar2 != null && (str = bVar2.a) != null && str.equals(bVar.a)) {
                    Object obj = bVar2.b;
                    if ((obj instanceof a) && ((a) obj).a(bVar.b)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.amap.api.col.s.af
    public final Object b(LinkedHashMap<ae.b, Object> linkedHashMap, ae.b bVar) {
        String str;
        if (linkedHashMap != null && bVar != null) {
            if (bVar.b == null) {
                return super.b(linkedHashMap, bVar);
            }
            for (ae.b bVar2 : linkedHashMap.keySet()) {
                if (bVar2 != null && (str = bVar2.a) != null && str.equals(bVar.a)) {
                    Object obj = bVar2.b;
                    if ((obj instanceof a) && ((a) obj).a(bVar.b)) {
                        return linkedHashMap.get(bVar2);
                    }
                }
            }
        }
        return null;
    }

    @Override // com.amap.api.col.s.af
    public final Object c(LinkedHashMap<ae.b, Object> linkedHashMap, ae.b bVar) {
        String str;
        if (linkedHashMap != null && bVar != null) {
            if (bVar.b == null) {
                return super.c(linkedHashMap, bVar);
            }
            for (ae.b bVar2 : linkedHashMap.keySet()) {
                if (bVar2 != null && (str = bVar2.a) != null && str.equals(bVar.a)) {
                    Object obj = bVar2.b;
                    if ((obj instanceof a) && ((a) obj).a(bVar.b)) {
                        return linkedHashMap.remove(bVar2);
                    }
                }
            }
        }
        return null;
    }
}
