package com.amap.api.col.s;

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
public final class bn {
    public static String a() {
        String strRelease = null;
        try {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String str = ProfileManager.VERSION;
            if (!bk.a()) {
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
            ci.a(th, "CI", "TS");
            return strRelease;
        }
    }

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
        public String f5146m;
        public String n;
        public String o;
        public String p;
        public String q;
        public String r;
        public String s;

        /* renamed from: t, reason: collision with root package name */
        public String f5147t;
        public String u;
        public String v;
        public String w;
        public String x;
        public String y;
        public String z;

        public a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    public static String a(Context context) {
        return b(context);
    }

    public static byte[] a(byte[] bArr) {
        return bp.a(bArr);
    }

    public static String a(a aVar) {
        return bp.b(b(aVar));
    }

    public static String b(Context context) {
        try {
            return a(b(context, false));
        } catch (Throwable th) {
            ci.a(th, "CI", "gCXi");
            return null;
        }
    }

    public static byte[] b(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        PublicKey publicKeyD = bw.d();
        if (bArr.length > 117) {
            byte[] bArr2 = new byte[117];
            System.arraycopy(bArr, 0, bArr2, 0, 117);
            byte[] bArrA = bp.a(bArr2, publicKeyD);
            byte[] bArr3 = new byte[(bArr.length + 128) - 117];
            System.arraycopy(bArrA, 0, bArr3, 0, 128);
            System.arraycopy(bArr, 117, bArr3, 128, bArr.length - 117);
            return bArr3;
        }
        return bp.a(bArr, publicKeyD);
    }

    public static byte[] b(a aVar) {
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Throwable th) {
            th = th;
            byteArrayOutputStream = null;
        }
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
            a(byteArrayOutputStream, aVar.f5146m);
            a(byteArrayOutputStream, aVar.n);
            a(byteArrayOutputStream, aVar.o);
            a(byteArrayOutputStream, aVar.p);
            a(byteArrayOutputStream, aVar.q);
            a(byteArrayOutputStream, aVar.r);
            a(byteArrayOutputStream, aVar.s);
            a(byteArrayOutputStream, aVar.f5147t);
            a(byteArrayOutputStream, aVar.u);
            a(byteArrayOutputStream, aVar.v);
            a(byteArrayOutputStream, aVar.w);
            a(byteArrayOutputStream, aVar.x);
            a(byteArrayOutputStream, aVar.y);
            a(byteArrayOutputStream, aVar.z);
            byte[] bArrB = b(bw.b(byteArrayOutputStream.toByteArray()));
            try {
                byteArrayOutputStream.close();
                return bArrB;
            } catch (Throwable th2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                return bArrB;
            }
        } catch (Throwable th3) {
            th = th3;
            try {
                ci.a(th, "CI", "gzx");
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                        return null;
                    } catch (Throwable th4) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                        return null;
                    }
                }
                return null;
            } catch (Throwable th5) {
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                        throw th5;
                    } catch (Throwable th6) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th6);
                        throw th5;
                    }
                }
                throw th5;
            }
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
            bw.a(byteArrayOutputStream, length, bw.a(str));
            return;
        }
        bw.a(byteArrayOutputStream, (byte) 0, new byte[0]);
    }

    public static byte[] a(Context context, boolean z) {
        try {
            return b(b(context, z));
        } catch (Throwable th) {
            ci.a(th, "CI", "gz");
            return null;
        }
    }

    public static a b(Context context, boolean z) {
        a aVar = new a((byte) 0);
        aVar.a = bo.r(context);
        aVar.b = bo.k(context);
        String strH = bo.h(context);
        if (strH == null) {
            strH = "";
        }
        aVar.c = strH;
        aVar.d = bk.c(context);
        aVar.e = Build.MODEL;
        aVar.f = Build.MANUFACTURER;
        aVar.g = Build.DEVICE;
        aVar.h = bk.b(context);
        aVar.i = bk.d(context);
        aVar.j = String.valueOf(Build.VERSION.SDK_INT);
        aVar.k = bo.t(context);
        aVar.l = bo.o(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(bo.n(context));
        aVar.f5146m = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(bo.m(context));
        aVar.n = StringBuilderCache.release(sb2);
        aVar.o = bo.v(context);
        aVar.p = bo.l(context);
        aVar.q = "";
        aVar.r = "";
        String[] strArrD = bo.d();
        aVar.s = strArrD[0];
        aVar.f5147t = strArrD[1];
        aVar.w = bo.a();
        String strA = bo.a(context);
        if (!TextUtils.isEmpty(strA)) {
            aVar.x = strA;
        } else {
            aVar.x = "";
        }
        aVar.y = "aid=" + bo.j(context);
        if ((z && cf.d) || cf.e) {
            String strG = bo.g(context);
            if (!TextUtils.isEmpty(strG)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(aVar.y);
                sb3.append("|oaid=");
                sb3.append(strG);
                aVar.y = StringBuilderCache.release(sb3);
            }
        }
        String strA2 = bo.a(context, Constants.ACCEPT_TIME_SEPARATOR_SP);
        if (!TextUtils.isEmpty(strA2)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(aVar.y);
            sb4.append("|multiImeis=");
            sb4.append(strA2);
            aVar.y = StringBuilderCache.release(sb4);
        }
        String strS = bo.s(context);
        if (!TextUtils.isEmpty(strS)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(aVar.y);
            sb5.append("|meid=");
            sb5.append(strS);
            aVar.y = StringBuilderCache.release(sb5);
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(aVar.y);
        sb6.append("|serial=");
        sb6.append(bo.i(context));
        aVar.y = StringBuilderCache.release(sb6);
        String strB = bo.b();
        if (!TextUtils.isEmpty(strB)) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(aVar.y);
            sb7.append("|adiuExtras=");
            sb7.append(strB);
            aVar.y = StringBuilderCache.release(sb7);
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(aVar.y);
        sb8.append("|storage=");
        sb8.append(bo.e());
        sb8.append("|ram=");
        sb8.append(bo.u(context));
        sb8.append("|arch=");
        sb8.append(bo.f());
        aVar.y = StringBuilderCache.release(sb8);
        String strB2 = ch.a().b();
        if (!TextUtils.isEmpty(strB2)) {
            aVar.z = strB2;
            return aVar;
        }
        aVar.z = "";
        return aVar;
    }

    public static String a(Context context, String str, String str2) {
        try {
            String strE = bk.e(context);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strE);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str.substring(0, str.length() - 3));
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str2);
            return bs.a(StringBuilderCache.release(sb));
        } catch (Throwable th) {
            ci.a(th, "CI", "Sco");
            return null;
        }
    }
}
