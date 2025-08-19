package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes41.dex */
public class ct {

    public static class a {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;
        public String l;

        /* renamed from: m, reason: collision with root package name */
        public String f5188m;
        public String n;
        public String o;
        public String p;
        public String q;
        public String r;
        public String s;

        /* renamed from: t, reason: collision with root package name */
        public String f5189t;
        public String u;
        public String v;
        public String w;
        public String x;
        public String y;

        public a() {
        }
    }

    public static String a() {
        String strRelease = null;
        try {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String str = ProfileManager.VERSION;
            if (!cq.a()) {
                str = "0";
            }
            int length = strValueOf.length();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strValueOf.substring(0, length - 2));
            sb.append(str);
            sb.append(strValueOf.substring(length - 1));
            strRelease = StringBuilderCache.release(sb);
            return strRelease;
        } catch (Throwable th) {
            dl.a(th, "CI", "TS");
            return strRelease;
        }
    }

    public static String b(Context context) {
        try {
            return a(context, b(context, false));
        } catch (Throwable th) {
            dl.a(th, "CI", "gCX");
            return null;
        }
    }

    public static String a(Context context) {
        try {
            a aVar = new a();
            aVar.d = cq.c(context);
            aVar.i = cq.d(context);
            return a(context, aVar);
        } catch (Throwable th) {
            dl.a(th, "CI", "IX");
            return null;
        }
    }

    public static byte[] a(Context context, byte[] bArr) {
        return cv.a(bArr);
    }

    public static String a(Context context, a aVar) {
        return cv.b(b(context, aVar));
    }

    public static byte[] a(Context context, boolean z) {
        try {
            return b(context, b(context, z));
        } catch (Throwable th) {
            dl.a(th, "CI", "gz");
            return null;
        }
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream, String str) throws IOException {
        byte length;
        if (!TextUtils.isEmpty(str)) {
            if (str.getBytes().length > 255) {
                length = -1;
            } else {
                length = (byte) str.getBytes().length;
            }
            db.a(byteArrayOutputStream, length, db.a(str));
            return;
        }
        db.a(byteArrayOutputStream, (byte) 0, new byte[0]);
    }

    public static byte[] b(Context context, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        PublicKey publicKeyD = db.d();
        if (bArr.length > 117) {
            byte[] bArr2 = new byte[117];
            System.arraycopy(bArr, 0, bArr2, 0, 117);
            byte[] bArrA = cv.a(bArr2, publicKeyD);
            byte[] bArr3 = new byte[(bArr.length + 128) - 117];
            System.arraycopy(bArrA, 0, bArr3, 0, 128);
            System.arraycopy(bArr, 117, bArr3, 128, bArr.length - 117);
            return bArr3;
        }
        return cv.a(bArr, publicKeyD);
    }

    public static byte[] b(Context context, a aVar) {
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                a(byteArrayOutputStream, aVar.a);
                a(byteArrayOutputStream, aVar.b);
                a(byteArrayOutputStream, aVar.c);
                a(byteArrayOutputStream, aVar.d);
                a(byteArrayOutputStream, aVar.e);
                a(byteArrayOutputStream, aVar.f);
                a(byteArrayOutputStream, aVar.g);
                a(byteArrayOutputStream, aVar.h);
                a(byteArrayOutputStream, aVar.i);
                a(byteArrayOutputStream, aVar.j);
                a(byteArrayOutputStream, aVar.k);
                a(byteArrayOutputStream, aVar.l);
                a(byteArrayOutputStream, aVar.f5188m);
                a(byteArrayOutputStream, aVar.n);
                a(byteArrayOutputStream, aVar.o);
                a(byteArrayOutputStream, aVar.p);
                a(byteArrayOutputStream, aVar.q);
                a(byteArrayOutputStream, aVar.r);
                a(byteArrayOutputStream, aVar.s);
                a(byteArrayOutputStream, aVar.f5189t);
                a(byteArrayOutputStream, aVar.u);
                a(byteArrayOutputStream, aVar.v);
                a(byteArrayOutputStream, aVar.w);
                a(byteArrayOutputStream, aVar.x);
                a(byteArrayOutputStream, aVar.y);
                byte[] bArrA = a(context, byteArrayOutputStream);
                try {
                    byteArrayOutputStream.close();
                    return bArrA;
                } catch (Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return bArrA;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    dl.a(th, "CI", "gzx");
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                            return null;
                        } catch (Throwable th3) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                            return null;
                        }
                    }
                    return null;
                } catch (Throwable th4) {
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                            throw th4;
                        } catch (Throwable th5) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
                            throw th4;
                        }
                    }
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            th = th6;
            byteArrayOutputStream = null;
        }
    }

    public static a b(Context context, boolean z) {
        a aVar = new a();
        aVar.a = cu.v(context);
        aVar.b = cu.m(context);
        String strH = cu.h(context);
        if (strH == null) {
            strH = "";
        }
        aVar.c = strH;
        aVar.d = cq.c(context);
        aVar.e = Build.MODEL;
        aVar.f = Build.MANUFACTURER;
        aVar.g = Build.DEVICE;
        aVar.h = cq.b(context);
        aVar.i = cq.d(context);
        aVar.j = String.valueOf(Build.VERSION.SDK_INT);
        aVar.k = cu.x(context);
        aVar.l = cu.u(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cu.r(context));
        sb.append("");
        aVar.f5188m = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(cu.q(context));
        sb2.append("");
        aVar.n = StringBuilderCache.release(sb2);
        aVar.o = cu.z(context);
        aVar.p = cu.p(context);
        if (z) {
            aVar.q = "";
            aVar.r = "";
        } else {
            aVar.q = cu.l(context);
            aVar.r = cu.k(context);
        }
        if (z) {
            aVar.s = "";
            aVar.f5189t = "";
        } else {
            String[] strArrN = cu.n(context);
            aVar.s = strArrN[0];
            aVar.f5189t = strArrN[1];
        }
        aVar.w = cu.a();
        String strB = cu.b(context);
        if (!TextUtils.isEmpty(strB)) {
            aVar.x = strB;
        } else {
            aVar.x = "";
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("aid=");
        sb3.append(cu.j(context));
        sb3.append("|serial=");
        sb3.append(cu.i(context));
        sb3.append("|storage=");
        sb3.append(cu.c());
        sb3.append("|ram=");
        sb3.append(cu.y(context));
        sb3.append("|arch=");
        sb3.append(cu.d());
        aVar.y = StringBuilderCache.release(sb3);
        String strA = cu.a(context);
        if (!TextUtils.isEmpty(strA)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(aVar.y);
            sb4.append("|adiuExtras=");
            sb4.append(strA);
            aVar.y = StringBuilderCache.release(sb4);
        }
        String strA2 = cu.a(context, Constants.ACCEPT_TIME_SEPARATOR_SP, true);
        if (!TextUtils.isEmpty(strA2)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(aVar.y);
            sb5.append("|multiImeis=");
            sb5.append(strA2);
            aVar.y = StringBuilderCache.release(sb5);
        }
        String strW = cu.w(context);
        if (!TextUtils.isEmpty(strW)) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(aVar.y);
            sb6.append("|meid=");
            sb6.append(strW);
            aVar.y = StringBuilderCache.release(sb6);
        }
        return aVar;
    }

    public static byte[] a(Context context, ByteArrayOutputStream byteArrayOutputStream) {
        return b(context, db.b(byteArrayOutputStream.toByteArray()));
    }

    public static String a(Context context, String str, String str2) {
        try {
            String strE = cq.e(context);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strE);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str.substring(0, str.length() - 3));
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str2);
            return cx.b(StringBuilderCache.release(sb));
        } catch (Throwable th) {
            dl.a(th, "CI", "Sco");
            return null;
        }
    }
}
