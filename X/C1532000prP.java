package X;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0prP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532000prP {
    public static final Map<String, Object> LIZ = new LinkedHashMap();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final Map<String, C526370Kds> LIZJ = new ConcurrentHashMap();

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gecko_build_in");
        sb.append(File.separator);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String LJIIJ(String str) {
        String string = new Uri.Builder().scheme("asset").authority("").path(str).build().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "Uri.Builder().scheme(\"as…(path).build().toString()");
        return string;
    }

    public static String LJIIJJI(String str) {
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "@", false, 2, (Object) null)) {
            String string = Uri.fromFile(new File(str)).toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "Uri.fromFile(File(path)).toString()");
            return string;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file:///");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static Long LJII(File file) {
        File[] fileArrListFiles = file.listFiles();
        Long l = null;
        if (fileArrListFiles != null) {
            boolean z = true;
            if (fileArrListFiles.length <= 1) {
                z = false;
            }
            Long lValueOf = null;
            Long lValueOf2 = null;
            for (File it : fileArrListFiles) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (it.isDirectory()) {
                    String name = it.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "it.name");
                    if (!StringsKt__StringsJVMKt.endsWith$default(name, "--pending-delete", false, 2, null)) {
                        String name2 = it.getName();
                        Intrinsics.checkExpressionValueIsNotNull(name2, "it.name");
                        if (!StringsKt__StringsJVMKt.endsWith$default(name2, "--updating", false, 2, null) && (lValueOf2 == null || lValueOf2.longValue() < it.lastModified())) {
                            lValueOf2 = Long.valueOf(it.lastModified());
                            String name3 = it.getName();
                            Intrinsics.checkExpressionValueIsNotNull(name3, "it.name");
                            lValueOf = Long.valueOf(Long.parseLong(name3));
                        }
                    }
                }
            }
            l = lValueOf;
            if (z) {
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "channelDir.absolutePath");
                LIZJ(l, absolutePath);
            }
        }
        return l;
    }

    public static boolean LJFF(Context context, String str) {
        String str2 = File.separator;
        Intrinsics.checkExpressionValueIsNotNull(str2, "File.separator");
        boolean z = false;
        if (StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null)) {
            if (str != null) {
                str = str.substring(1);
                Intrinsics.checkExpressionValueIsNotNull(str, "(this as java.lang.String).substring(startIndex)");
            } else {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
        }
        try {
            CloseableKt.closeFinally(context.getAssets().open(str), null);
            z = true;
            return true;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.gec5.GeckoBuildInManager", "fileExistInAssets", "java/io/IOException", ProfileManager.VERSION);
            return z;
        }
    }

    public static Object LJIIIIZZ(String str, String str2) {
        Object obj;
        Map<String, Object> map = LIZ;
        synchronized (map) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            obj = ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
            if (obj == null) {
                obj = new Object();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(str2);
                map.put(StringBuilderCache.release(sb2), obj);
            }
        }
        return obj;
    }

    public static void LIZJ(Long l, String str) {
        String strValueOf = String.valueOf(l);
        File[] fileArrListFiles = new File(str).listFiles(new FileFilter() { // from class: X.0prQ
            @Override // java.io.FileFilter
            public final boolean accept(File pathname) {
                Intrinsics.checkExpressionValueIsNotNull(pathname, "pathname");
                return pathname.isDirectory();
            }
        });
        if (fileArrListFiles != null) {
            boolean z = false;
            for (File it : fileArrListFiles) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (!Intrinsics.areEqual(it.getName(), strValueOf)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("delete buildin file: ");
                    sb.append(it.getAbsolutePath());
                    GeckoLogger.LIZ(StringBuilderCache.release(sb));
                    C1557550qWc.LIZJ(it);
                    z = true;
                }
            }
            if (z) {
                C1557550qWc.LIZIZ();
            }
        }
    }

    public static String LIZIZ(Context context, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context));
        String str3 = File.separator;
        sb.append(str3);
        sb.append("gecko_build_in");
        sb.append(str3);
        sb.append(str);
        sb.append(str3);
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static boolean LJ(Context context, String str, String str2) {
        Object objCreateFailure;
        try {
            objCreateFailure = context.getAssets().list(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gec5.GeckoBuildInManager", "dirExistInAssets", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Object[] objArr = (Object[]) objCreateFailure;
        if (objArr != null && ArraysKt___ArraysKt.contains((String[]) objArr, str2)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a2 A[Catch: all -> 0x01b4, TryCatch #1 {all -> 0x01b4, blocks: (B:3:0x000b, B:5:0x002e, B:7:0x004d, B:21:0x009c, B:23:0x00a2, B:25:0x00d5, B:27:0x00e4, B:30:0x00ec, B:32:0x00f2, B:34:0x013a, B:35:0x013d, B:37:0x017b, B:38:0x01a8, B:40:0x01ae, B:20:0x0092), top: B:47:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d5 A[Catch: all -> 0x01b4, TryCatch #1 {all -> 0x01b4, blocks: (B:3:0x000b, B:5:0x002e, B:7:0x004d, B:21:0x009c, B:23:0x00a2, B:25:0x00d5, B:27:0x00e4, B:30:0x00ec, B:32:0x00f2, B:34:0x013a, B:35:0x013d, B:37:0x017b, B:38:0x01a8, B:40:0x01ae, B:20:0x0092), top: B:47:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZLLL(android.content.Context r13, java.lang.String r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1532000prP.LIZLLL(android.content.Context, java.lang.String, java.lang.String):kotlin.Pair");
    }

    public static boolean LJIIIZ(Context context, String str, String str2, boolean z) {
        String str3;
        if (LIZIZ.get()) {
            return false;
        }
        File file = new File(LIZIZ(context, str, str2));
        if (!file.exists()) {
            return false;
        }
        Map<String, C526370Kds> map = LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
        C526370Kds c526370Kds = (C526370Kds) concurrentHashMap.get(StringBuilderCache.release(sb));
        if (c526370Kds != null) {
            str3 = c526370Kds.LIZ;
        } else {
            str3 = null;
        }
        if (Intrinsics.areEqual(str3, "deleted_path")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("build-in channel is offline return,accessKey:");
            sb2.append(str);
            sb2.append(",channel:");
            sb2.append(str2);
            GeckoLogger.LIZ(StringBuilderCache.release(sb2));
            if (z) {
                C1560420qbF.LIZJ(file);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("build-in offline channel is deleted,accessKey:");
                sb3.append(str);
                sb3.append(",channel:");
                sb3.append(str2);
                GeckoLogger.LIZ(StringBuilderCache.release(sb3));
            }
            return true;
        }
        Long lLJII = LJII(file);
        if (lLJII != null) {
            lLJII.longValue();
            if (!LJ(context, LIZ(str), str2)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("build-in channel is offline check,accessKey:");
                sb4.append(str);
                sb4.append(",channel:");
                sb4.append(str2);
                GeckoLogger.LIZ(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(str);
                sb5.append(str2);
                String strRelease = StringBuilderCache.release(sb5);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("build-in channel is offline in current App version,accessKey:");
                sb6.append(str);
                sb6.append(",channel:");
                sb6.append(str2);
                concurrentHashMap.put(strRelease, new C526370Kds("deleted_path", null, StringBuilderCache.release(sb6)));
                if (z) {
                    C1560420qbF.LIZJ(file);
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("build-in offline channel is deleted,accessKey:");
                    sb7.append(str);
                    sb7.append(",channel:");
                    sb7.append(str2);
                    sb7.append(",storage dir:");
                    sb7.append(file);
                    GeckoLogger.LIZ(StringBuilderCache.release(sb7));
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0353  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C526370Kds LJI(android.content.Context r12, java.lang.String r13, java.lang.String r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 1076
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1532000prP.LJI(android.content.Context, java.lang.String, java.lang.String, java.lang.String):X.0Kds");
    }
}
