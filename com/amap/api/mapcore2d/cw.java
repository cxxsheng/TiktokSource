package com.amap.api.mapcore2d;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;

/* loaded from: classes41.dex */
public class cw {
    public volatile b a = new b();
    public el b = new el("HttpsDecisionUtil");

    public static class a {
        public static cw a = new cw();
    }

    public static boolean c() {
        return false;
    }

    public static cw a() {
        return a.a;
    }

    public static class b {
        public boolean a;
        public int b;
        public final boolean c;
        public boolean d;

        private int b() {
            int i = this.b;
            if (i <= 0) {
                return 28;
            }
            return i;
        }

        public b() {
            this.a = true;
            this.c = true;
        }

        private boolean c() {
            if (b() >= 28) {
                return true;
            }
            return false;
        }

        private boolean d() {
            if (Build.VERSION.SDK_INT >= 28) {
                return true;
            }
            return false;
        }

        public boolean a() {
            if (!this.d && !e()) {
                return false;
            }
            return true;
        }

        private boolean e() {
            boolean z;
            boolean zD = d();
            if (this.a && !c()) {
                z = false;
            } else {
                z = true;
            }
            if (!zD || !z) {
                return false;
            }
            return true;
        }

        public void a(boolean z) {
            this.a = z;
        }

        public void b(boolean z) {
            this.d = z;
        }

        public void a(Context context) {
            if (context != null && this.b <= 0) {
                this.b = context.getApplicationContext().getApplicationInfo().targetSdkVersion;
            }
        }
    }

    public boolean b() {
        if (this.a == null) {
            this.a = new b();
        }
        return this.a.a();
    }

    public void b(Context context) {
        d(context);
    }

    private boolean c(Context context) {
        return this.b.b(context, "isTargetRequired", true);
    }

    private void d(Context context) {
        this.b.a(context, "isTargetRequired", true);
    }

    public void a(boolean z) {
        if (this.a == null) {
            this.a = new b();
        }
        this.a.b(z);
    }

    public boolean b(boolean z) {
        if (c()) {
            return false;
        }
        if (!z && !b()) {
            return false;
        }
        return true;
    }

    public static String a(String str) {
        if (!TextUtils.isEmpty(str) && !str.startsWith("https")) {
            try {
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                builderBuildUpon.scheme("https");
                return builderBuildUpon.build().toString();
            } catch (Throwable unused) {
                return str;
            }
        }
        return str;
    }

    public void a(Context context) {
        if (this.a == null) {
            this.a = new b();
        }
        this.a.a(c(context));
        this.a.a(context);
    }

    private void b(Context context, boolean z) {
        this.b.a(context, "isTargetRequired", z);
    }

    public void a(Context context, boolean z) {
        if (this.a == null) {
            this.a = new b();
        }
        b(context, z);
        this.a.a(z);
    }
}
