package X;

import Y.ARunnableS175S0200000_44;
import Y.ARunnableS54S1100000_44;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18XL, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18XL extends PthreadAsyncTask<Void, Void, Void> {
    public final String h;
    public final boolean i;
    public long j;
    public MessageDigest k;
    public long l = -1;

    /* renamed from: m, reason: collision with root package name */
    public final int f4456m;
    public final int n;
    public final boolean o;
    public long p;

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        super.onCancelled();
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
        super.onPreExecute();
    }

    public final byte[] LIZ() throws JSONException, IOException {
        int i;
        long jNextLong;
        long j;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(5);
        byte[] bArrArray = byteBufferAllocate.array();
        byte[] bArr = new byte[4];
        new Random().nextBytes(bArr);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
        byteBufferAllocate2.putInt(this.f4456m);
        byte[] bArrArray2 = byteBufferAllocate2.array();
        Long lValueOf2 = Long.valueOf(System.currentTimeMillis());
        ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(8);
        byteBufferAllocate3.putLong(lValueOf2.longValue());
        byte[] bArrArray3 = byteBufferAllocate3.array();
        SecureRandom secureRandom = new SecureRandom();
        do {
            i = 1;
            jNextLong = (secureRandom.nextLong() << 1) >>> 1;
            j = jNextLong % 8999999999L;
        } while ((jNextLong - j) + 8999999998L < 0);
        long j2 = j + 1000000000;
        if (j2 == -1) {
            return null;
        }
        this.j = j2;
        int i2 = 2;
        if (new Random().nextInt(2) == 0) {
            this.k = MessageDigest.getInstance("SHA-256");
            i = 0;
        } else {
            this.k = MessageDigest.getInstance("SHA-512");
            i2 = 3;
        }
        int i3 = Build.VERSION.SDK_INT | Integer.MIN_VALUE;
        ByteBuffer byteBufferAllocate4 = ByteBuffer.allocate(4);
        byteBufferAllocate4.putInt(i3);
        byte[] bArrArray4 = byteBufferAllocate4.array();
        ByteBuffer byteBufferAllocate5 = ByteBuffer.allocate(4);
        byteBufferAllocate5.putInt(this.n);
        byte[] bArrArray5 = byteBufferAllocate5.array();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(bArrArray);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(bArr);
        byteArrayOutputStream.write(i2);
        byteArrayOutputStream.write(bArrArray2);
        byteArrayOutputStream.write(bArrArray3);
        byte[] bArr2 = new byte[8];
        int i4 = 7;
        do {
            bArr2[i4] = (byte) (255 & j2);
            j2 >>= 8;
            i4--;
        } while (i4 >= 0);
        byteArrayOutputStream.write(bArr2);
        byteArrayOutputStream.write(bArrArray5);
        byteArrayOutputStream.write(bArrArray4);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        JSONObject jSONObject = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArrDigest = this.k.digest(byteArray);
        jSONObject.putOpt("digest_duration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        byteArrayOutputStream.write(bArrDigest);
        jSONObject.putOpt("generate_duration", Long.valueOf(System.currentTimeMillis() - lValueOf.longValue()));
        C21343218Xr.LIZJ().LJIIIIZZ(i, "service_udp_send_packet_duration", jSONObject, null);
        return byteArrayOutputStream.toByteArray();
    }

    @Override // android.os.AsyncTask
    public final void onProgressUpdate(Object[] objArr) {
        super.onProgressUpdate(objArr);
    }

    public final boolean LIZJ(byte[] bArr) throws IllegalStateException, JSONException, IOException, SecurityException, IllegalArgumentException {
        LIZIZ(0, 4, bArr);
        LIZIZ(4, 5, bArr);
        byte[] bArrLIZIZ = LIZIZ(5, 15, bArr);
        LIZIZ(15, 23, bArr);
        byte[] bArrLIZIZ2 = LIZIZ(23, 31, bArr);
        byte[] bArrLIZIZ3 = LIZIZ(31, 39, bArr);
        long j = ByteBuffer.wrap(LIZIZ(39, 47, bArr)).getLong();
        int i = (int) (47 + (j * 8));
        byte[] bArrLIZIZ4 = LIZIZ(47, i, bArr);
        int i2 = i + 8;
        long j2 = ByteBuffer.wrap(LIZIZ(i, i2, bArr)).getLong();
        int i3 = (int) (i2 + (8 * j2 * 2));
        byte[] bArrLIZIZ5 = LIZIZ(i2, i3, bArr);
        int i4 = i3 + 8;
        int i5 = (int) (i4 + ByteBuffer.wrap(LIZIZ(i3, i4, bArr)).getLong());
        byte[] bArrLIZIZ6 = LIZIZ(i4, i5, bArr);
        byte[] bArrLIZIZ7 = LIZIZ(i5, bArr.length, bArr);
        byte[] bArrDigest = this.k.digest(LIZIZ(0, i5, bArr));
        if (!Arrays.equals(bArrDigest, Arrays.copyOfRange(bArrLIZIZ7, 0, bArrDigest.length))) {
            return true;
        }
        String strValueOf = String.valueOf(this.j);
        int i6 = 0;
        for (int i7 = 0; i7 < strValueOf.length(); i7++) {
            int numericValue = Character.getNumericValue(strValueOf.charAt(i7));
            if (numericValue > bArrLIZIZ.length) {
                return true;
            }
            i6 += bArrLIZIZ[numericValue] & 255;
        }
        if ((ByteBuffer.wrap(bArrLIZIZ2).getLong() & 1) != 0) {
            String str = new String(bArrLIZIZ6);
            this.p = ByteBuffer.wrap(bArrLIZIZ3).getLong();
            ARunnableS54S1100000_44 aRunnableS54S1100000_44 = new ARunnableS54S1100000_44(this, str, 7);
            if (this.o) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "SplashUDPTask_resolveBuffer");
                transmitHandler.postDelayed(aRunnableS54S1100000_44, 5000L);
            } else {
                aRunnableS54S1100000_44.run();
            }
            long[] jArr = new long[(int) j];
            long[][] jArr2 = (long[][]) Array.newInstance((Class<?>) Long.TYPE, (int) j2, 2);
            StringBuilder sb = new StringBuilder("UDP停投 cid 为: ");
            int i8 = 8;
            if ((this.p & 2) != 0 && bArrLIZIZ4 != null && bArrLIZIZ4.length > 0) {
                int i9 = 0;
                while (i9 < j) {
                    long j3 = ByteBuffer.wrap(bArrLIZIZ4, i9 * 8, i8).getLong();
                    jArr[i9] = j3;
                    sb.append(j3);
                    sb.append(" ");
                    SplashAdLogger splashAdLogger = SplashAdLogger.DEFAULT;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("停投cid为: ");
                    sb2.append((Object) sb);
                    splashAdLogger.aLogI("SplashUDPTask", StringBuilderCache.release(sb2), 0L);
                    i9++;
                    i8 = 8;
                }
            }
            if ((this.p & 4) != 0 && bArrLIZIZ5 != null && bArrLIZIZ5.length > 0) {
                for (int i10 = 0; i10 < j2; i10++) {
                    jArr2[i10][0] = ByteBuffer.wrap(bArrLIZIZ5, i10 * 8 * 2, 8).getLong() * 1000;
                    jArr2[i10][1] = ByteBuffer.wrap(bArrLIZIZ5, ((i10 * 2) + 1) * 8, 8).getLong() * 1000;
                    SplashAdLogger splashAdLogger2 = SplashAdLogger.DEFAULT;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("停投时间段开始时间为: ");
                    sb3.append(C21348118Zo.LIZ(jArr2[i10][0]));
                    sb3.append(", 结束时间段为: ");
                    sb3.append(C21348118Zo.LIZ(jArr2[i10][1]));
                    splashAdLogger2.aLogI("SplashUDPTask", StringBuilderCache.release(sb3), 0L);
                }
            }
            C18WS.LIZJ().LIZLLL.add(new ARunnableS175S0200000_44(jArr, jArr2, 36));
        }
        if (i6 % 10 > 4) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0130 A[Catch: all -> 0x0197, TryCatch #19 {all -> 0x0197, blocks: (B:68:0x011f, B:70:0x0130, B:72:0x0167, B:75:0x0179, B:76:0x0193, B:71:0x0139), top: B:88:0x011f }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0139 A[Catch: all -> 0x0197, TryCatch #19 {all -> 0x0197, blocks: (B:68:0x011f, B:70:0x0130, B:72:0x0167, B:75:0x0179, B:76:0x0193, B:71:0x0139), top: B:88:0x011f }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0177  */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doInBackground(java.lang.Object[] r19) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18XL.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    public static byte[] LIZIZ(int i, int i2, byte[] bArr) {
        if (i < i2 && i <= bArr.length) {
            return Arrays.copyOfRange(bArr, i, i2);
        }
        return new byte[0];
    }

    public final void LIZLLL(int i, String str, boolean z) {
        C18WY.LIZ().LJIIIIZZ = new C21339718Wi(i, this.p, z ? 1 : 0, this.l, str);
        List<Runnable> list = C18WY.LIZ().LJII;
        if (list != null) {
            ArrayList arrayList = (ArrayList) list;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Runnable runnable = (Runnable) it.next();
                if (runnable != null) {
                    runnable.run();
                }
            }
            arrayList.clear();
        }
    }

    public C18XL(String str, int i, boolean z, int i2) {
        if (i > 0) {
            this.f4456m = i;
        } else if (C18WZ.LIZ() != null) {
            this.f4456m = Integer.parseInt(C18WZ.LIZ().LIZIZ());
        }
        this.h = str;
        this.i = false;
        this.o = z;
        this.n = i2;
    }
}
