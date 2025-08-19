package com.amap.api.col.s;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;

/* loaded from: classes41.dex */
public final class bq {
    public volatile b a = new b(0);
    public co b = new co("HttpsDecisionUtil");

    public static class a {
        public static bq a = new bq();
    }

    public static boolean c() {
        return false;
    }

    public static bq a() {
        return a.a;
    }

    public static class b {
        public boolean a;
        public int b;
        public final boolean c;
        public boolean d;

        public b() {
            this.a = true;
            this.c = true;
        }

        public final boolean a() {
            boolean z;
            boolean z2;
            int i;
            if (!this.d) {
                if (Build.VERSION.SDK_INT >= 28) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a && (i = this.b) > 0 && i < 28) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z || !z2) {
                    return false;
                }
            }
            return true;
        }

        public /* synthetic */ b(byte b) {
            this();
        }

        public final void a(boolean z) {
            this.a = z;
        }

        public final void b(boolean z) {
            this.d = z;
        }

        public final void a(Context context) {
            if (context != null && this.b <= 0) {
                this.b = context.getApplicationContext().getApplicationInfo().targetSdkVersion;
            }
        }
    }

    public final boolean b() {
        if (this.a == null) {
            this.a = new b((byte) 0);
        }
        return this.a.a();
    }

    public static void b(Context context) {
        b(context, true);
    }

    public final void a(Context context) {
        if (this.a == null) {
            this.a = new b((byte) 0);
        }
        this.a.a(co.a(context, "open_common", "a3", true));
        this.a.a(context);
        bx.a(context).a();
    }

    public final boolean b(boolean z) {
        if (c()) {
            return false;
        }
        if (!z && !b()) {
            return false;
        }
        return true;
    }

    public final void a(boolean z) {
        if (this.a == null) {
            this.a = new b((byte) 0);
        }
        this.a.b(z);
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

    public static void b(Context context, boolean z) {
        SharedPreferences.Editor editorA = co.a(context, "open_common");
        co.a(editorA, "a3", z);
        co.a(editorA);
    }

    public final void a(Context context, boolean z) {
        if (this.a == null) {
            this.a = new b((byte) 0);
        }
        b(context, z);
        this.a.a(z);
    }
}
