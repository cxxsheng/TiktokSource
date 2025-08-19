package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.iesgurd.IESGurdKit;
import com.bytedance.iesgurd.meta.ChannelMeta;
import com.bytedance.iesgurd.meta.PrepareMetaManager;
import com.bytedance.iesgurd.statistic.model.CleanStrategy;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qWK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557370qWK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2) {
        try {
            GeckoUpdateListener.GeckoParams geckoParams = new GeckoUpdateListener.GeckoParams(str, str2, 0L);
            Iterator it = ((CopyOnWriteArraySet) C1531890prE.LIZ).iterator();
            while (it.hasNext()) {
                ((GeckoUpdateListener) it.next()).onCleanRes(geckoParams);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.iesgurd.cle.CleanManager", "callbackWhenClean", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GeckoUpdateListener onCleanRes exception: ");
            sb.append(th.getMessage());
            sb.append('-');
            sb.append(th.getStackTrace());
            GeckoLogger.LJFF(StringBuilderCache.release(sb));
        }
        C1530980ppl c1530980ppl = new C1530980ppl(str, str2);
        Iterator it2 = ((ConcurrentHashMap) IESGurdKit.LIZ).entrySet().iterator();
        while (it2.hasNext()) {
            ((InterfaceC1557390qWM) ((Map.Entry) it2.next()).getValue()).LIZIZ(c1530980ppl);
        }
    }

    public static void LIZIZ(String str, String str2) {
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        String str3 = geckoGlobalManagerInst.getAccessKeyDirs().get(str);
        if (str3 != null && str3.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str3);
            sb.append('/');
            sb.append(str);
            sb.append('/');
            sb.append(str2);
            File file = new File(StringBuilderCache.release(sb));
            File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: X.0qWL
                @Override // java.io.FileFilter
                public final boolean accept(File f) {
                    Intrinsics.checkExpressionValueIsNotNull(f, "f");
                    return f.isDirectory();
                }
            });
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                C1560420qbF.LIZJ(file);
            }
        }
    }

    public static void LIZLLL(Long l, String str) {
        ChannelMeta channelMetaLIZJ;
        Long id;
        File file = new File(str);
        File[] fileArrListFiles = file.listFiles();
        int i = 0;
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (File pathname : fileArrListFiles) {
                Intrinsics.checkExpressionValueIsNotNull(pathname, "pathname");
                if (pathname.isDirectory()) {
                    arrayList.add(pathname);
                }
            }
            if (arrayList.isEmpty() || !C1557400qWN.LJ(str)) {
                return;
            }
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() >= 2) {
                String str2 = (String) listSplit$default.get(listSplit$default.size() - 2);
                String str3 = (String) listSplit$default.get(listSplit$default.size() - 1);
                String strValueOf = String.valueOf(l);
                if (l == null && (channelMetaLIZJ = C1560340qb7.LIZJ(str2, str3)) != null && (id = channelMetaLIZJ.getId()) != null) {
                    strValueOf = String.valueOf(id.longValue());
                }
                Iterator it = arrayList.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    File file2 = (File) it.next();
                    String verName = file2.getName();
                    Intrinsics.checkExpressionValueIsNotNull(verName, "verName");
                    if (StringsKt__StringsJVMKt.endsWith$default(verName, "--updating", false, 2, null)) {
                        if (!C1560060qaf.LIZIZ(str2, str3)) {
                            C1557550qWc.LIZJ(file2);
                            i2++;
                        }
                    } else if (!Intrinsics.areEqual(verName, strValueOf)) {
                        C1557550qWc.LIZJ(file2);
                        i2++;
                    }
                }
                i = i2;
            }
            C1557400qWN.LJFF(str);
            if (i > 0) {
                C1557550qWc.LIZIZ();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("channel version delete: ");
            sb.append(str);
            sb.append(", newVersion: ");
            sb.append(l);
            sb.append(", deleteCount: ");
            sb.append(i);
            GeckoLogger.LIZ(StringBuilderCache.release(sb));
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static void LIZJ(String str, String str2, long j, CleanStrategy cleanStrategy, int i) {
        File file;
        ChannelMeta channelMeta;
        Long id;
        int i2;
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        String str3 = geckoGlobalManagerInst.getAccessKeyDirs().get(str);
        if (str3 != null) {
            Long lValueOf = Long.valueOf(j);
            if (j == 0) {
                ChannelMeta channelMetaLIZJ = C1560340qb7.LIZJ(str, str2);
                if (channelMetaLIZJ != null) {
                    lValueOf = channelMetaLIZJ.getId();
                } else {
                    lValueOf = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str3);
                sb.append('/');
                sb.append(str);
                sb.append('/');
                sb.append(str2);
                file = new File(StringBuilderCache.release(sb));
                PrepareMetaManager.LIZJ(null, str, str2);
                C1560340qb7.LJFF(str, str2);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) C1560330qb6.LIZ).get(str);
                if (concurrentHashMap != null) {
                    concurrentHashMap.remove(str2);
                    ((ConcurrentHashMap) C1560330qb6.LIZJ).put(str, Boolean.TRUE);
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str3);
                sb2.append('/');
                sb2.append(str);
                sb2.append('/');
                sb2.append(str2);
                sb2.append('/');
                sb2.append(j);
                file = new File(StringBuilderCache.release(sb2));
                PrepareMetaManager.LIZJ(Long.valueOf(j), str, str2);
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) C1560340qb7.LIZJ;
                ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) concurrentHashMap2.get(str);
                if (concurrentHashMap3 != null && (channelMeta = (ChannelMeta) concurrentHashMap3.get(str2)) != null && (id = channelMeta.getId()) != null && id.longValue() == j) {
                    ConcurrentHashMap concurrentHashMap4 = (ConcurrentHashMap) concurrentHashMap2.get(str);
                    if (concurrentHashMap4 != null) {
                        concurrentHashMap4.remove(str2);
                    }
                    Keva keva = C1560340qb7.LIZ;
                    if (keva == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("repo");
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str);
                    sb3.append('@');
                    sb3.append(str2);
                    keva.erase(StringBuilderCache.release(sb3));
                }
            }
            if (!file.exists()) {
                return;
            }
            if (C1557550qWc.LIZJ(file)) {
                if (lValueOf != null) {
                    lValueOf.longValue();
                    LIZ(str, str2);
                }
                i2 = CameraPositionSearchWaitTime.DEFAULT;
            } else {
                i2 = 201;
            }
            new C1557530qWa(cleanStrategy, i, str, str2, j, i2, 192).LIZIZ();
        }
    }
}
