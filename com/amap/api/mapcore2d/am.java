package com.amap.api.mapcore2d;

/* loaded from: classes41.dex */
public class am extends bn<bs> {
    public synchronized void a(bs bsVar) {
        remove(bsVar);
    }

    public synchronized boolean b(bs bsVar) {
        if (contains(bsVar)) {
            return false;
        }
        a((am) bsVar);
        return true;
    }
}
