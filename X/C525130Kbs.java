package X;

import Y.ACallableS0S1201000_12;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.ImMediaFileVersionExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Kbs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525130Kbs {
    public static final ConcurrentHashMap<String, ImResCacheModel> LIZ = new ConcurrentHashMap<>();
    public static final int LIZIZ = ((Number) ImMediaFileVersionExp.LIZ.getValue()).intValue();

    public static ImResCacheModel LIZ(int i, String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap = LIZ;
        if (!concurrentHashMap.containsKey(strRelease)) {
            return null;
        }
        ImResCacheModel imResCacheModel = concurrentHashMap.get(strRelease);
        if (imResCacheModel != null) {
            return imResCacheModel;
        }
        return new ImResCacheModel();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0028 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.Boolean r9, java.lang.String r10) throws java.lang.Throwable {
        /*
            boolean r1 = android.text.TextUtils.isEmpty(r10)
            java.lang.String r0 = ""
            if (r1 == 0) goto L9
            return r0
        L9:
            boolean r1 = X.C1900090zR6.LJIILL(r10)
            r8 = 0
            r7 = 0
            if (r1 == 0) goto L30
            if (r10 == 0) goto L2e
            int r0 = r10.length()
            if (r0 == 0) goto L2e
            r0 = 0
        L1a:
            if (r0 == 0) goto L29
            r0 = r7
        L1d:
            if (r0 == 0) goto L25
            int r1 = r0.length()
            if (r1 != 0) goto L26
        L25:
            r8 = 1
        L26:
            if (r8 == 0) goto L5b
            return r7
        L29:
            java.lang.String r0 = X.C0IF4.LIZIZ(r10)
            goto L1d
        L2e:
            r0 = 1
            goto L1a
        L30:
            android.content.Context r2 = X.C1740710vI2.LIZJ()     // Catch: java.io.FileNotFoundException -> L45 java.lang.Throwable -> Lab
            android.net.Uri r1 = android.net.Uri.parse(r10)     // Catch: java.io.FileNotFoundException -> L45 java.lang.Throwable -> Lab
            java.io.InputStream r6 = bytedance.io.BdFileSystem.getInputStream(r2, r1)     // Catch: java.io.FileNotFoundException -> L45 java.lang.Throwable -> Lab
            java.lang.String r0 = X.C0IF4.LIZLLL(r6)     // Catch: java.io.FileNotFoundException -> L43 java.lang.Throwable -> Lad
            if (r6 == 0) goto L1d
            goto L57
        L43:
            r5 = move-exception
            goto L47
        L45:
            r5 = move-exception
            r6 = r7
        L47:
            java.lang.String r4 = "c.s.a.u.aw.i.bu.mediaselectpage.sender.upl.imr6"
            java.lang.String r3 = "gfimd"
            java.lang.String r2 = "java/io/FileNotFoundException"
            java.lang.String r1 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r3, r2, r1)     // Catch: java.lang.Throwable -> Lad
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5)     // Catch: java.lang.Throwable -> Lad
            if (r6 == 0) goto L1d
        L57:
            r6.close()
            goto L1d
        L5b:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L7e
            if (r9 == 0) goto L7e
            boolean r1 = r9.booleanValue()
            if (r1 == 0) goto L95
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "sendRaw"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r0 = X.C0IF4.LJ(r0)
        L7e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "_version_"
            r1.append(r0)
            int r0 = X.C525130Kbs.LIZIZ
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
        L95:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "unSendRaw"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r0 = X.C0IF4.LJ(r0)
            goto L7e
        Lab:
            r0 = move-exception
            goto Laf
        Lad:
            r0 = move-exception
            r7 = r6
        Laf:
            if (r7 == 0) goto Lb4
            r7.close()
        Lb4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C525130Kbs.LIZIZ(java.lang.Boolean, java.lang.String):java.lang.String");
    }

    public static ImResCacheModel LIZJ(int i, Boolean bool, String str) {
        String strLIZIZ;
        if (str == null || (strLIZIZ = LIZIZ(bool, str)) == null || strLIZIZ.length() == 0) {
            return null;
        }
        ImResCacheModel imResCacheModelLIZ = LIZ(i, strLIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getResCacheFromDB from cacheData ");
        sb.append(strLIZIZ);
        sb.append(' ');
        sb.append(imResCacheModelLIZ);
        IMLog.i("ImResCacheManager-im-media", StringBuilderCache.release(sb));
        if (imResCacheModelLIZ != null) {
            if (!imResCacheModelLIZ.isValid()) {
                return null;
            }
            return imResCacheModelLIZ;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getResCacheFromDB with sendRaw value is ");
        sb2.append(bool);
        sb2.append(" md5 ");
        sb2.append(strLIZIZ);
        IMLog.i("ImResCacheManager-im-media", StringBuilderCache.release(sb2));
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            ImResCacheModel imResCacheModelLIZLLL = C1729970v0i.LIZLLL(i, strLIZIZ);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getResCacheFromDB result = ");
            sb3.append(imResCacheModelLIZLLL);
            IMLog.i("ImResCacheManager-im-media", StringBuilderCache.release(sb3));
            LIZLLL(strLIZIZ, imResCacheModelLIZLLL, i);
            return imResCacheModelLIZLLL;
        }
        IMLog.i("ImResCacheManager-im-media", "getResCacheFromDB with sendRaw is null");
        return null;
    }

    public static void LIZLLL(String str, ImResCacheModel imResCacheModel, int i) {
        Boolean boolValueOf;
        if (str == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (imResCacheModel == null) {
            LIZ.put(strRelease, new ImResCacheModel());
        } else {
            LIZ.put(strRelease, imResCacheModel);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("saveDataToCache ");
        sb2.append(strRelease);
        sb2.append(" imResCacheModel ");
        if (imResCacheModel != null) {
            boolValueOf = Boolean.valueOf(imResCacheModel.isValid());
        } else {
            boolValueOf = null;
        }
        sb2.append(boolValueOf);
        IMLog.i("ImResCacheManager-im-media", StringBuilderCache.release(sb2));
    }

    public static void LJ(int i, UrlModel urlModel, Boolean bool, String str) {
        if (str != null && str.length() > 0) {
            ImTask.callInBackground("ImResCacheManager_saveToDBWithType", new ACallableS0S1201000_12(i, urlModel, bool, str, 2));
        }
    }
}
