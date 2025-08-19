package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.cache.evaluator.CacheEvaluator;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedDownloadPhotoCnt;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedDownloadRelatedImageConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheDeleteFailureConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheDeleteUsedAidConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnreadFixRequestId;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedListRestoreService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.util.FeedListRestoreInfoLoader;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.util.FeedRestoreManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iHN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1240580iHN {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJII() {
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
        if (absolutePath == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        sb.append(File.separator);
        sb.append("feedrestorelist");
        String strRelease = StringBuilderCache.release(sb);
        File file = new File(strRelease);
        if (!file.exists()) {
            file.mkdir();
        }
        return strRelease;
    }

    public static List LIZJ() {
        List<String> list = CollectionsKt___CollectionsKt.toList(FeedListRestoreInfoLoader.LIZIZ());
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
        if (absolutePath == null) {
            return list;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        sb.append(File.separator);
        sb.append("feedrestorelist");
        String strRelease = StringBuilderCache.release(sb);
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (String str : list) {
                if (str.length() > 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(File.separator);
                    sb2.append(str);
                    sb2.append(".pb");
                    File file = new File(StringBuilderCache.release(sb2));
                    if (!file.isFile() || !file.exists()) {
                        arrayList.add(str);
                    }
                }
            }
        }
        return arrayList;
    }

    public static List LIZLLL() {
        ArrayList arrayList = new ArrayList();
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
        if (absolutePath == null) {
            return arrayList;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        sb.append(File.separator);
        sb.append("feedrestorelist");
        String strRelease = StringBuilderCache.release(sb);
        List<String> list = CollectionsKt___CollectionsKt.toList(FeedListRestoreInfoLoader.LIZIZ());
        if (list != null) {
            for (String str : list) {
                if (str.length() > 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(File.separator);
                    sb2.append(str);
                    sb2.append(".pb");
                    File file = new File(StringBuilderCache.release(sb2));
                    if (file.isFile() && file.exists()) {
                        arrayList.add(str);
                    }
                }
            }
        }
        return arrayList;
    }

    public static Aweme LJ() {
        List listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLIZLLL).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str = (String) next;
            if (str.length() > 0 && !FeedListRestoreInfoLoader.LIZJ(str)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        Aweme awemeLJFF = null;
        String str2 = null;
        int i = 0;
        while (it2.hasNext()) {
            String str3 = (String) it2.next();
            int iLIZIZ = CacheEvaluator.LIZ.LIZIZ(str3, "local");
            if (iLIZIZ > i) {
                str2 = str3;
                i = iLIZIZ;
            }
        }
        if (str2 != null && ((str2.length() <= 0 || ((awemeLJFF = LJFF(str2)) == null && str2 != null)) && str2.length() > 0)) {
            FeedListRestoreInfoLoader.LIZLLL(str2);
            FeedRestoreManager.h = false;
        }
        return awemeLJFF;
    }

    public static boolean LJIIIIZZ() {
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
        if (absolutePath == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        sb.append(File.separator);
        sb.append("feedrestorelist");
        String strRelease = StringBuilderCache.release(sb);
        ConcurrentHashSet concurrentHashSetLIZIZ = FeedListRestoreInfoLoader.LIZIZ();
        ArrayList arrayList = new ArrayList();
        Iterator it = concurrentHashSetLIZIZ.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str = (String) next;
            Intrinsics.checkNotNull(str);
            if (str.length() > 0 && !FeedListRestoreInfoLoader.LIZJ(str)) {
                arrayList.add(next);
            }
        }
        List<String> list = CollectionsKt___CollectionsKt.toList(arrayList);
        if (list != null) {
            for (String str2 : list) {
                if (str2.length() > 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(File.separator);
                    sb2.append(str2);
                    sb2.append(".pb");
                    File file = new File(StringBuilderCache.release(sb2));
                    if (file.isFile() && file.exists()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void LIZIZ(String aid) {
        String absolutePath;
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (aid.length() == 0 || (absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath()) == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        String str = File.separator;
        sb.append(str);
        sb.append("feedrestorelist");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(str);
        sb2.append(aid);
        sb2.append(".pb");
        FilesKt__UtilsKt.deleteRecursively(new File(StringBuilderCache.release(sb2)));
    }

    public static Aweme LJFF(String aid) {
        FileInputStream fileInputStream;
        Intrinsics.checkNotNullParameter(aid, "aid");
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
        if (absolutePath == null) {
            return null;
        }
        new StringBuilder();
        String str = File.separator;
        String strC = O.C(absolutePath, str, "feedrestorelist");
        if (aid.length() > 0) {
            new StringBuilder();
            try {
                fileInputStream = new FileInputStream(new File(O.C(strC, str, aid, ".pb")));
                try {
                    Aweme awemeDecode = Aweme.ADAPTER.decode(fileInputStream);
                    if (awemeDecode == null) {
                        return null;
                    }
                    return awemeDecode;
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.res3.uti.FeedListRestoreLoader", "getRestoreFeedAweme$common_feed_release", "java/lang/Throwable", ProfileManager.VERSION);
                        if (UnconsumedFeedCacheDeleteUsedAidConfig.LIZ()) {
                            FeedListRestoreInfoLoader.LIZLLL(aid);
                            FeedRestoreManager.h = false;
                        }
                        CrashlyticsWrapper.logException(th);
                        return null;
                    } finally {
                        FileUtils.LIZIZ(fileInputStream);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
        }
        return null;
    }

    public static FeedItemList LJI(List aidList) {
        LogPbBean logPbBean;
        Object next;
        FileInputStream fileInputStream;
        Intrinsics.checkNotNullParameter(aidList, "aidList");
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
        String requestId = null;
        if (absolutePath == null) {
            return null;
        }
        new StringBuilder();
        String strC = O.C(absolutePath, File.separator, "feedrestorelist");
        ArrayList arrayList = new ArrayList();
        Iterator it = aidList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.length() > 0) {
                if (UnconsumedFeedCacheDeleteUsedAidConfig.LIZ()) {
                    FeedListRestoreInfoLoader.LIZLLL(str);
                    FeedRestoreManager.h = false;
                }
                new StringBuilder();
                try {
                    fileInputStream = new FileInputStream(new File(O.C(strC, File.separator, str, ".pb")));
                    try {
                        Aweme awemeDecode = Aweme.ADAPTER.decode(fileInputStream);
                        if (awemeDecode != null) {
                            arrayList.add(awemeDecode);
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.res3.uti.FeedListRestoreLoader", "getRestoreFeedList$common_feed_release", "java/lang/Throwable", ProfileManager.VERSION);
                            if (UnconsumedFeedCacheDeleteUsedAidConfig.LIZ()) {
                                FeedListRestoreInfoLoader.LIZLLL(str);
                                FeedRestoreManager.h = false;
                            }
                            if (((Boolean) UnconsumedFeedCacheDeleteFailureConfig.LIZ.getValue()).booleanValue()) {
                                RecommendFeedListRestoreService.LJIIIZ().LJII(str);
                            }
                            CrashlyticsWrapper.logException(th);
                        } finally {
                            FileUtils.LIZIZ(fileInputStream);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = null;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        FeedItemList feedItemList = new FeedItemList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        feedItemList.setItems(arrayList2);
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (aweme != null) {
            logPbBean = aweme.logPb;
        } else {
            logPbBean = null;
        }
        feedItemList.setLogPb(logPbBean);
        feedItemList.setHasMore(1);
        if (((Boolean) UnreadFixRequestId.LIZ.getValue()).booleanValue()) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    String requestId2 = ((Aweme) next).getRequestId();
                    Intrinsics.checkNotNullExpressionValue(requestId2, "getRequestId(...)");
                    if (requestId2.length() > 0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Aweme aweme2 = (Aweme) next;
            if (aweme2 != null) {
                requestId = aweme2.getRequestId();
            }
            feedItemList.setRequestId(requestId);
        }
        feedItemList.setRefreshClear(1);
        return feedItemList;
    }

    public static boolean LIZ(Aweme aweme, String folderPath) throws IOException {
        FileOutputStream fileOutputStream;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(folderPath, "folderPath");
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        if (aid.length() == 0) {
            return false;
        }
        new StringBuilder();
        File file = new File(O.C(folderPath, File.separator, aid, ".pb"));
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.res3.uti.FeedListRestoreLoader", "cfi", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                Aweme.ADAPTER.encode((OutputStream) fileOutputStream, (FileOutputStream) aweme);
                return true;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.res3.uti.FeedListRestoreLoader", "cacheRestoreFeedPb$common_feed_release", "java/lang/Throwable", ProfileManager.VERSION);
                    return false;
                } finally {
                    FileUtils.LIZIZ(fileOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
    }

    public static void LJIIIZ(int i, long j, List preloadFeedList) {
        UrlModel avatarThumb;
        Intrinsics.checkNotNullParameter(preloadFeedList, "preloadFeedList");
        if (preloadFeedList.isEmpty()) {
            return;
        }
        Iterator it = preloadFeedList.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            if (1 <= i && i < i2) {
                return;
            }
            if (j > 0) {
                C13S7.LJIIJ(j, aweme);
            }
            if (C21629519e6.LJJJIL(aweme) && RestoreChooseFirstFeedDownloadPhotoCnt.LIZ()) {
                RestoreChooseFirstFeedDownloadPhotoCnt.LIZIZ(aweme, "feedRestore");
            }
            UrlModel coverThumb = null;
            if (RestoreChooseFirstFeedDownloadRelatedImageConfig.LIZ(1)) {
                User author = aweme.getAuthor();
                if (author != null) {
                    avatarThumb = author.getAvatarThumb();
                } else {
                    avatarThumb = null;
                }
                C1665180tKD.LIZIZ(avatarThumb, "avatar");
            }
            if (RestoreChooseFirstFeedDownloadRelatedImageConfig.LIZ(2)) {
                Music music = aweme.getMusic();
                if (music != null) {
                    coverThumb = music.getCoverThumb();
                }
                C1665180tKD.LIZIZ(coverThumb, "music");
            }
            if (RestoreChooseFirstFeedDownloadRelatedImageConfig.LIZ(4)) {
                C20076213a9.LIZ(aweme);
            }
            if (RestoreChooseFirstFeedDownloadRelatedImageConfig.LIZ(8)) {
                C1665180tKD.LIZ(aweme);
            }
            i2++;
        }
    }
}
