package com.alibaba.a.a.d;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class a<T extends JSONObject> {
    public int a;

    public a(int i) {
        this.a = i;
    }

    public void a(T t2) {
        try {
            Integer numValueOf = Integer.valueOf(JSONObjectProtectorUtils.getInt(t2, "sampling"));
            if (numValueOf != null) {
                this.a = numValueOf.intValue();
            }
        } catch (Exception unused) {
        }
    }

    public boolean a(int i) {
        return i < this.a;
    }
}
