package com.alibaba.a.b.d;

import android.os.Process;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes41.dex */
public class i {
    public static String a = "UTAnalytics:";
    public static boolean b;
    public static boolean c;

    public static void a(String str, Object obj) {
        if (b() || a()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(a);
            StringBuilderCache.release(sb);
        }
    }

    public static void a(String str, Object obj, Throwable th) {
        if (b() || a()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(a);
            StringBuilderCache.release(sb);
        }
    }

    public static void a(String str, Object... objArr) {
        if (c) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(a);
            sb.append(str);
            StringBuilderCache.release(sb);
            Process.myPid();
            if (objArr != null) {
                for (Object obj : objArr) {
                    if (obj != null) {
                        String string = obj.toString();
                        if (!string.endsWith(Constants.COLON_SEPARATOR)) {
                            string.endsWith(": ");
                        }
                    }
                }
            }
        }
    }

    public static void a(String str, String... strArr) {
        if (c) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(a);
            sb.append(str);
            StringBuilderCache.release(sb);
            Process.myPid();
            if (strArr != null) {
                for (String str2 : strArr) {
                    if (str2 != null && !str2.endsWith(Constants.COLON_SEPARATOR)) {
                        str2.endsWith(": ");
                    }
                }
            }
        }
    }

    public static void a(boolean z) {
        c = z;
    }

    public static boolean a() {
        return b;
    }

    public static boolean b() {
        return c;
    }
}
