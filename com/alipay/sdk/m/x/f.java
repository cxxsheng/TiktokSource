package com.alipay.sdk.m.x;

import java.util.Iterator;
import java.util.Stack;
import org.json.JSONException;

/* loaded from: classes21.dex */
public class f {
    public Stack<e> a = new Stack<>();

    public boolean b() {
        return this.a.isEmpty();
    }

    public e c() {
        return this.a.pop();
    }

    public void a() throws JSONException {
        if (b()) {
            return;
        }
        Iterator<e> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.a.clear();
    }

    public void a(e eVar) {
        this.a.push(eVar);
    }
}
