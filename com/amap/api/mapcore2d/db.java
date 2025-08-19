package com.amap.api.mapcore2d;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.da;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class db {
    public static String a;
    public static final String[] b = {"arm64-v8a", "x86_64"};
    public static final String[] c = {"arm", "x86"};

    public static void g(String str) {
    }

    public static String a(Context context) {
        String str;
        String[] strArr;
        if (Build.VERSION.SDK_INT < 28) {
            try {
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ApplicationInfo.class.getName()).getDeclaredField("primaryCpuAbi");
                declaredField.setAccessible(true);
                str = (String) declaredField.get(applicationInfo);
            } catch (Throwable th) {
                dl.a(th, "ut", "gct");
            }
        } else {
            str = "";
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                String[] strArr2 = (String[]) Build.class.getDeclaredField("SUPPORTED_ABIS").get(null);
                if (strArr2 != null && strArr2.length >= 1) {
                    str = strArr2[0];
                }
                if (!TextUtils.isEmpty(str) && Arrays.asList(b).contains(str)) {
                    String str2 = context.getApplicationInfo().nativeLibraryDir;
                    if (!TextUtils.isEmpty(str2)) {
                        if (Arrays.asList(c).contains(str2.substring(str2.lastIndexOf(File.separator) + 1)) && (strArr = (String[]) Build.class.getDeclaredField("SUPPORTED_32_BIT_ABIS").get(null)) != null && strArr.length >= 1) {
                            str = strArr[0];
                        }
                    }
                }
            } catch (Throwable th2) {
                dl.a(th2, "ut", "gct_p");
            }
        }
        return TextUtils.isEmpty(str) ? Build.CPU_ABI : str;
    }

    public static String a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr);
        }
    }

    public static byte[] a(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes();
        }
    }

    public static String a(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            boolean z = true;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (z) {
                    stringBuffer.append(entry.getKey());
                    stringBuffer.append("=");
                    stringBuffer.append(entry.getValue());
                    z = false;
                } else {
                    stringBuffer.append("&");
                    stringBuffer.append(entry.getKey());
                    stringBuffer.append("=");
                    stringBuffer.append(entry.getValue());
                }
            }
        } catch (Throwable th) {
            dl.a(th, "ut", "abP");
        }
        return stringBuffer.toString();
    }

    public static String a(long j) {
        try {
            return new SimpleDateFormat("yyyyMMdd HH:mm:ss:SSS", Locale.CHINA).format(new Date(j));
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static String a(long j, String str) {
        try {
            return new SimpleDateFormat(str, Locale.CHINA).format(new Date(j));
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static da b() {
        da.a aVar = new da.a("co", "1.0.0", "AMap_co_1.0.0");
        aVar.a(new String[]{"com.amap.co", "com.amap.opensdk.co", "com.amap.location"});
        return aVar.a();
    }

    static {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        do {
            sb.append("=");
            i++;
        } while (i < 80);
        a = sb.toString();
    }

    public static PublicKey d() {
        ByteArrayInputStream byteArrayInputStream;
        try {
            byteArrayInputStream = new ByteArrayInputStream(cv.b("MIICnjCCAgegAwIBAgIJAJ0Pdzos7ZfYMA0GCSqGSIb3DQEBBQUAMGgxCzAJBgNVBAYTAkNOMRMwEQYDVQQIDApTb21lLVN0YXRlMRAwDgYDVQQHDAdCZWlqaW5nMREwDwYDVQQKDAhBdXRvbmF2aTEfMB0GA1UEAwwWY29tLmF1dG9uYXZpLmFwaXNlcnZlcjAeFw0xMzA4MTUwNzU2NTVaFw0yMzA4MTMwNzU2NTVaMGgxCzAJBgNVBAYTAkNOMRMwEQYDVQQIDApTb21lLVN0YXRlMRAwDgYDVQQHDAdCZWlqaW5nMREwDwYDVQQKDAhBdXRvbmF2aTEfMB0GA1UEAwwWY29tLmF1dG9uYXZpLmFwaXNlcnZlcjCBnzANBgkqhkiG9w0BAQEFAAOBjQAwgYkCgYEA8eWAyHbFPoFPfdx5AD+D4nYFq4dbJ1p7SIKt19Oz1oivF/6H43v5Fo7s50pD1UF8+Qu4JoUQxlAgOt8OCyQ8DYdkaeB74XKb1wxkIYg/foUwN1CMHPZ9O9ehgna6K4EJXZxR7Y7XVZnbjHZIVn3VpPU/Rdr2v37LjTw+qrABJxMCAwEAAaNQME4wHQYDVR0OBBYEFOM/MLGP8xpVFuVd+3qZkw7uBvOTMB8GA1UdIwQYMBaAFOM/MLGP8xpVFuVd+3qZkw7uBvOTMAwGA1UdEwQFMAMBAf8wDQYJKoZIhvcNAQEFBQADgYEA4LY3g8aAD8JkxAOqUXDDyLuCCGOc2pTIhn0TwMNaVdH4hZlpTeC/wuRD5LJ0z3j+IQ0vLvuQA5uDjVyEOlBrvVIGwSem/1XGUo13DfzgAJ5k1161S5l+sFUo5TxpHOXr8Z5nqJMjieXmhnE/I99GFyHpQmw4cC6rhYUhdhtg+Zk="));
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                KeyFactory keyFactory = KeyFactory.getInstance("RSA");
                Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(byteArrayInputStream);
                if (certificateGenerateCertificate != null && keyFactory != null) {
                    PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(new X509EncodedKeySpec(certificateGenerateCertificate.getPublicKey().getEncoded()));
                    try {
                        byteArrayInputStream.close();
                        return publicKeyGeneratePublic;
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        return publicKeyGeneratePublic;
                    }
                }
                try {
                    byteArrayInputStream.close();
                    return null;
                } catch (Throwable th2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                            return null;
                        } catch (Throwable th4) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                            return null;
                        }
                    }
                    return null;
                } catch (Throwable th5) {
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                            throw th5;
                        } catch (Throwable th6) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th6);
                            throw th5;
                        }
                    }
                    throw th5;
                }
            }
        } catch (Throwable th7) {
            th = th7;
            byteArrayInputStream = null;
        }
    }

    public static da a() {
        da.a aVar = new da.a("collection", "1.0", "AMap_collection_1.0");
        aVar.a(new String[]{"com.amap.api.collection"});
        return aVar.a();
    }

    public static byte[] c() {
        try {
            StringBuffer stringBuffer = new StringBuffer("16,16,18,77,15,911,121,77,121,911,38,77,911,99,86,67,611,96,48,77,84,911,38,67,021,301,86,67,611,98,48,77,511,77,48,97,511,58,48,97,511,84,501,87,511,96,48,77,221,911,38,77,121,37,86,67,25,301,86,67,021,96,86,67,021,701,86,67,35,56,86,67,611,37,221,87");
            stringBuffer.reverse();
            String[] strArrSplit = stringBuffer.toString().split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            byte[] bArr = new byte[strArrSplit.length];
            for (int i = 0; i < strArrSplit.length; i++) {
                bArr[i] = Byte.parseByte(strArrSplit[i]);
            }
            StringBuffer stringBuffer2 = new StringBuffer(new String(cv.b(new String(bArr))));
            stringBuffer2.reverse();
            String[] strArrSplit2 = stringBuffer2.toString().split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            byte[] bArr2 = new byte[strArrSplit2.length];
            for (int i2 = 0; i2 < strArrSplit2.length; i2++) {
                bArr2[i2] = Byte.parseByte(strArrSplit2[i2]);
            }
            return bArr2;
        } catch (Throwable th) {
            dl.a(th, "ut", "gIV");
            return new byte[16];
        }
    }

    public static boolean b(Context context) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.android.vending", 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static byte[] d(byte[] bArr) {
        try {
            return h(bArr);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return new byte[0];
        }
    }

    public static String e(byte[] bArr) {
        try {
            return g(bArr);
        } catch (Throwable th) {
            dl.a(th, "ut", "h2s");
            return null;
        }
    }

    public static String f(byte[] bArr) {
        try {
            return g(bArr);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static String c(String str) {
        if (str.length() < 2) {
            return "";
        }
        return cv.a(str.substring(1));
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        String strC = cv.c(a(str));
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) ((strC.length() % 26) + 65));
            sb.append(strC);
            return StringBuilderCache.release(sb);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }

    public static byte[] e(String str) {
        if (str.length() % 2 != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("0");
            sb.append(str);
            str = StringBuilderCache.release(sb);
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) Integer.parseInt(str.substring(i2, i2 + 2), 16);
        }
        return bArr;
    }

    public static String g(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (bArr == null) {
            return null;
        }
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('0');
                sb2.append(hexString);
                hexString = StringBuilderCache.release(sb2);
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static byte[] h(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream = null;
        if (bArr == null) {
            return null;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream2.write(bArr);
                    gZIPOutputStream2.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream2.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        if (gZIPOutputStream != null) {
                            gZIPOutputStream.close();
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                            throw th2;
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
        }
    }

    public static byte[] b(byte[] bArr) {
        try {
            return h(bArr);
        } catch (Throwable th) {
            dl.a(th, "ut", "gZp");
            return new byte[0];
        }
    }

    public static byte[] c(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream;
        ZipOutputStream zipOutputStream;
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            zipOutputStream = new ZipOutputStream(byteArrayOutputStream);
                            try {
                                zipOutputStream.putNextEntry(new ZipEntry("log"));
                                zipOutputStream.write(bArr);
                                zipOutputStream.closeEntry();
                                zipOutputStream.finish();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                try {
                                    zipOutputStream.close();
                                } catch (Throwable th) {
                                    dl.a(th, "ut", "zp1");
                                }
                                byteArrayOutputStream.close();
                                return byteArray;
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    dl.a(th, "ut", "zp");
                                    if (zipOutputStream != null) {
                                        try {
                                            zipOutputStream.close();
                                        } catch (Throwable th3) {
                                            dl.a(th3, "ut", "zp1");
                                        }
                                    }
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                        return null;
                                    }
                                    return null;
                                } catch (Throwable th4) {
                                    if (zipOutputStream != null) {
                                        try {
                                            zipOutputStream.close();
                                        } catch (Throwable th5) {
                                            dl.a(th5, "ut", "zp1");
                                        }
                                    }
                                    if (byteArrayOutputStream != null) {
                                        try {
                                            byteArrayOutputStream.close();
                                            throw th4;
                                        } catch (Throwable th6) {
                                            dl.a(th6, "ut", "zp2");
                                            throw th4;
                                        }
                                    }
                                    throw th4;
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            zipOutputStream = null;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        byteArrayOutputStream = null;
                        zipOutputStream = null;
                    }
                }
            } catch (Throwable th9) {
                dl.a(th9, "ut", "zp2");
            }
        }
        return null;
    }

    public static void f(String str) {
        if (str.length() < 78) {
            StringBuilder sb = new StringBuilder("|");
            sb.append(str);
            for (int i = 0; i < 78 - str.length(); i++) {
                sb.append(" ");
            }
            sb.append("|");
            g(sb.toString());
            return;
        }
        String strSubstring = str.substring(0, 78);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("|");
        sb2.append(strSubstring);
        sb2.append("|");
        g(StringBuilderCache.release(sb2));
        f(str.substring(78));
    }

    public static String d(String str) {
        try {
        } catch (Throwable th) {
            dl.a(th, "ut", "sPa");
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] strArrSplit = str.split("&");
        Arrays.sort(strArrSplit);
        StringBuffer stringBuffer = new StringBuffer();
        for (String str2 : strArrSplit) {
            stringBuffer.append(str2);
            stringBuffer.append("&");
        }
        String string = stringBuffer.toString();
        if (string.length() > 1) {
            return (String) string.subSequence(0, string.length() - 1);
        }
        return str;
    }

    public static String a(Throwable th) {
        StringWriter stringWriter;
        PrintWriter printWriter;
        try {
            stringWriter = new StringWriter();
            try {
                printWriter = new PrintWriter(stringWriter);
                try {
                    th.printStackTrace(printWriter);
                    for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
                        cause.printStackTrace(printWriter);
                    }
                    String string = stringWriter.toString();
                    try {
                        stringWriter.close();
                    } catch (Throwable th2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                    }
                    try {
                        printWriter.close();
                        return string;
                    } catch (Throwable th3) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                        return string;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        if (stringWriter != null) {
                            try {
                                stringWriter.close();
                            } catch (Throwable th5) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
                            }
                        }
                        if (printWriter != null) {
                            try {
                                printWriter.close();
                                return null;
                            } catch (Throwable th6) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th6);
                                return null;
                            }
                        }
                        return null;
                    } catch (Throwable th7) {
                        if (stringWriter != null) {
                            try {
                                stringWriter.close();
                            } catch (Throwable th8) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th8);
                            }
                        }
                        if (printWriter != null) {
                            try {
                                printWriter.close();
                                throw th7;
                            } catch (Throwable th9) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th9);
                                throw th7;
                            }
                        }
                        throw th7;
                    }
                }
            } catch (Throwable th10) {
                th = th10;
                printWriter = null;
            }
        } catch (Throwable th11) {
            th = th11;
            stringWriter = null;
            printWriter = null;
        }
    }

    public static boolean a(Context context, boolean z) {
        return dr.a(context, z);
    }

    public static boolean a(JSONObject jSONObject, String str) {
        if (jSONObject != null && jSONObject.has(str)) {
            return true;
        }
        return false;
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream, String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            try {
                byteArrayOutputStream.write(new byte[]{0});
                return;
            } catch (IOException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        int length = str.length();
        if (length > 255) {
            length = 255;
        }
        a(byteArrayOutputStream, (byte) length, a(str));
    }

    public static boolean a(Context context, String str) {
        if (context == null || context.checkCallingOrSelfPermission(str) != 0) {
            return false;
        }
        if (context.getApplicationInfo().targetSdkVersion >= 23) {
            try {
                if (((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(context.getClass().getMethod("checkSelfPermission", String.class), context, new Object[]{str})).intValue() != 0) {
                    return false;
                }
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    public static Method a(Class cls, String str, Class<?>... clsArr) {
        try {
            return cls.getDeclaredMethod(c(str), clsArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream, byte b2, byte[] bArr) throws IOException {
        try {
            byteArrayOutputStream.write(new byte[]{b2});
            int i = b2 & 255;
            if (i < 255) {
                if (i > 0) {
                    byteArrayOutputStream.write(bArr);
                }
            } else if (i == 255) {
                byteArrayOutputStream.write(bArr, 0, 255);
            }
        } catch (IOException e) {
            dl.a(e, "ut", "wFie");
        }
    }

    public static void a(Context context, String str, String str2, JSONObject jSONObject) {
        String strRelease;
        String string;
        String string2;
        String string3 = "";
        String strE = cq.e(context);
        String strB = cx.b(strE);
        String strA = cq.a(context);
        try {
            if (!jSONObject.has("info")) {
                string = "";
                strRelease = "";
            } else {
                string = JSONObjectProtectorUtils.getString(jSONObject, "info");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("请在高德开放平台官网中搜索\"");
                sb.append(string);
                sb.append("\"相关内容进行解决");
                strRelease = StringBuilderCache.release(sb);
            }
            try {
                if ("INVALID_USER_SCODE".equals(string)) {
                    if (!jSONObject.has("sec_code")) {
                        string2 = "";
                    } else {
                        string2 = JSONObjectProtectorUtils.getString(jSONObject, "sec_code");
                    }
                    if (jSONObject.has("sec_code_debug")) {
                        string3 = JSONObjectProtectorUtils.getString(jSONObject, "sec_code_debug");
                    }
                    if (strB.equals(string2) || strB.equals(string3)) {
                        strRelease = "请在高德开放平台官网中搜索\"请求内容过长导致业务调用失败\"相关内容进行解决";
                    }
                } else if ("INVALID_USER_KEY".equals(string)) {
                    if (jSONObject.has("key")) {
                        string3 = JSONObjectProtectorUtils.getString(jSONObject, "key");
                    }
                    if (string3.length() > 0 && !strA.equals(string3)) {
                        strRelease = "请在高德开放平台官网上发起技术咨询工单—>账号与Key问题，咨询INVALID_USER_KEY如何解决";
                    }
                }
            } catch (Throwable unused) {
                string3 = strRelease;
                strRelease = string3;
                g(a);
                g("                                   鉴权错误信息                                  ");
                g(a);
                f("SHA1Package:" + strE);
                f("key:" + strA);
                f("csid:" + str);
                f("gsid:" + str2);
                f("json:" + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                g("                                                                               ");
                g(strRelease);
                g(a);
            }
        } catch (Throwable unused2) {
        }
        g(a);
        g("                                   鉴权错误信息                                  ");
        g(a);
        f("SHA1Package:" + strE);
        f("key:" + strA);
        f("csid:" + str);
        f("gsid:" + str2);
        f("json:" + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        g("                                                                               ");
        g(strRelease);
        g(a);
    }
}
