package com.bytedance.android.ec.hybrid.list.entity;

import X.C5643021u;
import X.C589500MxV;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes7.dex */
public final class ECHybridItemDataShrinkHelper {
    public static final Companion LIZLLL = new Companion();
    public static final Lazy<ECHybridItemDataShrinkConfig> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(83));
    public static final long LJFF = System.currentTimeMillis();
    public static final Keva LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ec_hybrid_item_data_repo_generate_timestamp", 0);
    public static volatile boolean LJII;
    public final C589500MxV LIZ;
    public final Lazy LIZIZ;
    public volatile Keva LIZJ;

    public static final class Companion {
        public static void LIZ() {
            C5643021u.LIZIZ(AFLambdaS311S0000000_14.get$arr$(82));
        }

        public static ECHybridItemDataShrinkConfig LIZJ() {
            return ECHybridItemDataShrinkHelper.LJ.getValue();
        }

        public static boolean LIZLLL(String filedName) {
            Map<String, C589500MxV> strategyMap;
            Intrinsics.checkNotNullParameter(filedName, "filedName");
            Map<String, String> lookupMap = LIZJ().getLookupMap();
            if (lookupMap != null && !lookupMap.isEmpty() && (strategyMap = LIZJ().getStrategyMap()) != null && !strategyMap.isEmpty() && ArraysKt___ArraysKt.contains(LIZJ().getFiledNames(), filedName)) {
                return true;
            }
            return false;
        }

        public static void LIZIZ(final Set set, Function2 function2) {
            Object objCreateFailure;
            try {
                if (!set.isEmpty()) {
                    Context applicationContext = HybridAppInfoService.INSTANCE.getApplicationContext();
                    if (applicationContext == null) {
                        function2.invoke("NULL", Boolean.FALSE);
                    } else {
                        String repoPath = LIZJ().getRepoPath();
                        String separator = File.separator;
                        Intrinsics.checkNotNullExpressionValue(separator, "separator");
                        String strReplace$default = StringsKt__StringsJVMKt.replace$default(repoPath, "#FILE_SEPARATOR#", separator, false, 4, (Object) null);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath());
                        sb.append(strReplace$default);
                        File[] fileArrListFiles = new File(StringBuilderCache.release(sb)).listFiles(new FilenameFilter() { // from class: X.0H8Y
                            @Override // java.io.FilenameFilter
                            public final boolean accept(File file, String str) {
                                return set.contains(str);
                            }
                        });
                        if (fileArrListFiles != null) {
                            for (File file : fileArrListFiles) {
                                if (file.exists()) {
                                    String name = file.getName();
                                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                    Intrinsics.checkNotNull(file);
                                    function2.invoke(name, Boolean.valueOf(FilesKt__UtilsKt.deleteRecursively(file)));
                                } else {
                                    String name2 = file.getName();
                                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                                    function2.invoke(name2, Boolean.TRUE);
                                }
                            }
                        } else {
                            function2.invoke("NULL", Boolean.FALSE);
                        }
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.ent1.ECHybridItemDataShrinkHelper$Companion", "deleteRepoFile", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                function2.invoke("NULL", Boolean.FALSE);
            }
        }
    }

    public ECHybridItemDataShrinkHelper(String str, C589500MxV c589500MxV) {
        this.LIZ = c589500MxV;
        LJI.storeLong(str, System.currentTimeMillis());
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(84));
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(str, 0);
    }

    public final List<Pair<Integer, Integer>> LIZ(Pair<Integer, Integer> current, Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(current, "current");
        if (pair != null && this.LIZ.LJI()) {
            ArrayList arrayList = new ArrayList();
            int iMin = Math.min(current.getFirst().intValue(), current.getSecond().intValue());
            int iMax = Math.max(current.getFirst().intValue(), current.getSecond().intValue());
            int iMin2 = Math.min(pair.getFirst().intValue(), pair.getSecond().intValue());
            int iMax2 = Math.max(pair.getFirst().intValue(), pair.getSecond().intValue());
            int iMax3 = Math.max(iMin, iMin2);
            int iMin3 = Math.min(iMax, iMax2);
            if (iMax3 > iMin3) {
                arrayList.add(new Pair(Integer.valueOf(iMin), Integer.valueOf(iMax)));
                return arrayList;
            }
            if (iMin < iMax3) {
                arrayList.add(new Pair(Integer.valueOf(iMin), Integer.valueOf(iMax3 - 1)));
            }
            if (iMax > iMin3) {
                arrayList.add(new Pair(Integer.valueOf(iMin3 + 1), Integer.valueOf(iMax)));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(current);
    }
}
