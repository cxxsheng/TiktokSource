package com.amap.api.services.weather;

import com.amap.api.col.s.i;

/* loaded from: classes41.dex */
public class WeatherSearchQuery implements Cloneable {
    public String a;
    public int b;

    public String getCity() {
        return this.a;
    }

    public int getType() {
        return this.b;
    }

    public WeatherSearchQuery() {
        this.b = 1;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public WeatherSearchQuery m212clone() throws CloneNotSupportedException {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            i.a(e, "WeatherSearchQuery", "clone");
        }
        return new WeatherSearchQuery(this.a, this.b);
    }

    public WeatherSearchQuery(String str, int i) {
        this.a = str;
        this.b = i;
    }
}
