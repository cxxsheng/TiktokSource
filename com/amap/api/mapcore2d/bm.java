package com.amap.api.mapcore2d;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes19.dex */
public class bm {
    public static bm a = new bm();
    public ArrayList<a> b = new ArrayList<>();

    public interface a {
        void u();
    }

    public static bm a() {
        return a;
    }

    public synchronized void b() {
        Iterator<a> it = this.b.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next != null) {
                next.u();
            }
        }
    }

    public synchronized void a(a aVar) {
        if (aVar != null) {
            this.b.remove(aVar);
        }
    }
}
