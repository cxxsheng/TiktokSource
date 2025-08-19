package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0IAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466440IAt implements Cloneable {
    public final String a;
    public final String b;
    public final String c;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{r='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", a='");
        sb.append(this.b);
        sb.append('\'');
        sb.append(", v='");
        sb.append(this.c);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static void LIZIZ(String str) {
        if (!TextUtils.isEmpty(str) && !str.startsWith("https")) {
            throw new IllegalArgumentException("url protocol should be https");
        }
    }

    public static C466440IAt LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/service/2/device_register/");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("/service/2/app_alert_check/");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("/service/1/client_context/");
        return new C466440IAt(strRelease, strRelease2, StringBuilderCache.release(sb3));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C466440IAt)) {
            return false;
        }
        C466440IAt c466440IAt = (C466440IAt) obj;
        if (TextUtils.equals(this.b, c466440IAt.b) && TextUtils.equals(this.a, c466440IAt.a) && TextUtils.equals(this.c, c466440IAt.c)) {
            return true;
        }
        return false;
    }

    public C466440IAt(String str, String str2) {
        this.c = "";
        LIZIZ(str);
        this.a = str;
        LIZIZ(str2);
        this.b = str2;
    }

    public C466440IAt(String str, String str2, String str3) {
        this.c = "";
        LIZIZ(str);
        this.a = str;
        LIZIZ(str2);
        this.b = str2;
        LIZIZ(str3);
        this.c = str3;
    }
}
