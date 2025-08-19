package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1A3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177331A3c {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(File file) throws Throwable {
        BufferedReader bufferedReader;
        Intrinsics.checkNotNullParameter(file, "file");
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            bufferedReader = bufferedReader2;
        }
        try {
            StringBuilder sb = new StringBuilder();
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                sb.append(line);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            try {
                bufferedReader.close();
                return string;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.em.ut.fil8", "reafitstr", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return string;
            }
        } catch (Exception e3) {
            e = e3;
            bufferedReader2 = bufferedReader;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.fil8", "reafitstr", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                    return "";
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.em.ut.fil8", "reafitstr", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    return "";
                }
            }
            return "";
        } catch (Throwable th2) {
            th = th2;
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                    throw th;
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.em.ut.fil8", "reafitstr", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                    throw th;
                }
            }
            throw th;
        }
    }

    @JvmStatic
    public static final synchronized List LIZJ(Class clazz, String fileName) {
        File fileStreamPath;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        fileStreamPath = PlatformAbility.LIZIZ.getApplication().getApplicationContext().getFileStreamPath(fileName);
        Intrinsics.checkNotNull(fileStreamPath);
        return LIZIZ(fileStreamPath, clazz);
    }

    @JvmStatic
    public static final synchronized <T extends Serializable> boolean LJ(String fileName, List<? extends T> list) {
        File fileStreamPath;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        fileStreamPath = PlatformAbility.LIZIZ.getApplication().getApplicationContext().getFileStreamPath(fileName);
        Intrinsics.checkNotNull(fileStreamPath);
        return LIZLLL(fileStreamPath, list);
    }

    @JvmStatic
    public static final synchronized <T extends Serializable> List<T> LIZIZ(File file, Class<T> clazz) {
        ArrayList arrayList;
        BufferedReader bufferedReader;
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        arrayList = new ArrayList();
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
            } catch (Throwable th) {
                th = th;
                bufferedReader = bufferedReader2;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                arrayList.add(C1742360vKh.LIZ(clazz, line));
            }
            try {
                bufferedReader.close();
            } catch (Exception e2) {
                e = e2;
                str = "c.s.a.u.aw.em.ut.fil8";
                str2 = "reaser3li";
                str3 = "java/lang/Exception";
                str4 = ProfileManager.VERSION;
                CatcherTrace.reportThrowable(e, str, str2, str3, str4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return arrayList;
            }
        } catch (Exception e3) {
            e = e3;
            bufferedReader2 = bufferedReader;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ut.fil8", "reaser3li", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            InterfaceC1750510vXq logger = PlatformAbility.LIZIZ.getLogger();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FileRWerHelper readSerializableList cause exception: ");
            sb.append(e.getMessage());
            logger.log(StringBuilderCache.release(sb));
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (Exception e4) {
                    e = e4;
                    str = "c.s.a.u.aw.em.ut.fil8";
                    str2 = "reaser3li";
                    str3 = "java/lang/Exception";
                    str4 = ProfileManager.VERSION;
                    CatcherTrace.reportThrowable(e, str, str2, str3, str4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return arrayList;
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.em.ut.fil8", "reaser3li", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                }
            }
            throw th;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b A[Catch: all -> 0x0083, Exception -> 0x0086, TRY_LEAVE, TryCatch #10 {Exception -> 0x0086, all -> 0x0083, blocks: (B:26:0x0054, B:28:0x005b), top: B:68:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final synchronized <T extends java.io.Serializable> boolean LIZLLL(java.io.File r8, java.util.List<? extends T> r9) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2177331A3c.LIZLLL(java.io.File, java.util.List):boolean");
    }
}
