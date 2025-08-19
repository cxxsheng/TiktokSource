package X;

import com.GlobalProxyLancet;
import com.unionpay.utils.c;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.HashMap;

/* renamed from: X.0Hum, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460410Hum {
    public static final HashMap LIZ = new c();

    public static String LIZIZ(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[2048];
        while (true) {
            try {
                int i = inputStream.read(bArr);
                if (i <= 0) {
                    return byteArrayOutputStream.toString("UTF-8");
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    public static String LIZJ(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            String hexString = Integer.toHexString(bArr[i]);
            int length = hexString.length();
            if (length == 1) {
                hexString = "0".concat(hexString);
            } else if (length > 2) {
                hexString = hexString.substring(length - 2, length);
            }
            sb.append(hexString.toUpperCase());
            if (i < bArr.length - 1) {
                sb.append(':');
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050 A[Catch: NoSuchAlgorithmException | CertificateEncodingException -> 0x005d, NoSuchAlgorithmException -> 0x005f, Exception -> 0x006c, TRY_LEAVE, TryCatch #1 {Exception -> 0x006c, blocks: (B:4:0x0005, B:8:0x000f, B:13:0x001b, B:15:0x001f, B:17:0x0022, B:19:0x0027, B:20:0x0030, B:24:0x003e, B:28:0x004a, B:30:0x0050, B:36:0x0065, B:34:0x0060, B:26:0x0046, B:22:0x0038, B:10:0x0015), top: B:42:0x0005, inners: #0, #2, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065 A[Catch: Exception -> 0x006c, TryCatch #1 {Exception -> 0x006c, blocks: (B:4:0x0005, B:8:0x000f, B:13:0x001b, B:15:0x001f, B:17:0x0022, B:19:0x0027, B:20:0x0030, B:24:0x003e, B:28:0x004a, B:30:0x0050, B:36:0x0065, B:34:0x0060, B:26:0x0046, B:22:0x0038, B:10:0x0015), top: B:42:0x0005, inners: #0, #2, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(android.content.Context r4, java.lang.String r5, java.lang.String r6) throws java.security.NoSuchAlgorithmException, java.security.cert.CertificateException {
        /*
            java.lang.String r3 = ""
            r2 = 0
            if (r4 == 0) goto La
            android.content.pm.PackageManager r1 = r4.getPackageManager()     // Catch: java.lang.Exception -> L6c
            goto Lb
        La:
            r1 = r2
        Lb:
            if (r1 == 0) goto L18
            r0 = 64
            android.content.pm.PackageInfo r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r1, r5, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L14 java.lang.Exception -> L6c
            goto L19
        L14:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Exception -> L6c
        L18:
            r0 = r2
        L19:
            if (r0 == 0) goto L6c
            android.content.pm.Signature[] r1 = r0.signatures     // Catch: java.lang.Exception -> L6c
            if (r1 == 0) goto L6c
            int r0 = r1.length     // Catch: java.lang.Exception -> L6c
            if (r0 <= 0) goto L6c
            r0 = 0
            r0 = r1[r0]     // Catch: java.lang.Exception -> L6c
            if (r0 == 0) goto L6c
            byte[] r0 = r0.toByteArray()     // Catch: java.lang.Exception -> L6c
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: java.lang.Exception -> L6c
            r1.<init>(r0)     // Catch: java.lang.Exception -> L6c
            java.lang.String r0 = "X509"
            java.security.cert.CertificateFactory r0 = java.security.cert.CertificateFactory.getInstance(r0)     // Catch: java.security.cert.CertificateException -> L37 java.lang.Exception -> L6c
            goto L3c
        L37:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Exception -> L6c
            r0 = r2
        L3c:
            if (r0 == 0) goto L49
            java.security.cert.Certificate r0 = r0.generateCertificate(r1)     // Catch: java.security.cert.CertificateException -> L45 java.lang.Exception -> L6c
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0     // Catch: java.security.cert.CertificateException -> L45 java.lang.Exception -> L6c
            goto L4a
        L45:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Exception -> L6c
        L49:
            r0 = r2
        L4a:
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r6)     // Catch: java.security.cert.CertificateEncodingException -> L5d java.security.NoSuchAlgorithmException -> L5f java.lang.Exception -> L6c
            if (r0 == 0) goto L63
            byte[] r0 = r0.getEncoded()     // Catch: java.security.cert.CertificateEncodingException -> L5d java.security.NoSuchAlgorithmException -> L5f java.lang.Exception -> L6c
            byte[] r0 = r1.digest(r0)     // Catch: java.security.cert.CertificateEncodingException -> L5d java.security.NoSuchAlgorithmException -> L5f java.lang.Exception -> L6c
            java.lang.String r2 = LIZJ(r0)     // Catch: java.security.cert.CertificateEncodingException -> L5d java.security.NoSuchAlgorithmException -> L5f java.lang.Exception -> L6c
            goto L63
        L5d:
            r0 = move-exception
            goto L60
        L5f:
            r0 = move-exception
        L60:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Exception -> L6c
        L63:
            if (r2 == 0) goto L6c
            java.lang.String r0 = ":"
            java.lang.String r0 = r2.replaceAll(r0, r3)     // Catch: java.lang.Exception -> L6c
            return r0
        L6c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C460410Hum.LIZLLL(android.content.Context, java.lang.String, java.lang.String):java.lang.String");
    }

    public static String LJ(String str) {
        if (str == null) {
            return "";
        }
        char[] charArray = "0123456789ABCDEF".toCharArray();
        StringBuilder sb = new StringBuilder("");
        for (byte b : str.getBytes()) {
            sb.append(charArray[(b & 240) >> 4]);
            sb.append(charArray[b & 15]);
        }
        return sb.toString().trim();
    }

    public static String LJFF(String str) {
        if (str == null) {
            return "";
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[\":,\\[\\]{}]").matcher(str).replaceAll("").trim();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.content.Context r10) throws java.lang.NumberFormatException {
        /*
            java.lang.String r9 = "sePayConf"
            java.lang.String r1 = "configs"
            java.lang.String r4 = com.unionpay.utils.UPUtils.LIZ(r10, r1)
            java.lang.String r0 = "mode"
            java.lang.String r3 = com.unionpay.utils.UPUtils.LIZ(r10, r0)
            java.lang.String r0 = "or"
            java.lang.String r8 = com.unionpay.utils.UPUtils.LIZ(r10, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r6 = 0
            r5 = 2
            java.lang.String r10 = ""
            if (r0 != 0) goto L94
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L94
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L94
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L94
            r2.<init>(r4)     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = "sign"
            java.lang.String r7 = X.C0H4G.LIZIZ(r2, r0)     // Catch: java.lang.Exception -> L94
            int r4 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.Exception -> L3d
            goto L3e
        L3d:
            r4 = 0
        L3e:
            java.lang.String r3 = new java.lang.String     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r2, r1)     // Catch: java.lang.Exception -> L94
            byte[] r0 = android.util.Base64.decode(r0, r5)     // Catch: java.lang.Exception -> L94
            r3.<init>(r0)     // Catch: java.lang.Exception -> L94
            boolean r0 = r2.has(r9)     // Catch: java.lang.Exception -> L94
            if (r0 == 0) goto L65
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r2, r9)     // Catch: java.lang.Exception -> L94
            byte[] r0 = android.util.Base64.decode(r0, r5)     // Catch: java.lang.Exception -> L94
            r1.<init>(r0)     // Catch: java.lang.Exception -> L94
        L5e:
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L94
            if (r0 == 0) goto L68
            goto L67
        L65:
            r1 = r10
            goto L5e
        L67:
            r1 = r10
        L68:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L94
            r0.<init>()     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = O.O.C(r3, r1, r8)     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = com.unionpay.utils.UPUtils.LIZIZ(r0)     // Catch: java.lang.Exception -> L94
            java.lang.String r2 = LJ(r0)     // Catch: java.lang.Exception -> L94
            byte[] r0 = com.unionpay.utils.UPUtils.forConfig(r4, r7)     // Catch: java.lang.Throwable -> L82
            java.lang.String r1 = com.unionpay.utils.UPUtils.LIZJ(r0)     // Catch: java.lang.Throwable -> L82
            goto L87
        L82:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Exception -> L94
            r1 = 0
        L87:
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L94
            if (r0 != 0) goto L94
            boolean r0 = r1.equals(r2)     // Catch: java.lang.Exception -> L94
            if (r0 == 0) goto L94
            goto L95
        L94:
            r3 = r10
        L95:
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch: java.lang.Exception -> Lca
            r4.<init>(r3)     // Catch: java.lang.Exception -> Lca
            int r3 = r4.length()
        L9e:
            if (r6 >= r3) goto Lca
            java.lang.Object r2 = X.C0H4G.LIZ(r4, r6)
            if (r2 == 0) goto Lc7
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            java.lang.String r0 = "type"
            java.lang.String r1 = X.C0H4G.LIZIZ(r2, r0)
            java.lang.String r0 = "app"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lc7
            java.lang.String r0 = "ca"
            java.lang.String r0 = X.C0H4G.LIZIZ(r2, r0)
            java.lang.String r1 = new java.lang.String
            byte[] r0 = android.util.Base64.decode(r0, r5)
            r1.<init>(r0)
            return r1
        Lc7:
            int r6 = r6 + 1
            goto L9e
        Lca:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C460410Hum.LIZ(android.content.Context):java.lang.String");
    }
}
