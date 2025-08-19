package com.alibaba.a.a.d;

import android.text.TextUtils;
import java.util.Set;

/* loaded from: classes13.dex */
public class b {
    public Set<String> a;
    public a b;

    public enum a {
        IN,
        NOT_IN
    }

    public boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean zContains = this.a.contains(str);
        return this.b == a.IN ? zContains : !zContains;
    }
}
