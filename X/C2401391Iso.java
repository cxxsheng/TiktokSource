package X;

import android.util.ArrayMap;
import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.signature.SignatureNotFoundException;
import com.bytedance.mira.signature.VerbatimX509Certificate;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* renamed from: X.1Iso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2401391Iso {
    public static X509Certificate[][] LIZIZ(String str) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        try {
            C2401401Isp c2401401IspLIZ = LIZ(randomAccessFile);
            randomAccessFile.close();
            return c2401401IspLIZ.LIZ;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    randomAccessFile.close();
                    throw th2;
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                    throw th2;
                }
            }
        }
    }

    public static C2401401Isp LIZ(RandomAccessFile randomAccessFile) throws SignatureNotFoundException, IOException, CertificateException {
        C2363031HVi c2363031HViLIZJ = C2363061HVl.LIZJ(randomAccessFile, 1896449818);
        ArrayMap arrayMap = new ArrayMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer byteBufferLJI = C2363061HVl.LJI(c2363031HViLIZJ.LIZ);
                int i = 0;
                while (byteBufferLJI.hasRemaining()) {
                    i++;
                    try {
                        arrayList.add(LIZJ(C2363061HVl.LJI(byteBufferLJI), arrayMap, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Failed to parse/verify signer #");
                        sb.append(i);
                        sb.append(" block");
                        throw new SecurityException(StringBuilderCache.release(sb), e);
                    }
                }
                if (i >= 1) {
                    if (!arrayMap.isEmpty()) {
                        C2363061HVl.LJIILIIL(arrayMap, randomAccessFile, c2363031HViLIZJ);
                        if (arrayMap.containsKey(3)) {
                            C2363061HVl.LJIIJ((byte[]) arrayMap.get(3), randomAccessFile.length(), c2363031HViLIZJ);
                        }
                        return new C2401401Isp((X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]));
                    }
                    throw new SecurityException("No content digests found");
                }
                throw new SecurityException("No signers found");
            } catch (IOException e2) {
                throw new SecurityException("Failed to read list of signers", e2);
            }
        } catch (CertificateException e3) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e3);
        }
    }

    public static X509Certificate[] LIZJ(ByteBuffer byteBuffer, Map<Integer, byte[]> map, CertificateFactory certificateFactory) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        ByteBuffer byteBufferLJI = C2363061HVl.LJI(byteBuffer);
        ByteBuffer byteBufferLJI2 = C2363061HVl.LJI(byteBuffer);
        byte[] bArrLJIIJJI = C2363061HVl.LJIIJJI(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArrLJIIJJI2 = null;
        int i = 0;
        int i2 = -1;
        byte[] bArrLJIIJJI3 = null;
        while (true) {
            boolean z = true;
            if (byteBufferLJI2.hasRemaining()) {
                i++;
                try {
                    ByteBuffer byteBufferLJI3 = C2363061HVl.LJI(byteBufferLJI2);
                    if (byteBufferLJI3.remaining() >= 8) {
                        int i3 = byteBufferLJI3.getInt();
                        arrayList.add(Integer.valueOf(i3));
                        if (i3 != 513 && i3 != 514 && i3 != 769 && i3 != 1057 && i3 != 1059 && i3 != 1061) {
                            switch (i3) {
                                case 257:
                                case 258:
                                case 259:
                                case 260:
                                    break;
                                default:
                                    z = false;
                                    break;
                            }
                        }
                        if (z && (i2 == -1 || C2363061HVl.LIZ(i3, i2) > 0)) {
                            bArrLJIIJJI3 = C2363061HVl.LJIIJJI(byteBufferLJI3);
                            i2 = i3;
                        }
                    } else {
                        throw new SecurityException("Signature record too short");
                    }
                } catch (IOException | BufferUnderflowException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Failed to parse signature record #");
                    sb.append(i);
                    throw new SecurityException(StringBuilderCache.release(sb), e);
                }
            } else {
                if (i2 == -1) {
                    if (i == 0) {
                        throw new SecurityException("No signatures found");
                    }
                    throw new SecurityException("No supported signatures found");
                }
                String strLJIIIIZZ = C2363061HVl.LJIIIIZZ(i2);
                Pair<String, ? extends AlgorithmParameterSpec> pairLJIIIZ = C2363061HVl.LJIIIZ(i2);
                String str = (String) pairLJIIIZ.first;
                AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairLJIIIZ.second;
                try {
                    PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(strLJIIIIZZ).generatePublic(new X509EncodedKeySpec(bArrLJIIJJI));
                    Signature signature = Signature.getInstance(str);
                    signature.initVerify(publicKeyGeneratePublic);
                    if (algorithmParameterSpec != null) {
                        signature.setParameter(algorithmParameterSpec);
                    }
                    signature.update(byteBufferLJI);
                    if (signature.verify(bArrLJIIJJI3)) {
                        byteBufferLJI.clear();
                        ByteBuffer byteBufferLJI4 = C2363061HVl.LJI(byteBufferLJI);
                        ArrayList arrayList2 = new ArrayList();
                        int i4 = 0;
                        while (byteBufferLJI4.hasRemaining()) {
                            i4++;
                            try {
                                ByteBuffer byteBufferLJI5 = C2363061HVl.LJI(byteBufferLJI4);
                                if (byteBufferLJI5.remaining() >= 8) {
                                    int i5 = byteBufferLJI5.getInt();
                                    arrayList2.add(Integer.valueOf(i5));
                                    if (i5 == i2) {
                                        bArrLJIIJJI2 = C2363061HVl.LJIIJJI(byteBufferLJI5);
                                    }
                                } else {
                                    throw new IOException("Record too short");
                                }
                            } catch (IOException | BufferUnderflowException e2) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Failed to parse digest record #");
                                sb2.append(i4);
                                throw new IOException(StringBuilderCache.release(sb2), e2);
                            }
                        }
                        if (arrayList.equals(arrayList2)) {
                            int iLJII = C2363061HVl.LJII(i2);
                            byte[] bArr = (byte[]) ((ArrayMap) map).put(Integer.valueOf(iLJII), bArrLJIIJJI2);
                            if (bArr != null && !MessageDigest.isEqual(bArr, bArrLJIIJJI2)) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(C2363061HVl.LJ(iLJII));
                                sb3.append(" contents digest does not match the digest specified by a preceding signer");
                                throw new SecurityException(StringBuilderCache.release(sb3));
                            }
                            ByteBuffer byteBufferLJI6 = C2363061HVl.LJI(byteBufferLJI);
                            ArrayList arrayList3 = new ArrayList();
                            int i6 = 0;
                            while (byteBufferLJI6.hasRemaining()) {
                                i6++;
                                byte[] bArrLJIIJJI4 = C2363061HVl.LJIIJJI(byteBufferLJI6);
                                try {
                                    arrayList3.add(new VerbatimX509Certificate((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrLJIIJJI4)), bArrLJIIJJI4));
                                } catch (CertificateException e3) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("Failed to decode certificate #");
                                    sb4.append(i6);
                                    throw new SecurityException(StringBuilderCache.release(sb4), e3);
                                }
                            }
                            if (!arrayList3.isEmpty()) {
                                if (Arrays.equals(bArrLJIIJJI, ((Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                                    ByteBuffer byteBufferLJI7 = C2363061HVl.LJI(byteBufferLJI);
                                    while (byteBufferLJI7.hasRemaining()) {
                                        ByteBuffer byteBufferLJI8 = C2363061HVl.LJI(byteBufferLJI7);
                                        if (byteBufferLJI8.remaining() >= 4) {
                                            if (byteBufferLJI8.getInt() == -1091571699) {
                                                if (byteBufferLJI8.remaining() >= 4) {
                                                    if (byteBufferLJI8.getInt() == 3) {
                                                        throw new SecurityException("V2 signature indicates APK is signed using APK Signature Scheme v3, but none was found. Signature stripped?");
                                                    }
                                                } else {
                                                    StringBuilder sb5 = StringBuilderCache.get();
                                                    sb5.append("V2 Signature Scheme Stripping Protection Attribute  value too small. Expected 4 bytes, but found ");
                                                    sb5.append(byteBufferLJI8.remaining());
                                                    throw new IOException(StringBuilderCache.release(sb5));
                                                }
                                            }
                                        } else {
                                            StringBuilder sb6 = StringBuilderCache.get();
                                            sb6.append("Remaining buffer too short to contain additional attribute ID. Remaining: ");
                                            sb6.append(byteBufferLJI8.remaining());
                                            throw new IOException(StringBuilderCache.release(sb6));
                                        }
                                    }
                                    return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
                                }
                                throw new SecurityException("Public key mismatch between certificate and signature record");
                            }
                            throw new SecurityException("No certificates listed");
                        }
                        throw new SecurityException("Signature algorithms don't match between digests and signatures records");
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(str);
                    sb7.append(" signature did not verify");
                    throw new SecurityException(StringBuilderCache.release(sb7));
                } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException e4) {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("Failed to verify ");
                    sb8.append(str);
                    sb8.append(" signature");
                    throw new SecurityException(StringBuilderCache.release(sb8), e4);
                }
            }
        }
    }
}
