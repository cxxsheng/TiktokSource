package X;

import Y.ACallableS425S0100000_38;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ProfileSelfPostCacheFixExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.PostSerialType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.io.File;
import java.io.FileReader;
import java.io.Reader;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1DaD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262461DaD {
    public static final C2262461DaD LIZ = new C2262461DaD();
    public static final HashMap<String, PostSerialType> LIZIZ = new HashMap<>();
    public static FeedItemList LIZJ;
    public static volatile boolean LIZLLL;

    @JvmStatic
    public static final void LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseCacheFeedItemList() cachedFeedItemList: ");
        sb.append(LIZJ);
        PandaLog.LIZLLL("PostTabCacheUtil", StringBuilderCache.release(sb));
        LIZJ = null;
    }

    public static Gson LIZJ() {
        if (((Number) ProfileSelfPostCacheFixExp.LIZ.getValue()).intValue() == 1) {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.addDeserializationExclusionStrategy(new ExclusionStrategy() { // from class: X.0jHh
                @Override // com.google.gson.ExclusionStrategy
                public final boolean shouldSkipClass(Class<?> clazz) {
                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                    return false;
                }

                @Override // com.google.gson.ExclusionStrategy
                public final boolean shouldSkipField(FieldAttributes f) {
                    Intrinsics.checkNotNullParameter(f, "f");
                    return StringsKt__StringsKt.contains$default((CharSequence) f.getDeclaredType().toString(), (CharSequence) "kotlin.Lazy", false, 2, (Object) null);
                }
            });
            Gson gsonCreate = gsonBuilder.create();
            Intrinsics.checkNotNull(gsonCreate);
            return gsonCreate;
        }
        Gson gson = GsonProvider.CC.get().getGson();
        Intrinsics.checkNotNull(gson);
        return gson;
    }

    public final void LJ() {
        if (LIZLLL) {
            PandaLog.LIZLLL("PostTabCacheUtil", "loadCacheFile() cacheLoaded true");
            return;
        }
        synchronized (this) {
            if (LIZLLL) {
                PandaLog.LIZLLL("PostTabCacheUtil", "loadCacheFile() cacheLoaded true");
                return;
            }
            LIZLLL = true;
            if (Keva.getRepo("keva_repo_profile_component").getBoolean(C08RA.LIZ("post_tab_has_cache_file"), false)) {
                Task.callInBackground(new Callable() { // from class: X.1DaI
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        List<Aweme> items;
                        List<Aweme> items2;
                        try {
                            PandaLog.LIZLLL("PostTabCacheUtil", "loadCacheFile() start");
                            C2262461DaD.LIZJ = C2262461DaD.LIZ.LIZIZ(AccountProxyService.userService().getCurUserId());
                            AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.1Db4
                                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                                public final /* synthetic */ AccountListenerParam getListenerParam() {
                                    return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
                                }

                                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                                public final String getListenerTag() {
                                    return "PostTabCacheUtil";
                                }

                                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                                public final void onUserInfoUpdate(User user, User newUser) {
                                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                                }

                                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                                public final void onUserLogin(User user) {
                                    C2262461DaD.LJI();
                                }

                                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                                public final void onUserLogout(User user) {
                                    Intrinsics.checkNotNullParameter(user, "user");
                                    C2262461DaD.LJI();
                                }

                                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                                public final void onUserSwitched(User oldUser, User newUser) {
                                    Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                                    C2262461DaD.LJI();
                                }
                            });
                            FeedItemList feedItemList = C2262461DaD.LIZJ;
                            Integer numValueOf = null;
                            if (feedItemList != null && (items2 = feedItemList.getItems()) != null) {
                                for (Aweme aweme : items2) {
                                    aweme.postUnreadNoticeInfo = null;
                                    aweme.creatorDiagnose = null;
                                    aweme.postReachModule = null;
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append("loadCacheFile() end, feed size: ");
                            FeedItemList feedItemList2 = C2262461DaD.LIZJ;
                            if (feedItemList2 != null && (items = feedItemList2.getItems()) != null) {
                                numValueOf = Integer.valueOf(items.size());
                            }
                            sb.append(numValueOf);
                            PandaLog.LIZLLL("PostTabCacheUtil", sb.toString());
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab.uti.PostTabCacheUtil$loadCacheFile$2", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                            C10RI.LIZIZ(th);
                            PandaLog.LIZIZ("PostTabCacheUtil", "loadCacheFile() error, e: " + th.getMessage());
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    @JvmStatic
    public static final void LJIIIIZZ(PostSerialType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LIZIZ.put(AccountProxyService.userService().getCurUserId(), type);
        Task.callInBackground(new ACallableS425S0100000_38(type, 4));
    }

    public static void LIZLLL(FeedItemList feedItemList) {
        if (feedItemList == null) {
            return;
        }
        PostSerialType postSerialTypeLIZ = C1CG8.LIZ(Keva.getRepo("keva_repo_profile_component").getInt(C08RA.LIZ("post_tab_serial_type"), PostSerialType.UNSUPPORTED.getServerCode()));
        feedItemList.setPostSerial(postSerialTypeLIZ.getServerCode());
        LIZIZ.put(AccountProxyService.userService().getCurUserId(), postSerialTypeLIZ);
    }

    public static void LJFF(int i) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("cache_status", i);
        eventMapBuilder.appendParam("isSelf", 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_cache_hit", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.util.PostTabCacheUtil", "com.ss.android.ugc.aweme.profile.tab.util.PostTabCacheUtil", "mobCacheHitRite", "(I)V", "0");
    }

    @JvmStatic
    public static final void LJII(FeedItemList feedItemList) {
        boolean z;
        List<Aweme> items;
        if (feedItemList != null && (items = feedItemList.getItems()) != null && !items.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeHasCacheFlag() empty: ");
        sb.append(z);
        PandaLog.LIZLLL("PostTabCacheUtil", StringBuilderCache.release(sb));
        Keva.getRepo("keva_repo_profile_component").storeBoolean(C08RA.LIZ("post_tab_has_cache_file"), !z);
    }

    public static File LIZ(String str) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir != null && fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getPath());
            sb.append(File.separator);
            sb.append("aweme_publish");
            File file = new File(StringBuilderCache.release(sb));
            try {
                if (!file.exists() && !file.mkdirs()) {
                    PandaLog.LIZIZ("PostTabCacheUtil", "cacheFileOfFirstPagePost() cacheDir is null");
                    return null;
                }
            } catch (SecurityException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.uti.pos2", "cafioffirpagpo", "java/lang/SecurityException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cacheFileOfFirstPagePost() error: ");
                sb2.append(e.getMessage());
                PandaLog.LIZIZ("PostTabCacheUtil", StringBuilderCache.release(sb2));
            }
            PandaLog.LIZLLL("PostTabCacheUtil", "cacheFileOfFirstPagePost() getFile success, uid: " + str);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(file.getPath());
            sb3.append(File.separator);
            C2263821DcP c2263821DcP = C2263821DcP.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(C2262451DaC.LIZ);
            sb4.append(str);
            sb3.append(c2263821DcP.LJIIIZ(StringBuilderCache.release(sb4)));
            return new File(sb3.toString());
        }
        PandaLog.LIZIZ("PostTabCacheUtil", "cacheFileOfFirstPagePost() cacheDir is null");
        return null;
    }

    public final FeedItemList LIZIZ(String str) {
        FeedItemList feedItemList;
        FileReader fileReader;
        String strLJ;
        File fileLIZ = LIZ(str);
        if (fileLIZ != null && fileLIZ.exists()) {
            synchronized (this) {
                try {
                    strLJ = FileUtils.LJ(fileLIZ, "UTF-8");
                } catch (OutOfMemoryError e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.uti.pos2", "cacfeitlioffirpagpo", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                    try {
                        fileReader = new FileReader(fileLIZ);
                        feedItemList = (FeedItemList) GsonProvider.CC.get().getGson().fromJson((Reader) fileReader, FeedItemList.class);
                    } catch (Exception e2) {
                        e = e2;
                        feedItemList = null;
                    }
                    try {
                        fileReader.close();
                    } catch (Exception e3) {
                        e = e3;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.uti.pos2", "cacfeitlioffirpagpo", "java/lang/Exception", ProfileManager.VERSION);
                        return feedItemList;
                    }
                    return feedItemList;
                }
            }
            if (!TextUtils.isEmpty(strLJ)) {
                try {
                    FeedItemList feedItemList2 = (FeedItemList) LIZJ().fromJson(strLJ, FeedItemList.class);
                    LIZLLL(feedItemList2);
                    return feedItemList2;
                } catch (JsonIOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.pr.tab.uti.pos2", "cacfeitlioffirpagpo", "com/google/gson/JsonIOException", ProfileManager.VERSION);
                    return null;
                } catch (JsonSyntaxException e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.pr.tab.uti.pos2", "cacfeitlioffirpagpo", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    return null;
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.pr.tab.uti.pos2", "cacfeitlioffirpagpo", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e6);
                    if (((Number) ProfileSelfPostCacheFixExp.LIZ.getValue()).intValue() == 1) {
                        EnsureManager.ensureNotReachHere(e6, e6.getMessage());
                    }
                }
            }
        }
        return null;
    }
}
