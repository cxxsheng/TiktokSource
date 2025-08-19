package X;

import Y.ACallableS407S0100000_20;
import Y.ACallableS60S0101000_40;
import android.content.Context;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.experiment.OfflineABConfig;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.OfflineModeCacheVideoManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineCommonFeedDataExt;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineFeedParam;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeComponentExt;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeUIExt;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.comment.OfflineCommentKeva;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.experiment.OfflineModeParamsExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.io.File;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.13s3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20187213s3 {
    public static FeedItemList LJ;
    public static WeakReference<Context> LJFF;
    public static boolean LJII;
    public static boolean LJIIIIZZ;
    public static boolean LJIIJ;
    public static int LJIIJJI;
    public static long LJIIL;
    public static int LJIILIIL;
    public static final PthreadTimer LIZ = new PthreadTimer("OfflineModeManager");
    public static final Set<TimerTask> LIZIZ = new LinkedHashSet();
    public static final PthreadTimer LIZJ = new PthreadTimer("OfflineModeManager");
    public static final PthreadTimer LIZLLL = new PthreadTimer("OfflineModeManager");
    public static final SimpleDateFormat LJI = new SimpleDateFormat("yyyy-MM-dd hh:mm", Locale.getDefault());
    public static String LJIIIZ = "";
    public static int LJIILJJIL = -1;

    /* JADX WARN: Removed duplicated region for block: B:6:0x000f A[PHI: r3
      0x000f: PHI (r3v1 com.ss.android.ugc.aweme.feed.model.FeedItemList) = (r3v0 com.ss.android.ugc.aweme.feed.model.FeedItemList), (r3v3 com.ss.android.ugc.aweme.feed.model.FeedItemList) binds: [B:3:0x0002, B:5:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.feed.model.FeedItemList LJI() {
        /*
            com.ss.android.ugc.aweme.feed.model.FeedItemList r3 = X.C20187213s3.LJ
            if (r3 != 0) goto Lf
            com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils.LJIIIIZZ()
            com.ss.android.ugc.aweme.feed.model.FeedItemList r3 = X.C0MDW.LIZJ()
            X.C20187213s3.LJ = r3
            if (r3 == 0) goto L2a
        Lf:
            java.util.List r0 = r3.getItems()
            if (r0 == 0) goto L2a
            java.util.Iterator r2 = r0.iterator()
        L19:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2a
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            r0 = 2
            r1.setOfflineType(r0)
            goto L19
        L2a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20187213s3.LJI():com.ss.android.ugc.aweme.feed.model.FeedItemList");
    }

    public static int LJII() {
        Context context;
        WeakReference<Context> weakReference = LJFF;
        if (weakReference != null) {
            context = weakReference.get();
        } else {
            context = null;
        }
        NetworkUtils.NetworkType networkTypeFast = NetworkUtils.getNetworkTypeFast(context);
        if (!networkTypeFast.isAvailable()) {
            return 4;
        }
        if (networkTypeFast == NetworkUtils.NetworkType.MOBILE_5G) {
            return 3;
        }
        if (networkTypeFast.is4GOrHigher() || !networkTypeFast.isWifi()) {
            return 2;
        }
        return 1;
    }

    public static void LIZ() {
        FeedItemList feedItemListLJI;
        List<Aweme> items;
        List<Aweme> items2;
        Integer numValueOf;
        List<Aweme> items3;
        List<Aweme> items4;
        try {
            FeedItemList feedItemList = LJ;
            Aweme aweme = null;
            if (feedItemList != null && feedItemList.getItems() != null) {
                FeedItemList feedItemList2 = LJ;
                if (feedItemList2 != null && (items4 = feedItemList2.getItems()) != null) {
                    numValueOf = Integer.valueOf(items4.size());
                } else {
                    numValueOf = null;
                }
                Intrinsics.checkNotNull(numValueOf);
                if (numValueOf.intValue() > 0) {
                    FeedItemList feedItemList3 = LJ;
                    if (feedItemList3 != null && (items3 = feedItemList3.getItems()) != null) {
                        aweme = items3.get(0);
                    }
                    C1670170tSG.LJJIFFI(aweme, LJ);
                    return;
                }
            }
            if (LJI() != null && (feedItemListLJI = LJI()) != null && feedItemListLJI.getItems() != null) {
                FeedItemList feedItemListLJI2 = LJI();
                if (feedItemListLJI2 != null) {
                    items = feedItemListLJI2.getItems();
                } else {
                    items = null;
                }
                Intrinsics.checkNotNull(items);
                if (items.size() > 0) {
                    FeedItemList feedItemListLJI3 = LJI();
                    if (feedItemListLJI3 != null && (items2 = feedItemListLJI3.getItems()) != null) {
                        aweme = items2.get(0);
                    }
                    C1670170tSG.LJJIFFI(aweme, LJI());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.off9", "alsaf2ch", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJFF(ArrayList aids) {
        FeedItemList feedItemListLJI;
        Intrinsics.checkNotNullParameter(aids, "aids");
        FeedItemList feedItemList = LJ;
        if (feedItemList != null && feedItemList.getItems() != null) {
            LJ(aids);
        } else {
            if (LJI() == null || (feedItemListLJI = LJI()) == null || feedItemListLJI.getItems() == null) {
                return;
            }
            LJ(aids);
        }
    }

    public static void LJIIIIZZ(WeakReference context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C793202wZ.LIZ) {
            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
            OfflineActiveDownloadManager.LJIIZILJ();
            OfflineActiveDownloadManager.LJIJ();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Context) context.get(), "//aweme/offline/center");
            if (Intrinsics.areEqual(OfflineReportEvent.LJJJZ, "personal_center")) {
                str = "personalPage";
            } else {
                str = "mainPage";
            }
            smartRouteBuildRoute.withParam("enter_from", str);
            smartRouteBuildRoute.open();
            return;
        }
        Task.callInBackground(new ACallableS407S0100000_20(context, 8));
    }

    public static void LIZIZ(File file) {
        File[] fileArrListFiles;
        try {
            if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                return;
            }
            if (fileArrListFiles.length == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    LIZIZ(file2);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.off9", "cle1com1pic1ca", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZLLL(boolean z) {
        long j;
        if (OfflineModeParamsExp.LIZ() != null) {
            long j2 = 60;
            j = OfflineModeParamsExp.LIZ().LIZ * j2 * j2 * 1000;
        } else {
            j = 172800000;
        }
        if (z) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Lazy lazy = OfflineKevaUtils.LIZ;
            if (jCurrentTimeMillis - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getLong("cache_time", 0L) > j) {
                OfflineReportEvent.LIZJ(2);
                LIZJ(false);
                OfflineKevaUtils.LJIL(1);
                return;
            }
            return;
        }
        Iterator<TimerTask> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        TransmitTimerTask transmitTimerTask = new TransmitTimerTask() { // from class: X.13mw
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    OfflineReportEvent.LIZJ(2);
                    C20187213s3.LIZJ(false);
                } finally {
                    StackCarrier.restore(this);
                }
            }
        };
        OfflineKevaUtils.LJIL(1);
        LIZIZ.add(transmitTimerTask);
        LIZ.schedule(transmitTimerTask, j);
    }

    public static void LJIIJJI(String checkAid) {
        FeedItemList feedItemList;
        FeedItemList feedItemListClone;
        List<Aweme> items;
        List<Aweme> items2;
        List<Aweme> items3;
        Intrinsics.checkNotNullParameter(checkAid, "checkAid");
        if (NetworkStateManager.getInstance().LIZ() && (feedItemList = LJ) != null && feedItemList.getItems() != null) {
            FeedItemList feedItemList2 = LJ;
            Aweme aweme = null;
            if (feedItemList2 != null) {
                feedItemListClone = feedItemList2.m841clone();
                if (feedItemListClone != null && (items3 = feedItemListClone.getItems()) != null) {
                    items3.clear();
                }
            } else {
                feedItemListClone = null;
            }
            FeedItemList feedItemList3 = LJ;
            if (feedItemList3 != null) {
                items = feedItemList3.getItems();
            } else {
                items = null;
            }
            Intrinsics.checkNotNull(items);
            Iterator<Aweme> it = items.iterator();
            while (true) {
                if (it.hasNext()) {
                    Aweme next = it.next();
                    String aid = next.getAid();
                    if (aid != null && aid.equals(checkAid)) {
                        if (feedItemListClone != null && (items2 = feedItemListClone.getItems()) != null) {
                            items2.add(next);
                        }
                        aweme = next;
                    }
                }
            }
            try {
                C1670170tSG.LJJIFFI(aweme, feedItemListClone);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.off9", "sinsaf2ch", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZJ(boolean z) {
        FeedItemList feedItemList;
        List<Aweme> items;
        if (OfflineModeCacheVideoManager.LIZ().LJ()) {
            OfflineReportEvent.LJFF(2);
        }
        OfflineModeCacheVideoManager.LIZ().LJIJJ();
        Task.callInBackground(new Callable() { // from class: X.02Ql
            @Override // java.util.concurrent.Callable
            public final Object call() {
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(appContextManager.getApplicationContext()), "offlineCache");
                if (file.exists() && file.isDirectory()) {
                    FilesKt__UtilsKt.deleteRecursively(file);
                }
                File file2 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(appContextManager.getApplicationContext()), "offlineCache");
                if (file2.exists() && file2.isDirectory()) {
                    FilesKt__UtilsKt.deleteRecursively(file2);
                }
                return Unit.INSTANCE;
            }
        });
        if (AnonymousClass0178.LIZ() && !z) {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(UGFileUtilsKt.getContext()), "keva/repo/offline_comment_keva");
            Lazy lazy = OfflineCommentKeva.LIZ;
            OfflineCommentKeva.LIZ(UGFileUtilsKt.getContext(), file);
            LIZIZ(new File(C2231721CGh.LJI(), "offline_comment_image"));
            Lazy lazy2 = OfflineCommentKeva.LIZIZ;
            ((Keva) lazy2.getValue()).storeString("offline_comment_cids", "");
            ((Keva) lazy2.getValue()).storeString("offline_update_aids", "");
        }
        if (C793202wZ.LIZ && (feedItemList = LJ) != null && (items = feedItemList.getItems()) != null) {
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                C1022720cbz.LIZJ((Aweme) it.next());
            }
        }
        LJ = null;
        OfflineModeCacheVideoManager.LIZ().LJIIJ(1);
        OfflineModeCacheVideoManager.LIZ().LJIILIIL();
        LJII = false;
        LJIIIIZZ = false;
        OfflineReportEvent.LJJJLZIJ = 1;
        LJIIJ = false;
    }

    public static void LJ(ArrayList arrayList) {
        Iterator<Aweme> it;
        String aid;
        Integer numValueOf;
        FeedItemList feedItemList;
        List<Aweme> items;
        Aweme aweme;
        String aid2;
        List<Aweme> items2;
        List<Aweme> items3;
        if (arrayList.size() <= 0) {
            return;
        }
        FeedItemList feedItemList2 = LJ;
        FeedItemList feedItemListClone = null;
        if (feedItemList2 != null && (items3 = feedItemList2.getItems()) != null) {
            it = items3.iterator();
        } else {
            it = null;
        }
        Intrinsics.checkNotNull(it, "null cannot be cast to non-null type kotlin.collections.MutableIterator<com.ss.android.ugc.aweme.feed.model.Aweme?>");
        Iterator itAsMutableIterator = TypeIntrinsics.asMutableIterator(it);
        int i = 0;
        int i2 = 0;
        while (itAsMutableIterator.hasNext()) {
            Aweme aweme2 = (Aweme) itAsMutableIterator.next();
            i++;
            if (aweme2 != null) {
                AwemeStatus status = aweme2.getStatus();
                if (status != null) {
                    if (!Intrinsics.areEqual(status.isPrivate, Boolean.TRUE)) {
                        if (aweme2 != null) {
                        }
                    }
                }
                aid = aweme2.getAid();
                if (aid == null) {
                }
                if (TextUtils.isEmpty(aid) && arrayList.contains(aid) && aweme2 != null && !aweme2.isJumpDetailVideoErrorType()) {
                    if (Intrinsics.areEqual(aid, OfflineKevaUtils.LJFF())) {
                        try {
                            FeedItemList feedItemList3 = LJ;
                            if (feedItemList3 != null && (items2 = feedItemList3.getItems()) != null) {
                                numValueOf = Integer.valueOf(items2.size());
                            } else {
                                numValueOf = null;
                            }
                            Intrinsics.checkNotNull(numValueOf);
                            int iIntValue = numValueOf.intValue();
                            Lazy lazy = OfflineKevaUtils.LIZ;
                            if (iIntValue > ((Keva) lazy.getValue()).getInt("current_position", 0) + 2 && (feedItemList = LJ) != null && (items = feedItemList.getItems()) != null && (aweme = items.get(((Keva) lazy.getValue()).getInt("current_position", 0) + 1)) != null && (aid2 = aweme.getAid()) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeString("current_aid", aid2);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.off9", "filrec15aw", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    itAsMutableIterator.remove();
                    if (i2 == 0) {
                        i2 = i;
                    }
                    LJIIJ = true;
                }
            }
            aid = "";
            if (TextUtils.isEmpty(aid)) {
            }
        }
        if (LJIIJ) {
            FeedItemList feedItemList4 = LJ;
            if (feedItemList4 != null) {
                feedItemListClone = feedItemList4.m841clone();
            }
            LJIIJ(feedItemListClone, i2);
        }
    }

    public static void LJIIIZ(WeakReference context) {
        Integer numValueOf;
        List<Aweme> arrayList;
        OfflineFeedParam offlineFeedParam;
        List<Aweme> items;
        Intrinsics.checkNotNullParameter(context, "context");
        LJFF = context;
        LJIIJJI = 0;
        Lazy lazy = OfflineKevaUtils.LIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeLong("last_use_cache_time", System.currentTimeMillis());
        if (OfflineKevaUtils.LJIIIIZZ() > 0 && !C0MDW.LIZ()) {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()), "offlineCache");
            if (!file.exists() || !file.isDirectory()) {
                OfflineReportEvent.LJJ = 1;
                OfflineReportEvent.LJJIIJZLJL = 1;
            }
        }
        if (!Intrinsics.areEqual(OfflineKevaUtils.LJI(), "") && !OfflineKevaUtils.LJI().equals(AccountProxyService.userService().getCurUserId())) {
            LIZJ(false);
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            OfflineKevaUtils.LJIJI(curUserId);
        } else if (LJ == null) {
            OfflineKevaUtils.LJIIIIZZ();
            LJ = C0MDW.LIZJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("打开 mAwemeList  size =");
        FeedItemList feedItemList = LJ;
        if (feedItemList != null && (items = feedItemList.getItems()) != null) {
            numValueOf = Integer.valueOf(items.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        FeedItemList feedItemList2 = LJ;
        if (feedItemList2 != null) {
            Intrinsics.checkNotNull(feedItemList2);
            arrayList = feedItemList2.getItems();
            Intrinsics.checkNotNull(arrayList, "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.aweme.feed.model.Aweme>");
            offlineFeedParam = new OfflineFeedParam();
            offlineFeedParam.setEmptyList(0);
            offlineFeedParam.setEventType("offline_mode");
            offlineFeedParam.setAid(OfflineKevaUtils.LJFF());
            OfflineReportEvent.LJIL = 1;
            OfflineReportEvent.LJJIIJZLJL = 3;
            int i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getInt("enter_status", 0);
            OfflineReportEvent.LIZIZ = i;
            if (i != 0 && i != 3) {
                OfflineReportEvent.LIZIZ = 2;
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeInt("enter_status", 4);
                OfflineReportEvent.LIZIZ = 1;
            }
            OfflineReportEvent.LJJJLZIJ = 0;
            String curUserId2 = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
            OfflineKevaUtils.LJIJI(curUserId2);
            if (OfflineABConfig.LIZ() == 1 || OfflineABConfig.LIZ() == 2) {
                LIZ();
            }
            if (AnonymousClass0178.LIZ()) {
                OfflineModeCacheVideoManager.LIZ().LJIIIIZZ();
            }
        } else {
            arrayList = new ArrayList<>();
            offlineFeedParam = new OfflineFeedParam();
            offlineFeedParam.setEmptyList(1);
            offlineFeedParam.setEventType("offline_mode");
            if (OfflineKevaUtils.LJIIIIZZ() > 0) {
                if (!C0MDW.LIZ()) {
                    OfflineReportEvent.LJJ = 1;
                } else {
                    OfflineReportEvent.LJJIIJZLJL = 2;
                }
                LIZJ(false);
            }
            OfflineReportEvent.LJIL = 0;
            OfflineReportEvent.LJJIIJZLJL = 1;
            OfflineReportEvent.LJIJJLI = 0L;
            OfflineReportEvent.LJJJLZIJ = 1;
            if (OfflineReportEvent.LIZIZ == 0) {
                int i2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getInt("enter_status", 0);
                OfflineReportEvent.LIZIZ = i2;
                if (i2 == 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeInt("enter_status", 3);
                    OfflineReportEvent.LIZIZ = 0;
                } else {
                    OfflineReportEvent.LIZIZ = 2;
                }
            }
        }
        DetailFeedRouter.Companion companion = DetailFeedRouter.Companion;
        WeakReference<Context> weakReference = LJFF;
        Intrinsics.checkNotNull(weakReference);
        Context context2 = weakReference.get();
        Intrinsics.checkNotNull(context2);
        DetailFeedRouter detailFeedRouterBuildRoute = companion.buildRoute(context2);
        detailFeedRouterBuildRoute.dataExtension(OfflineCommonFeedDataExt.class, arrayList);
        detailFeedRouterBuildRoute.uiExtension(OfflineModeUIExt.class);
        detailFeedRouterBuildRoute.componentExtension(OfflineModeComponentExt.class);
        detailFeedRouterBuildRoute.feedParam(offlineFeedParam);
        detailFeedRouterBuildRoute.open();
        if (AppLog.getCurrentSessionId() != null) {
            if (LJIIIZ.equals(AppLog.getCurrentSessionId())) {
                OfflineReportEvent.LIZ++;
            } else {
                String currentSessionId = AppLog.getCurrentSessionId();
                Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
                LJIIIZ = currentSessionId;
                OfflineReportEvent.LIZ = 1;
            }
        }
        OfflineReportEvent.LJIJ = LJII();
        OfflineReportEvent.LJIJI = C13Q2.LIZ().LIZ;
        OfflineReportEvent.LJIJJ = TTNetInit.getEffectiveConnectionType();
        if (LJ == null) {
            OfflineReportEvent.LJIIIIZZ();
        }
    }

    @JvmStatic
    public static final void LJIIJ(FeedItemList feedItemList, int i) {
        List<Aweme> items;
        Integer numValueOf;
        List<Aweme> items2;
        LJ = feedItemList;
        if (feedItemList != null) {
            if (OfflineModeParamsExp.LIZ().LIZJ == 1) {
                Task.callInBackground(new ACallableS60S0101000_40(feedItemList, i, 0));
            } else {
                LJ = feedItemList.m841clone();
                FeedItemList feedItemListClone = feedItemList.m841clone();
                Lazy lazy = OfflineKevaUtils.LIZ;
                FeedItemList feedItemList2 = LJ;
                if (feedItemList2 != null && (items2 = feedItemList2.getItems()) != null) {
                    numValueOf = Integer.valueOf(items2.size());
                } else {
                    numValueOf = null;
                }
                Intrinsics.checkNotNull(numValueOf);
                OfflineKevaUtils.LJIJJ(numValueOf.intValue());
                C0MDW.LIZIZ(i, feedItemListClone);
                Task.callInBackground(new Callable() { // from class: X.13s5
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        if (C20166313og.LIZ()) {
                            C20187213s3.LIZLLL(false);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
        if (C793202wZ.LIZ && feedItemList != null && (items = feedItemList.getItems()) != null) {
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                C1022720cbz.LIZ((Aweme) it.next());
            }
        }
    }
}
