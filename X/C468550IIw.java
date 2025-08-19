package X;

import android.os.StatFs;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0IIw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468550IIw {
    public static long LIZ(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104015, statFs)) {
            return statFs.getBlockCountLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104015, statFs, objArr)) {
            return statFs.getBlockCountLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(-1810768700);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long blockCountLong = statFs.getBlockCountLong();
        heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, Long.valueOf(blockCountLong), extraInfo, true);
        return blockCountLong;
    }

    public static void LIZIZ(C0XE4 context) {
        Long lValueOf;
        long j;
        long availableInternalStorageSize;
        long blockSizeLong;
        String parent;
        Long lValueOf2;
        String parent2;
        Intrinsics.checkNotNullParameter(context, "context");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        Long lValueOf3 = null;
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null && (parent2 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getParent()) != null) {
            lValueOf = Long.valueOf(LIZJ(parent2));
        } else {
            lValueOf = null;
        }
        long jLJIIJ = DeviceInfo.LJIIJ(new File(context.getPackageCodePath()).getParentFile());
        if (lValueOf != null && lValueOf.longValue() != 0) {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null && (parent = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getParent()) != null && (lValueOf2 = Long.valueOf(LIZJ(parent))) != null) {
                lValueOf3 = Long.valueOf(lValueOf.longValue() + lValueOf2.longValue());
                if (lValueOf3 != null) {
                    lValueOf3 = Long.valueOf(lValueOf3.longValue() + (jLJIIJ / 1024));
                }
            }
            availableInternalStorageSize = DeviceInfo.getAvailableInternalStorageSize() / 1024;
            try {
                StatFs statFs = new StatFs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath());
                blockSizeLong = statFs.getBlockSizeLong() * LIZ(statFs);
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.dis15", "gtotsto2si", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                blockSizeLong = -1;
            }
            j = blockSizeLong / 1024;
        } else {
            C468520IIt c468520IItLJIILJJIL = DeviceInfo.LJIILJJIL(context);
            lValueOf3 = Long.valueOf((c468520IItLJIILJJIL.LJ / 1024) + (jLJIIJ / 1024));
            j = c468520IItLJIILJJIL.LIZLLL / 1024;
            availableInternalStorageSize = c468520IItLJIILJJIL.LIZJ / 1024;
        }
        C468560IIx.LIZIZ = availableInternalStorageSize;
        C468560IIx.LIZLLL = j;
        Intrinsics.checkNotNull(lValueOf3);
        C468560IIx.LIZJ = lValueOf3.longValue();
    }

    public static long LIZJ(String str) throws IOException {
        BufferedReader bufferedReader;
        List listEmptyList;
        String[] strArr;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            Runtime runtime = Runtime.getRuntime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("du -d 0 ");
            sb.append(str);
            bufferedReader = new BufferedReader(new InputStreamReader(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb)).getInputStream()));
            try {
                String line = bufferedReader.readLine();
                Intrinsics.checkNotNull(line);
                if (line != null) {
                    List<String> listSplit = new Regex("\t").split(line, 0);
                    if (!listSplit.isEmpty()) {
                        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                        while (listIterator.hasPrevious()) {
                            if (listIterator.previous().length() != 0) {
                                listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                                break;
                            }
                        }
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        strArr = (String[]) listEmptyList.toArray(new String[0]);
                        if (strArr.length == 2 && str.equals(strArr[1])) {
                            j = Long.parseLong(strArr[0]);
                        }
                    } else {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        strArr = (String[]) listEmptyList.toArray(new String[0]);
                        if (strArr.length == 2) {
                            j = Long.parseLong(strArr[0]);
                        }
                    }
                }
                bufferedReader.close();
                try {
                    bufferedReader.close();
                    return j;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.dis15", "gori1si", "java/io/IOException", ProfileManager.VERSION);
                    return j;
                }
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.dis15", "gori1si", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        Intrinsics.checkNotNull(bufferedReader);
                        bufferedReader.close();
                        return j;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.dis15", "gori1si", "java/io/IOException", ProfileManager.VERSION);
                        return j;
                    }
                } catch (Throwable th2) {
                    try {
                        Intrinsics.checkNotNull(bufferedReader);
                        bufferedReader.close();
                        throw th2;
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ut.dis15", "gori1si", "java/io/IOException", ProfileManager.VERSION);
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
    }
}
