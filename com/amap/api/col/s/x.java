package com.amap.api.col.s;

import android.content.Context;

/* loaded from: classes41.dex */
public abstract class x<T, V> extends b<T, V> {
    public static boolean c(String str) {
        if (str != null && !str.equals("") && !str.equals("[]")) {
            return false;
        }
        return true;
    }

    public x(Context context, T t2) {
        super(context, t2);
    }
}
