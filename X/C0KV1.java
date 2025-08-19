package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KV1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KV1 implements C0KV3 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0067: MOVE (r8 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:17104999), block:B:28:0x0067 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] LIZIZ(java.lang.String r8) throws java.lang.Throwable {
        /*
            java.io.File r0 = new java.io.File
            r0.<init>(r8)
            r7 = 0
            r8 = 0
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L6b
            r5.<init>(r0)     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L6b
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            r6.<init>()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r0]     // Catch: java.lang.Exception -> L27 java.lang.Throwable -> L66
        L15:
            int r1 = r5.read(r2)     // Catch: java.lang.Exception -> L27 java.lang.Throwable -> L66
            r0 = -1
            if (r1 <= r0) goto L20
            r6.write(r2, r7, r1)     // Catch: java.lang.Exception -> L27 java.lang.Throwable -> L66
            goto L15
        L20:
            r6.flush()     // Catch: java.lang.Exception -> L27 java.lang.Throwable -> L66
            r5.close()
            goto L5c
        L27:
            r4 = move-exception
            goto L31
        L29:
            r1 = move-exception
            goto L68
        L2b:
            r4 = move-exception
            r6 = r8
            goto L31
        L2e:
            r4 = move-exception
            r6 = r8
            r5 = r8
        L31:
            java.lang.String r3 = "c.s.a.u.aw.i.sd.ut.do.StoryPictureDecrypter"
            java.lang.String r2 = "reaenc1fibyt"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L66
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L66
            java.lang.String r0 = "readEncryptFileByte e="
            r1.append(r0)     // Catch: java.lang.Throwable -> L66
            java.lang.String r0 = r4.getMessage()     // Catch: java.lang.Throwable -> L66
            r1.append(r0)     // Catch: java.lang.Throwable -> L66
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L66
            r0 = 14
            X.C559630LqQ.LJFF(r1, r7, r7, r7, r0)     // Catch: java.lang.Throwable -> L66
            if (r5 == 0) goto L5a
            r5.close()
        L5a:
            if (r6 == 0) goto L5f
        L5c:
            r6.close()
        L5f:
            if (r6 == 0) goto L65
            byte[] r8 = r6.toByteArray()
        L65:
            return r8
        L66:
            r1 = move-exception
            r8 = r6
        L68:
            r0 = r8
            r8 = r5
            goto L6d
        L6b:
            r1 = move-exception
            r0 = r8
        L6d:
            if (r8 == 0) goto L72
            r8.close()
        L72:
            if (r0 == 0) goto L77
            r0.close()
        L77:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0KV1.LIZIZ(java.lang.String):byte[]");
    }

    @Override // X.C0KV3
    public final boolean LIZ(C0KV9 downloadContext, Function1<? super Pair<Boolean, String>, Unit> callback) {
        Intrinsics.checkNotNullParameter(downloadContext, "downloadContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = downloadContext.LIZIZ;
        String str2 = downloadContext.LIZ;
        Intrinsics.checkNotNull(str2);
        String str3 = downloadContext.LJI;
        String str4 = downloadContext.LJII;
        if (str4 == null) {
            str4 = "";
        }
        boolean zLIZJ = false;
        if (str != null && str3 != null) {
            try {
                byte[] bArrLIZIZ = LIZIZ(str2);
                if (bArrLIZIZ != null) {
                    android.util.Pair<byte[], Integer> pairDecrypt = C1754270vdu.LIZ().getProxy().decrypt(bArrLIZIZ, str);
                    Object first = pairDecrypt.first;
                    Intrinsics.checkNotNullExpressionValue(first, "first");
                    Object second = pairDecrypt.second;
                    Intrinsics.checkNotNullExpressionValue(second, "second");
                    zLIZJ = LIZJ(((Number) second).intValue(), str3, str4, (byte[]) first);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.do.StoryPictureDecrypter", "decryptFileInner", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("decryptFile e=");
                sb.append(e.getMessage());
                C559630LqQ.LJFF(StringBuilderCache.release(sb), zLIZJ, zLIZJ, zLIZJ, 14);
            }
        }
        String str5 = downloadContext.LIZ;
        Intrinsics.checkNotNull(str5);
        File file = new File(str5);
        if (file.isFile() && file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        callback.invoke(new Pair(Boolean.valueOf(zLIZJ), ""));
        return zLIZJ;
    }

    public static boolean LIZJ(int i, String str, String str2, byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        File file = new File(StringBuilderCache.release(sb));
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e) {
                e = e;
            }
        } finally {
            th = th;
            if (fileOutputStream == null) {
            }
            fileOutputStream.close();
            throw th;
        }
        try {
            fileOutputStream.write(bArr, 0, i);
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (Exception e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.do.StoryPictureDecrypter", "wrstr1tfi", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("writeStreamToFile e=");
            sb2.append(e.getMessage());
            C559630LqQ.LJFF(StringBuilderCache.release(sb2), false, false, false, 14);
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            return false;
        } catch (Throwable th) {
            th = th;
            fileOutputStream.close();
            throw th;
        }
    }
}
