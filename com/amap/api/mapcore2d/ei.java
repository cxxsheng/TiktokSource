package com.amap.api.mapcore2d;

import android.content.Context;
import dalvik.system.DexFile;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public abstract class ei extends ClassLoader {
    public final Context a;
    public final Map<String, Class<?>> b;
    public DexFile c;
    public volatile boolean d;
    public da e;
    public String f;
    public volatile boolean g;
    public volatile boolean h;

    public boolean a() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    public void b() {
        try {
            synchronized (this.b) {
                this.b.clear();
            }
            if (this.c != null) {
                if (this.h) {
                    synchronized (this.c) {
                        this.c.wait();
                    }
                }
                this.g = true;
                this.c.close();
            }
        } catch (Throwable th) {
            eh.a(th, "BaseLoader", "releaseDexFile()");
        }
    }

    public ei(Context context, da daVar, boolean z) {
        super(context.getClassLoader());
        this.b = new HashMap();
        this.c = null;
        this.d = true;
        this.g = false;
        this.h = false;
        this.a = context;
        this.e = daVar;
    }
}
