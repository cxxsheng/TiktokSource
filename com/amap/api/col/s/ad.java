package com.amap.api.col.s;

/* loaded from: classes41.dex */
public final class ad {
    public static volatile boolean a;

    public static synchronized void a() {
        if (!a) {
            ae.a().a("regeo", new ag("/geocode/regeo"));
            ae.a().a("placeAround", new ag("/place/around"));
            ae.a().a("placeText", new af("/place/text"));
            ae.a().a("geo", new af("/geocode/geo"));
            a = true;
        }
    }
}
