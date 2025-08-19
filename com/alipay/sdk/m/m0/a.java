package com.alipay.sdk.m.m0;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.sdk.m.l0.f;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes41.dex */
public class a {
    public String a;
    public SharedPreferences b;
    public SharedPreferences.Editor c = null;
    public Context d;
    public boolean e;

    private void b() {
        SharedPreferences sharedPreferences;
        if (this.c == null && (sharedPreferences = this.b) != null) {
            this.c = sharedPreferences.edit();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a() {
        /*
            r5 = this;
            long r1 = java.lang.System.currentTimeMillis()
            android.content.SharedPreferences$Editor r4 = r5.c
            r3 = 0
            if (r4 == 0) goto L30
            boolean r0 = r5.e
            if (r0 != 0) goto L16
            android.content.SharedPreferences r0 = r5.b
            if (r0 == 0) goto L16
            java.lang.String r0 = "t"
            r4.putLong(r0, r1)
        L16:
            android.content.SharedPreferences$Editor r0 = r5.c
            boolean r0 = r0.commit()
            if (r0 != 0) goto L30
            r2 = 0
        L1f:
            android.content.SharedPreferences r0 = r5.b
            if (r0 == 0) goto L2f
            android.content.Context r1 = r5.d
            if (r1 == 0) goto L2f
            java.lang.String r0 = r5.a
            android.content.SharedPreferences r0 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r1, r0, r3)
            r5.b = r0
        L2f:
            return r2
        L30:
            r2 = 1
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.m.m0.a.a():boolean");
    }

    public void b(String str) {
        if (!f.m176a(str) && !str.equals("t")) {
            b();
            SharedPreferences.Editor editor = this.c;
            if (editor != null) {
                editor.remove(str);
            }
        }
    }

    public String a(String str) {
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!f.m176a(string)) {
                return string;
            }
        }
        return "";
    }

    public void a(String str, String str2) {
        if (!f.m176a(str) && !str.equals("t")) {
            b();
            SharedPreferences.Editor editor = this.c;
            if (editor != null) {
                editor.putString(str, str2);
            }
        }
    }

    public a(Context context, String str, String str2, boolean z, boolean z2) {
        this.b = null;
        this.e = z2;
        this.a = str2;
        this.d = context;
        if (context != null) {
            this.b = KevaSpAopHook.getSharedPreferences(context, str2, 0);
        }
    }
}
