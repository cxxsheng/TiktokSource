package com.amap.api.col.s;

import java.util.HashMap;

/* loaded from: classes41.dex */
public class ae {
    public static volatile ae a;
    public HashMap<String, af> b = new HashMap<>();

    public static class a {
        public boolean a = true;
        public long b = 86400;
        public int c = 10;
        public double d;

        public final long b() {
            return this.b;
        }

        public final int c() {
            return this.c;
        }

        public final double d() {
            return this.d;
        }

        public final boolean a() {
            return this.a;
        }

        public final void a(int i) {
            this.c = i;
        }

        public final void a(boolean z) {
            this.a = z;
        }

        public final void a(double d) {
            this.d = d;
        }

        public final void a(long j) {
            this.b = j;
        }
    }

    public static class b {
        public String a;
        public Object b;

        public final int hashCode() {
            int iHashCode;
            String str = this.a;
            int iHashCode2 = 0;
            if (str == null) {
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            int i = (iHashCode + 31) * 31;
            Object obj = this.b;
            if (obj != null) {
                iHashCode2 = obj.hashCode();
            }
            return i + iHashCode2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                String str = this.a;
                if (str == null) {
                    if (bVar.a == null && this.b == bVar.b) {
                        return true;
                    }
                    return false;
                }
                if (str.equals(bVar.a) && this.b == bVar.b) {
                    return true;
                }
            }
            return false;
        }
    }

    public static ae a() {
        if (a == null) {
            synchronized (ae.class) {
                if (a == null) {
                    a = new ae();
                }
            }
        }
        return a;
    }

    public final synchronized af a(String str) {
        return this.b.get(str);
    }

    public final boolean b(b bVar) {
        if (bVar == null) {
            return false;
        }
        for (af afVar : this.b.values()) {
            if (afVar != null && afVar.b(bVar)) {
                return true;
            }
        }
        return false;
    }

    public final c a(b bVar) {
        c cVarA;
        if (bVar == null) {
            return null;
        }
        for (af afVar : this.b.values()) {
            if (afVar != null && (cVarA = afVar.a(bVar)) != null) {
                return cVarA;
            }
        }
        return null;
    }

    public final void a(a aVar) {
        if (aVar == null) {
            return;
        }
        for (af afVar : this.b.values()) {
            if (afVar != null) {
                afVar.a(aVar);
            }
        }
    }

    public static class c {
        public Object a;
        public boolean b;

        public c(Object obj, boolean z) {
            this.a = obj;
            this.b = z;
        }
    }

    public final void a(String str, a aVar) {
        af afVar;
        if (str != null && aVar != null && (afVar = this.b.get(str)) != null) {
            afVar.a(aVar);
        }
    }

    public final synchronized void a(String str, af afVar) {
        this.b.put(str, afVar);
    }

    public final void a(b bVar, Object obj) {
        for (af afVar : this.b.values()) {
            if (afVar != null) {
                afVar.a(bVar, obj);
            }
        }
    }
}
