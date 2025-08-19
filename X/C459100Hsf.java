package X;

import android.content.pm.Signature;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.signature.ApkSignatureSchemeV3Verifier;
import com.bytedance.mira.signature.SignatureNotFoundException;
import com.bytedance.mira.signature.SigningDetails;
import com.bytedance.mira.signature.VerifyException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* renamed from: X.0Hsf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459100Hsf {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.pm.Signature[] LIZ(java.security.cert.Certificate[][] r10) throws java.lang.SecurityException {
        /*
            int r0 = r10.length
            android.content.pm.Signature[] r3 = new android.content.pm.Signature[r0]
            r9 = 0
            r2 = 0
        L5:
            int r0 = r10.length
            if (r2 >= r0) goto L9a
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            r6 = 1
            if (r1 > r0) goto L97
            r0 = 1
        L10:
            if (r0 == 0) goto L7f
            java.lang.Class<android.content.pm.Signature> r7 = android.content.pm.Signature.class
            java.lang.Class[] r5 = new java.lang.Class[r6]
            java.lang.Class<java.security.cert.Certificate[]> r0 = java.security.cert.Certificate[].class
            r5[r9] = r0
            java.lang.reflect.Method r1 = X.C02TM.LIZJ
            if (r1 == 0) goto L54
            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L29
            r0[r9] = r5     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r1.invoke(r7, r0)     // Catch: java.lang.Throwable -> L29
            java.lang.reflect.Constructor r4 = (java.lang.reflect.Constructor) r4     // Catch: java.lang.Throwable -> L29
            goto L55
        L29:
            r4 = move-exception
            java.lang.StringBuilder r8 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "DoubleReflector"
            r8.append(r0)
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = r7.getName()
            r1[r9] = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r1[r6] = r0
            java.lang.String r0 = "getConstructor %s<init>%s failed !!!"
            java.lang.String r0 = java.lang.String.format(r0, r1)
            r8.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r8)
            java.lang.String r0 = "mira"
            com.bytedance.mira.log.MiraLogger.LJFF(r0, r1, r4)
        L54:
            r4 = 0
        L55:
            if (r4 != 0) goto L5b
            java.lang.reflect.Constructor r4 = com.bytedance.mira.compat.p.HackHelper.getConstructor(r7, r5)
        L5b:
            if (r4 == 0) goto L60
            r4.setAccessible(r6)
        L60:
            if (r4 == 0) goto L93
            boolean r0 = r4.isAccessible()
            if (r0 == 0) goto L93
            java.lang.Object[] r1 = new java.lang.Object[r6]     // Catch: java.lang.reflect.InvocationTargetException -> L75 java.lang.InstantiationException -> L7a java.lang.IllegalAccessException -> L8f
            r0 = r10[r2]     // Catch: java.lang.reflect.InvocationTargetException -> L75 java.lang.InstantiationException -> L7a java.lang.IllegalAccessException -> L8f
            r1[r9] = r0     // Catch: java.lang.reflect.InvocationTargetException -> L75 java.lang.InstantiationException -> L7a java.lang.IllegalAccessException -> L8f
            java.lang.Object r0 = r4.newInstance(r1)     // Catch: java.lang.reflect.InvocationTargetException -> L75 java.lang.InstantiationException -> L7a java.lang.IllegalAccessException -> L8f
            r3[r2] = r0     // Catch: java.lang.reflect.InvocationTargetException -> L75 java.lang.InstantiationException -> L7a java.lang.IllegalAccessException -> L8f
            goto L93
        L75:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            goto L93
        L7a:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            goto L93
        L7f:
            android.content.pm.Signature r1 = new android.content.pm.Signature
            r0 = r10[r2]
            r0 = r0[r9]
            byte[] r0 = r0.getEncoded()
            r1.<init>(r0)
            r3[r2] = r1
            goto L93
        L8f:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L93:
            int r2 = r2 + 1
            goto L5
        L97:
            r0 = 0
            goto L10
        L9a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C459100Hsf.LIZ(java.security.cert.Certificate[][]):android.content.pm.Signature[]");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SigningDetails LIZIZ(String str) throws IOException, VerifyException {
        Signature[] signatureArr;
        int[] iArr;
        try {
            RunnableC458730Hs4.LIZIZ("schema_v3");
            C459120Hsh c459120HshLIZIZ = ApkSignatureSchemeV3Verifier.LIZIZ(str);
            Signature[] signatureArrLIZ = LIZ(new Certificate[][]{c459120HshLIZIZ.LIZ});
            C459110Hsg c459110Hsg = c459120HshLIZIZ.LIZIZ;
            if (c459110Hsg != null) {
                int size = c459110Hsg.LIZ.size();
                signatureArr = new Signature[size];
                iArr = new int[c459120HshLIZIZ.LIZIZ.LIZIZ.size()];
                for (int i = 0; i < size; i++) {
                    signatureArr[i] = new Signature(c459120HshLIZIZ.LIZIZ.LIZ.get(i).getEncoded());
                    iArr[i] = c459120HshLIZIZ.LIZIZ.LIZIZ.get(i).intValue();
                }
            } else {
                signatureArr = null;
                iArr = null;
            }
            return new SigningDetails(signatureArrLIZ, 3, signatureArr, iArr);
        } catch (SignatureNotFoundException e) {
            RunnableC458730Hs4.LIZJ("schema_v3_not_found", null, e);
            try {
                RunnableC458730Hs4.LIZIZ("schema_v2");
                return new SigningDetails(LIZ(C2401391Iso.LIZIZ(str)), 2, null, null);
            } catch (SignatureNotFoundException e2) {
                RunnableC458730Hs4.LIZJ("schema_v2_not_found", null, e2);
                RunnableC458730Hs4.LIZIZ("schema_v1");
                try {
                    try {
                        JarFile jarFile = new JarFile(str);
                        try {
                            ArrayList arrayList = new ArrayList();
                            JarEntry jarEntry = jarFile.getJarEntry("AndroidManifest.xml");
                            if (jarEntry != null) {
                                Signature[] signatureArrLIZ2 = LIZ(C0HV0.LIZ(jarFile, jarEntry));
                                Enumeration<JarEntry> enumerationEntries = jarFile.entries();
                                while (enumerationEntries.hasMoreElements()) {
                                    try {
                                        JarEntry jarEntryNextElement = enumerationEntries.nextElement();
                                        if (!jarEntryNextElement.isDirectory()) {
                                            String name = jarEntryNextElement.getName();
                                            if (!name.startsWith("META-INF/") && !name.equals("AndroidManifest.xml")) {
                                                arrayList.add(jarEntryNextElement);
                                            }
                                        }
                                    } catch (Throwable th) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("ApkSignatureSchemeV1Verifier entries.nextElement failed.");
                                        sb.append(jarFile.getName());
                                        MiraLogger.LIZIZ("mira/install", StringBuilderCache.release(sb), th);
                                        C459140Hsj.LIZIZ().LIZJ(22997, 0, System.currentTimeMillis(), null, th);
                                    }
                                }
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    JarEntry jarEntry2 = (JarEntry) it.next();
                                    if (!SigningDetails.LIZIZ(signatureArrLIZ2, LIZ(C0HV0.LIZ(jarFile, jarEntry2)))) {
                                        RunnableC458730Hs4.LIZJ("schema_v1_fail_4", jarEntry2.getName(), null);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("Package ");
                                        sb2.append(str);
                                        sb2.append(" has mismatched certificates at entry ");
                                        sb2.append(jarEntry2.getName());
                                        throw new VerifyException(3, StringBuilderCache.release(sb2));
                                    }
                                }
                                SigningDetails signingDetails = new SigningDetails(signatureArrLIZ2, 1, null, null, null);
                                try {
                                    jarFile.close();
                                } catch (Exception unused) {
                                }
                                return signingDetails;
                            }
                            RunnableC458730Hs4.LIZIZ("schema_v1_fail_1");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Package ");
                            sb3.append(str);
                            sb3.append(" has no manifest");
                            throw new VerifyException(1, StringBuilderCache.release(sb3));
                        } catch (IOException e3) {
                            e = e3;
                            RunnableC458730Hs4.LIZJ("schema_v1_fail_6", null, e);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("Failed to collect certificates from ");
                            sb4.append(str);
                            throw new VerifyException(4, StringBuilderCache.release(sb4), e);
                        } catch (RuntimeException e4) {
                            e = e4;
                            RunnableC458730Hs4.LIZJ("schema_v1_fail_6", null, e);
                            StringBuilder sb42 = StringBuilderCache.get();
                            sb42.append("Failed to collect certificates from ");
                            sb42.append(str);
                            throw new VerifyException(4, StringBuilderCache.release(sb42), e);
                        } catch (GeneralSecurityException e5) {
                            e = e5;
                            RunnableC458730Hs4.LIZJ("schema_v1_fail_5", null, e);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("Failed to collect certificates from ");
                            sb5.append(str);
                            throw new VerifyException(2, StringBuilderCache.release(sb5), e);
                        }
                    } finally {
                    }
                } catch (IOException e6) {
                    e = e6;
                    RunnableC458730Hs4.LIZJ("schema_v1_fail_6", null, e);
                    StringBuilder sb422 = StringBuilderCache.get();
                    sb422.append("Failed to collect certificates from ");
                    sb422.append(str);
                    throw new VerifyException(4, StringBuilderCache.release(sb422), e);
                } catch (RuntimeException e7) {
                    e = e7;
                    RunnableC458730Hs4.LIZJ("schema_v1_fail_6", null, e);
                    StringBuilder sb4222 = StringBuilderCache.get();
                    sb4222.append("Failed to collect certificates from ");
                    sb4222.append(str);
                    throw new VerifyException(4, StringBuilderCache.release(sb4222), e);
                } catch (GeneralSecurityException e8) {
                    e = e8;
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (Exception e9) {
                RunnableC458730Hs4.LIZJ("schema_v2_error", null, e9);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Failed to collect certificates from ");
                sb6.append(str);
                sb6.append(" using APK Signature Scheme v2");
                throw new VerifyException(4, StringBuilderCache.release(sb6), e9);
            }
        } catch (Exception e10) {
            RunnableC458730Hs4.LIZJ("schema_v3_error", null, e10);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("Failed to collect certificates from ");
            sb7.append(str);
            sb7.append(" using APK Signature Scheme v3");
            throw new VerifyException(4, StringBuilderCache.release(sb7), e10);
        }
    }
}
