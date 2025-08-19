package com.alibaba.wireless.security.framework;

import android.content.pm.PackageInfo;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.io.File;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class a {
    public PackageInfo a;
    public JSONObject b;
    public String c;

    public a(String str) {
        this.c = str;
    }

    public String a(String str) {
        try {
            return JSONObjectProtectorUtils.getString(b(), str);
        } catch (Exception unused) {
            return "";
        }
    }

    public boolean a() {
        try {
            return new File(this.c).exists();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0094 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(android.content.pm.PackageInfo r12, java.lang.String r13) throws org.json.JSONException, java.io.IOException {
        /*
            r11 = this;
            java.lang.String r1 = "thirdpartyso"
            java.lang.String r2 = "reversedependencies"
            java.lang.String r5 = "weakdependencies"
            java.lang.String r6 = "dependencies"
            java.lang.String r7 = "pluginclass"
            java.lang.String r8 = "pluginname"
            java.lang.String r9 = "hasso"
            r3 = 0
            if (r12 == 0) goto L95
            if (r13 == 0) goto L95
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            java.lang.String r10 = "version"
            java.lang.String r0 = r12.versionName     // Catch: java.lang.Exception -> L94
            r4.put(r10, r0)     // Catch: java.lang.Exception -> L94
            android.content.pm.ApplicationInfo r0 = r12.applicationInfo     // Catch: java.lang.Exception -> L94
            android.os.Bundle r0 = r0.metaData     // Catch: java.lang.Exception -> L94
            boolean r0 = r0.getBoolean(r9, r3)     // Catch: java.lang.Exception -> L94
            r4.put(r9, r0)     // Catch: java.lang.Exception -> L94
            android.content.pm.ApplicationInfo r0 = r12.applicationInfo     // Catch: java.lang.Exception -> L94
            android.os.Bundle r0 = r0.metaData     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = r0.getString(r8)     // Catch: java.lang.Exception -> L94
            r4.put(r8, r0)     // Catch: java.lang.Exception -> L94
            android.content.pm.ApplicationInfo r0 = r12.applicationInfo     // Catch: java.lang.Exception -> L94
            android.os.Bundle r0 = r0.metaData     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = r0.getString(r7)     // Catch: java.lang.Exception -> L94
            r4.put(r7, r0)     // Catch: java.lang.Exception -> L94
            android.content.pm.ApplicationInfo r0 = r12.applicationInfo     // Catch: java.lang.Exception -> L94
            android.os.Bundle r0 = r0.metaData     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = r0.getString(r6)     // Catch: java.lang.Exception -> L94
            r4.put(r6, r0)     // Catch: java.lang.Exception -> L94
            android.content.pm.ApplicationInfo r0 = r12.applicationInfo     // Catch: java.lang.Exception -> L94
            android.os.Bundle r0 = r0.metaData     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = r0.getString(r5)     // Catch: java.lang.Exception -> L94
            r4.put(r5, r0)     // Catch: java.lang.Exception -> L94
            android.content.pm.ApplicationInfo r0 = r12.applicationInfo     // Catch: java.lang.Exception -> L94
            android.os.Bundle r0 = r0.metaData     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = r0.getString(r2)     // Catch: java.lang.Exception -> L94
            r4.put(r2, r0)     // Catch: java.lang.Exception -> L94
            android.content.pm.ApplicationInfo r0 = r12.applicationInfo     // Catch: java.lang.Exception -> L94
            android.os.Bundle r0 = r0.metaData     // Catch: java.lang.Exception -> L94
            boolean r0 = r0.getBoolean(r1)     // Catch: java.lang.Exception -> L94
            r4.put(r1, r0)     // Catch: java.lang.Exception -> L94
            r2 = 0
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> L7f
            java.lang.String r0 = r11.c     // Catch: java.lang.Exception -> L7f
            r1.<init>(r0)     // Catch: java.lang.Exception -> L7f
            boolean r0 = r1.exists()     // Catch: java.lang.Exception -> L7e
            if (r0 != 0) goto L89
            r1.createNewFile()     // Catch: java.lang.Exception -> L7e
            goto L89
        L7e:
            r2 = r1
        L7f:
            boolean r0 = r2.exists()
            if (r0 != 0) goto L88
            r2.createNewFile()     // Catch: java.lang.Exception -> L88
        L88:
            r1 = r2
        L89:
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r4)
            boolean r0 = com.alibaba.wireless.security.framework.utils.b.a(r1, r0)
            if (r0 != 0) goto L94
            return r3
        L94:
            r3 = 1
        L95:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.a.a(android.content.pm.PackageInfo, java.lang.String):boolean");
    }

    public JSONObject b() throws Throwable {
        JSONObject jSONObject = this.b;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = null;
        try {
            String strA = com.alibaba.wireless.security.framework.utils.b.a(new File(this.c));
            if (strA != null && strA.length() > 0) {
                jSONObject2 = new JSONObject(strA);
            }
        } catch (Exception unused) {
        }
        this.b = jSONObject2;
        return jSONObject2;
    }
}
