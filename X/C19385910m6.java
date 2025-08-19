package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.experiment.ProfileMainSelfRequestOpt;
import com.ss.android.ugc.aweme.experiment.ProfileSingleUserPageRequestOpt;
import com.ss.android.ugc.aweme.experiment.ProfileSlideSceneRequestOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.experiment.ProfilePreloadUserSyncErrorFixSettings;
import com.ss.android.ugc.aweme.profile.panda.network.IPandaNetUrl;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkRetrofitMaker;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.preload.PreloadScene;
import com.ss.android.ugc.aweme.profile.preload.PreloadType;
import com.ss.android.ugc.aweme.profile.preload.ProfilePreloadManagerKt;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;
import com.ss.android.ugc.aweme.profile.settings.ProfilePreloadLandToSettings;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.10m6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19385910m6 implements InterfaceC19386410mB {
    public static final C19385910m6 LIZ = new C19385910m6();
    public static final Map<PreloadScene, C778620UZl> LIZIZ = new ConcurrentHashMap();
    public static final ArrayList<DataSource<Void>> LIZJ = new ArrayList<>();

    @Override // X.InterfaceC19386410mB
    public final void LIZJ(PreloadScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LIZIZ(scene);
        Iterator<DataSource<Void>> it = LIZJ.iterator();
        while (it.hasNext()) {
            it.next().close();
        }
        LIZJ.clear();
    }

    @Override // X.InterfaceC19386410mB
    public final void LIZIZ(PreloadScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        try {
            C778620UZl c778620UZl = (C778620UZl) ((ConcurrentHashMap) LIZIZ).get(scene);
            if (c778620UZl != null) {
                Iterator<T> it = c778620UZl.LIZLLL.iterator();
                while (it.hasNext()) {
                    Future<T> future = ((C1251800iZT) it.next()).LIZIZ;
                    if (future != 0) {
                        future.cancel(false);
                    }
                }
            }
            ((ConcurrentHashMap) LIZIZ).remove(scene);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pre1.pro37", "cancelPrefetch", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e, e.getMessage());
        }
    }

    public static void LJIILIIL(FeedItemList feedItemList, int i) {
        Intrinsics.checkNotNullParameter(feedItemList, "feedItemList");
        List<Aweme> items = feedItemList.getItems();
        if (items != null && items.size() > 0) {
            int iMin = Math.min(items.size(), i);
            for (int i2 = 0; i2 < iMin; i2++) {
                Aweme aweme = items.get(i2);
                C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                Intrinsics.checkNotNull(aweme);
                ImageRequest coverImageRequest = c19512111Fk.getCoverImageRequest(aweme);
                if (coverImageRequest != null) {
                    LIZJ.add(Fresco.getImagePipeline().prefetchToDiskCache(coverImageRequest, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC19386410mB
    public final void LIZLLL(PreloadScene scene, PreloadType type) {
        List<C1251800iZT<?>> list;
        List<C1251800iZT<?>> list2;
        Future<T> future;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(type, "type");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        C778620UZl c778620UZl = (C778620UZl) concurrentHashMap.get(scene);
        C1251800iZT c1251800iZT = null;
        if (c778620UZl != null) {
            list = c778620UZl.LIZLLL;
        } else {
            list = null;
        }
        C778620UZl c778620UZl2 = (C778620UZl) concurrentHashMap.get(scene);
        if (c778620UZl2 != null && (list2 = c778620UZl2.LIZLLL) != null) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((C1251800iZT) next).LIZ == type) {
                    c1251800iZT = next;
                    break;
                }
            }
            c1251800iZT = c1251800iZT;
            if (c1251800iZT != null && (future = c1251800iZT.LIZIZ) != 0) {
                future.cancel(false);
            }
        }
        if (list != null) {
            if (!ProfileSlideSceneRequestOpt.LIZ() && !ProfileSingleUserPageRequestOpt.LIZ() && !ProfileMainSelfRequestOpt.LIZ()) {
                TypeIntrinsics.asMutableCollection(list).remove(c1251800iZT);
            } else {
                C395360FVj.LIZ(new ALambdaS563S0200000_38(list, (List<C1251800iZT<?>>) c1251800iZT, (C1251800iZT<?>) 82));
            }
        }
    }

    public static boolean LJIIJJI(C778620UZl c778620UZl, String str, String str2) {
        if (c778620UZl == null) {
            return false;
        }
        if (str != null && str.length() != 0 && Intrinsics.areEqual(str, c778620UZl.LIZIZ)) {
            return true;
        }
        if (str2 == null || str2.length() == 0 || !Intrinsics.areEqual(str2, c778620UZl.LIZJ)) {
            return false;
        }
        return true;
    }

    public static FeedItemList LJIIJ(String str, String str2, int i, PreloadType preloadType) {
        Object objInvoke;
        int i2 = C19386110m8.LIZ[preloadType.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                C2262601DaR c2262601DaR = new C2262601DaR(16, str, str2, 0L, i, null, null, 0);
                c2262601DaR.LJJIFFI = true;
                return C2262451DaC.LIZ(c2262601DaR);
            }
            throw new RuntimeException("Illegal Preload Type");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(preloadType);
        sb.append("_preload");
        C2262481DaF c2262481DaF = new C2262481DaF(StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            c2262481DaF.LIZIZ.put("user_id", str);
        }
        if (str2 != null && str2.length() != 0) {
            c2262481DaF.LIZIZ.put("sec_user_id", str2);
        }
        c2262481DaF.LIZIZ.put("req_count", String.valueOf(i));
        c2262481DaF.LIZIZ.put("is_preload", ProfileManager.VERSION);
        PandaNetApi api = PandaNetApi.FireFoxFavTab;
        Intrinsics.checkNotNullParameter(api, "api");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object obj = null;
        try {
            objInvoke = api.getBlock().invoke(c2262481DaF, PandaNetworkRetrofitMaker.LIZIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.n.pan15", "calproapi", "java/lang/Throwable", ProfileManager.VERSION);
            Class<IPandaNetUrl> cls = PandaNetworkRetrofitMaker.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("api ");
            sb2.append(api.name());
            sb2.append(" requestErr msg= ");
            sb2.append(th.getMessage());
            PandaNetworkRetrofitMaker.LIZ(StringBuilderCache.release(sb2));
            PandaNetworkKt.LIZLLL(c2262481DaF, api, th);
        }
        if (objInvoke == null) {
            PandaNetworkKt.LIZLLL(c2262481DaF, api, PandaNetworkKt.LIZJ(null, ""));
        } else {
            obj = objInvoke;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(api.name());
            sb3.append(" request successful!");
            PandaNetworkRetrofitMaker.LIZ(StringBuilderCache.release(sb3));
            PandaNetworkKt.LJ(c2262481DaF, api, System.currentTimeMillis() - jCurrentTimeMillis);
        }
        return (FeedItemList) obj;
    }

    @Override // X.InterfaceC19386410mB
    public final boolean LJFF(String str, String str2, PreloadScene scene, PreloadType type) {
        Object next;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(type, "type");
        C778620UZl c778620UZl = (C778620UZl) ((ConcurrentHashMap) LIZIZ).get(scene);
        if (c778620UZl == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hasPreload 当前用户作品信息未预加载 scene: ");
            sb.append(scene);
            sb.append(", type: ");
            sb.append(type);
            PandaLog.LIZLLL("ProfilePrefetchHelper", StringBuilderCache.release(sb));
            return false;
        }
        if (ProfilePreloadUserSyncErrorFixSettings.LIZ() && (!Intrinsics.areEqual(c778620UZl.LIZIZ, str) || !Intrinsics.areEqual(c778620UZl.LIZJ, str2))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("hasPreload 当前用户作品信息未预加载 scene: ");
            sb2.append(scene);
            sb2.append(", type: ");
            sb2.append(type);
            PandaLog.LIZLLL("ProfilePrefetchHelper", StringBuilderCache.release(sb2));
            return false;
        }
        Iterator<T> it = c778620UZl.LIZLLL.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (((C1251800iZT) next).LIZ != type);
        C1251800iZT c1251800iZT = (C1251800iZT) next;
        if (c1251800iZT == null || c1251800iZT.LIZIZ == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19386410mB
    public final FeedItemList LJIIIZ(String str, PreloadType type, long j, long j2) {
        Object next;
        FeedItemList feedItemList;
        Intrinsics.checkNotNullParameter(type, "type");
        PandaLog.LIZLLL("ProfilePrefetchHelper", "getTabPreloadData: start type: " + type);
        C778620UZl c778620UZl = (C778620UZl) ((ConcurrentHashMap) LIZIZ).get(PreloadScene.PROFILE);
        if (c778620UZl == null) {
            PandaLog.LIZLLL("ProfilePrefetchHelper", "getTabPreloadData: struct为空，直接返回空");
            return null;
        }
        if (ProfilePreloadUserSyncErrorFixSettings.LIZ() && !Intrinsics.areEqual(c778620UZl.LIZIZ, str)) {
            PandaLog.LIZLLL("ProfilePrefetchHelper", "getTabPreloadData: struct uid 不匹配，直接返回空");
            return null;
        }
        Iterator<T> it = c778620UZl.LIZLLL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1251800iZT) next).LIZ == type) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1251800iZT c1251800iZT = (C1251800iZT) next;
        if (c1251800iZT == null) {
            PandaLog.LIZLLL("ProfilePrefetchHelper", "getTabPreloadData: preloadReqInfo为空，直接返回空");
            return null;
        }
        Future<T> future = c1251800iZT.LIZIZ;
        if (!(future instanceof Future) || future == 0) {
            return null;
        }
        if (c1251800iZT.LIZLLL) {
            try {
                PandaLog.LIZLLL("ProfilePrefetchHelper", "getTabPreloadData 当前请求已完成，直接返回:");
                return (FeedItemList) future.get();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pre1.pro37", "gtabpred", "java/lang/Exception", ProfileManager.VERSION);
                PandaLog.LIZLLL("ProfilePrefetchHelper", "getTabPreloadData 请求获取异常，返回空:");
                PandaLog.LIZIZ("ProfilePreloadManager", "exception occurs when getUserPostResponse");
                return null;
            }
        }
        if (System.currentTimeMillis() - c1251800iZT.LIZJ >= j) {
            C2329631G0w.LIZJ(false, false);
            PandaLog.LIZLLL("ProfilePrefetchHelper", "getTabPreloadData 超过有效时间，返回空");
            return null;
        }
        try {
            if (j2 < 0) {
                feedItemList = (FeedItemList) future.get();
            } else {
                feedItemList = (FeedItemList) future.get(j2, TimeUnit.MILLISECONDS);
            }
            c1251800iZT.LIZLLL = true;
            PandaLog.LIZLLL("ProfilePrefetchHelper", "getTabPreloadData 请求完成，返回正常");
            return feedItemList;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.pre1.pro37", "gtabpred", "java/lang/Exception", ProfileManager.VERSION);
            PandaLog.LIZLLL("ProfilePrefetchHelper", "getTabPreloadData 请求异常，返回空 e: " + e2.getMessage());
            return null;
        }
    }

    @Override // X.InterfaceC19386410mB
    public final void LJI(final String str, final String str2, final Aweme aweme, final String str3, final PreloadScene scene) {
        List<C1251800iZT<?>> list;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1251800iZT c1251800iZT = new C1251800iZT(PreloadType.USER, ThreadPoolHelper.getDefaultExecutor().submit(new Callable<UserResponse>() { // from class: X.10m5
            @Override // java.util.concurrent.Callable
            public final UserResponse call() {
                try {
                    return C19385910m6.LJIIL(str2, str, aweme, str3, scene);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pre1.ProfilePrefetchHelper$prefetchUserInfo$future$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                    return null;
                }
            }
        }), System.currentTimeMillis());
        Map<PreloadScene, C778620UZl> map = LIZIZ;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
        if (concurrentHashMap.get(scene) == null) {
            concurrentHashMap.put(scene, new C778620UZl(scene, str, str2));
        }
        if (ProfilePreloadUserSyncErrorFixSettings.LIZ() && !LJIIJJI((C778620UZl) concurrentHashMap.get(scene), str, str2)) {
            concurrentHashMap.put(scene, new C778620UZl(scene, str, str2));
        }
        try {
            C778620UZl c778620UZl = (C778620UZl) ((ConcurrentHashMap) map).get(scene);
            if (c778620UZl != null && (list = c778620UZl.LIZLLL) != null) {
                ProfilePreloadManagerKt.LIZ(list, c1251800iZT);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pre1.pro37", "prefetchUserInfo", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e, e.getMessage());
        }
        PandaLog.LIZLLL("ProfilePrefetchHelper", "prefetchUserInfo: uid: " + str + ", secUid: " + str2 + ", scene: " + scene);
    }

    @Override // X.InterfaceC19386410mB
    public final void LJIIIIZZ(final String str, final String str2, final int i, PreloadScene scene, final PreloadType type) {
        List<C1251800iZT<?>> list;
        String str3;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(type, "type");
        C1251800iZT c1251800iZT = new C1251800iZT(type, ThreadPoolHelper.getDefaultExecutor().submit(new Callable<FeedItemList>() { // from class: X.0i6i
            @Override // java.util.concurrent.Callable
            public final FeedItemList call() {
                try {
                    return C19385910m6.LJIIJ(str, str2, i, type);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pre1.ProfilePrefetchHelper$prefetchTabData$future$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                    return null;
                }
            }
        }), System.currentTimeMillis());
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        if (concurrentHashMap.get(scene) == null) {
            concurrentHashMap.put(scene, new C778620UZl(scene, str, str2));
        }
        if (ProfilePreloadUserSyncErrorFixSettings.LIZ()) {
            C778620UZl c778620UZl = (C778620UZl) concurrentHashMap.get(scene);
            if (c778620UZl != null) {
                str3 = c778620UZl.LIZIZ;
            } else {
                str3 = null;
            }
            if (!Intrinsics.areEqual(str3, str)) {
                concurrentHashMap.put(scene, new C778620UZl(scene, str, str2));
            }
        }
        C778620UZl c778620UZl2 = (C778620UZl) concurrentHashMap.get(scene);
        if (c778620UZl2 != null && (list = c778620UZl2.LIZLLL) != null) {
            ProfilePreloadManagerKt.LIZ(list, c1251800iZT);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetchTabData: type: ");
        sb.append(type);
        sb.append("  scene: ");
        sb.append(scene);
        sb.append(' ');
        PandaLog.LIZLLL("ProfilePrefetchHelper", StringBuilderCache.release(sb));
    }

    public static UserResponse LJIIL(String str, String str2, Aweme aweme, String str3, PreloadScene preloadScene) {
        int i;
        String stringExtra;
        String dataString;
        String aid;
        Object obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserProfileFragment_loadAheadExp_");
        sb.append(preloadScene);
        String strRelease = StringBuilderCache.release(sb);
        C19346110fg c19346110fg = new C19346110fg(str2, str, strRelease, 1);
        if (aweme != null) {
            aweme.getFollowStatus();
        }
        c19346110fg.LJI = C0YR6.LIZ(aweme, str2, str3, str3);
        boolean zLJJ = C10W6.LJJ(str2);
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity != null) {
            Intent intent = mainActivity.getIntent();
            String str4 = "";
            if (intent == null || (stringExtra = intent.getStringExtra("original_url")) == null) {
                stringExtra = "";
            }
            Intent intent2 = mainActivity.getIntent();
            if (intent2 == null || (dataString = intent2.getDataString()) == null) {
                dataString = "";
            }
            if (stringExtra.length() == 0 && StringExtKt.isNotNullOrEmpty(dataString)) {
                stringExtra = dataString;
            }
            Uri uri = Uri.parse(stringExtra);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (ProfileSchemaKey profileSchemaKey : ProfileSchemaKey.values()) {
                linkedHashMap.put(profileSchemaKey.getKeyStr(), profileSchemaKey);
            }
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str5 : queryParameterNames) {
                Intrinsics.checkNotNull(str5);
                if (StringsKt__StringsJVMKt.startsWith(str5, "tpsa_", true)) {
                    String queryParameter = uri.getQueryParameter(str5);
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    if (str5 != null && StringsKt__StringsJVMKt.startsWith(str5, "tpsa_", true)) {
                        map2.put(str5, queryParameter);
                    }
                } else if (linkedHashMap.keySet().contains(str5) && (obj = linkedHashMap.get(str5)) != null) {
                    String queryParameter2 = uri.getQueryParameter(str5);
                    if (queryParameter2 == null) {
                        queryParameter2 = "";
                    }
                    map.put(obj, queryParameter2);
                }
            }
            String string = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c19346110fg.LJIIIZ = aid;
            if (aweme != null) {
                string = Integer.valueOf(aweme.getAwemeType()).toString();
            }
            c19346110fg.LJIIJ = string;
            String str6 = (String) map.get(ProfileSchemaKey.ENTER_FROM);
            if (str6 == null) {
                if (zLJJ) {
                    str6 = "personal_homepage";
                } else {
                    str6 = "others_homepage";
                }
            }
            c19346110fg.LJII = str6;
            String str7 = (String) map.get(ProfileSchemaKey.ENTER_METHOD);
            if (str7 == null) {
                str7 = "";
            }
            c19346110fg.LJIIIIZZ = str7;
            String str8 = (String) map.get(ProfileSchemaKey.PREVIOUS_PAGE);
            if (str8 == null) {
                str8 = "";
            }
            c19346110fg.LJIIJJI = str8;
            String str9 = (String) map.get(ProfileSchemaKey.TARGET_LANDING_TAB);
            if (str9 != null) {
                str4 = str9;
            }
            c19346110fg.LJIIL = str4;
            ((HashMap) c19346110fg.LJIILL).clear();
            ((HashMap) c19346110fg.LJIILL).putAll(map2);
        }
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        InterfaceC803270VWg profileApi = c19512111Fk.getProfileApi();
        if (((Number) ProfilePreloadLandToSettings.LIZ.getValue()).intValue() == 1) {
            i = 1;
        } else {
            i = 0;
        }
        return c19512111Fk.getProfileApi().LJFF(profileApi.LIZIZ(str, str2, strRelease, i, null, c19346110fg, false));
    }

    @Override // X.InterfaceC19386410mB
    public final FeedItemList LJ(String str, String str2, PreloadScene scene, long j, long j2) {
        Object next;
        FeedItemList feedItemList;
        Intrinsics.checkNotNullParameter(scene, "scene");
        PandaLog.LIZLLL("ProfilePrefetchHelper", "getUserPostResponse: uid: " + str + ", secUid: " + str2 + ", scene: " + scene);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        C778620UZl c778620UZl = (C778620UZl) concurrentHashMap.get(scene);
        if (c778620UZl == null) {
            PandaLog.LIZLLL("ProfilePrefetchHelper", "getUserPostResponse: struct为空，直接返回空，uid: " + str + ", secUid: " + str2 + ", scene: " + scene);
            return null;
        }
        if (ProfilePreloadUserSyncErrorFixSettings.LIZ() && !LJIIJJI((C778620UZl) concurrentHashMap.get(scene), str, str2)) {
            PandaLog.LIZLLL("ProfilePrefetchHelper", "getUserResponse: struct的uid和secUid与传入的不一致，直接返回空，uid: " + str + ", secUid: " + str2 + ", scene: " + scene);
            return null;
        }
        Iterator<T> it = c778620UZl.LIZLLL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1251800iZT) next).LIZ == PreloadType.POST) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1251800iZT c1251800iZT = (C1251800iZT) next;
        if (c1251800iZT == null) {
            PandaLog.LIZLLL("ProfilePrefetchHelper", "getUserPostResponse: preloadReqInfo为空，直接返回空，uid: " + str + ", secUid: " + str2 + ", scene: " + scene);
            return null;
        }
        Future<T> future = c1251800iZT.LIZIZ;
        if (!(future instanceof Future) || future == 0) {
            return null;
        }
        if (c1251800iZT.LIZLLL) {
            try {
                PandaLog.LIZLLL("ProfilePrefetchHelper", "getUserPostResponse 当前请求已完成，直接返回: uid: " + str + ", secUid: " + str2 + ", scene: " + scene);
                return (FeedItemList) future.get();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pre1.pro37", "guspores1", "java/lang/Exception", ProfileManager.VERSION);
                PandaLog.LIZLLL("ProfilePrefetchHelper", "getUserPostResponse 请求获取异常，返回空: uid: " + str + ", secUid: " + str2 + ", scene: " + scene);
                PandaLog.LIZIZ("ProfilePreloadManager", "exception occurs when getUserPostResponse, uid: " + str + " secUid: " + str2 + " scene:" + scene);
                return null;
            }
        }
        if (System.currentTimeMillis() - c1251800iZT.LIZJ >= j) {
            C2329631G0w.LIZJ(false, false);
            PandaLog.LIZLLL("ProfilePrefetchHelper", "getUserPostResponse 超过有效时间，返回空: uid: " + str + ", secUid: " + str2 + ", scene: " + scene);
            return null;
        }
        try {
            if (j2 < 0) {
                feedItemList = (FeedItemList) future.get();
            } else {
                feedItemList = (FeedItemList) future.get(j2, TimeUnit.MILLISECONDS);
            }
            C2329631G0w.LIZJ(true, false);
            c1251800iZT.LIZLLL = true;
            PandaLog.LIZLLL("ProfilePrefetchHelper", "getUserPostResponse 请求完成，返回正常: uid: " + str + ", secUid: " + str2 + ", scene: " + scene);
            return feedItemList;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.pre1.pro37", "guspores1", "java/lang/Exception", ProfileManager.VERSION);
            PandaLog.LIZLLL("ProfilePrefetchHelper", "getUserPostResponse 请求异常，返回空: uid: " + str + ", secUid: " + str2 + ", scene: " + scene + ", e: " + e2.getMessage());
            C2329631G0w.LIZJ(false, true);
            return null;
        }
    }

    @Override // X.InterfaceC19386410mB
    public final UserResponse LJII(String str, String str2, PreloadScene scene, long j, long j2) {
        Object next;
        UserResponse userResponse;
        Intrinsics.checkNotNullParameter(scene, "scene");
        PandaLog.LIZLLL("ProfilePrefetchHelper", "getUserResponse: uid: " + str + ", secUid: " + str2 + ", scene: " + scene);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        C778620UZl c778620UZl = (C778620UZl) concurrentHashMap.get(scene);
        if (c778620UZl == null) {
            PandaLog.LIZLLL("ProfilePrefetchHelper", "getUserResponse: struct为空，直接返回空，uid: " + str + ", secUid: " + str2 + ", scene: " + scene);
            return null;
        }
        if (ProfilePreloadUserSyncErrorFixSettings.LIZ() && !LJIIJJI((C778620UZl) concurrentHashMap.get(scene), str, str2)) {
            PandaLog.LIZLLL("ProfilePrefetchHelper", "getUserResponse: struct的uid和secUid与传入的不一致，直接返回空，uid: " + str + ", secUid: " + str2 + ", scene: " + scene);
            return null;
        }
        Iterator<T> it = c778620UZl.LIZLLL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1251800iZT) next).LIZ == PreloadType.USER) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1251800iZT c1251800iZT = (C1251800iZT) next;
        if (c1251800iZT == null) {
            PandaLog.LIZLLL("ProfilePrefetchHelper", "getUserResponse: preloadReqInfo为空，直接返回空，uid: " + str + ", secUid: " + str2 + ", scene: " + scene);
            return null;
        }
        Future<T> future = c1251800iZT.LIZIZ;
        if (!(future instanceof Future) || future == 0) {
            return null;
        }
        if (c1251800iZT.LIZLLL) {
            try {
                PandaLog.LIZLLL("ProfilePrefetchHelper", "getUserResponse 当前请求已完成，直接返回: uid: " + str + ", secUid: " + str2 + ", scene: " + scene);
                return (UserResponse) future.get();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pre1.pro37", "gusres1", "java/lang/Exception", ProfileManager.VERSION);
                PandaLog.LIZLLL("ProfilePrefetchHelper", "getUserResponse 请求获取异常，返回空: uid: " + str + ", secUid: " + str2 + ", scene: " + scene);
                PandaLog.LIZIZ("ProfilePreloadManager", "exception occurs when getUserResponse, uid: " + str + " secUid: " + str2 + " scene:" + scene);
                return null;
            }
        }
        if (System.currentTimeMillis() - c1251800iZT.LIZJ >= j) {
            C2329631G0w.LIZJ(false, false);
            PandaLog.LIZLLL("ProfilePrefetchHelper", "getUserResponse 超过有效时间，返回空: uid: " + str + ", secUid: " + str2 + ", scene: " + scene);
            return null;
        }
        try {
            if (j2 < 0) {
                userResponse = (UserResponse) future.get();
            } else {
                userResponse = (UserResponse) future.get(j2, TimeUnit.MILLISECONDS);
            }
            C2329631G0w.LIZJ(true, false);
            c1251800iZT.LIZLLL = true;
            PandaLog.LIZLLL("ProfilePrefetchHelper", "getUserResponse 请求完成，返回正常: uid: " + str + ", secUid: " + str2 + ", scene: " + scene);
            return userResponse;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.pre1.pro37", "gusres1", "java/lang/Exception", ProfileManager.VERSION);
            PandaLog.LIZLLL("ProfilePrefetchHelper", "getUserResponse 请求异常，返回空: uid: " + str + ", secUid: " + str2 + ", scene: " + scene + ", e: " + e2.getMessage());
            C2329631G0w.LIZJ(false, true);
            return null;
        }
    }

    @Override // X.InterfaceC19386410mB
    public final void LIZ(final String str, final String str2, final int i, final int i2, final String str3, PreloadScene scene) {
        List<C1251800iZT<?>> list;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1251800iZT c1251800iZT = new C1251800iZT(PreloadType.POST, ThreadPoolHelper.getDefaultExecutor().submit(new Callable<FeedItemList>() { // from class: X.0i6h
            @Override // java.util.concurrent.Callable
            public final FeedItemList call() {
                int i3;
                try {
                    FeedItemList feedItemListPreloadUserPostList = C19512111Fk.LIZIZ.preloadUserPostList(str, str2, i, str3);
                    if (feedItemListPreloadUserPostList != null && (i3 = i2) > 0) {
                        C19385910m6.LJIILIIL(feedItemListPreloadUserPostList, i3);
                        return feedItemListPreloadUserPostList;
                    }
                    return feedItemListPreloadUserPostList;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pre1.ProfilePrefetchHelper$prefetchPostInfo$future$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                    return null;
                }
            }
        }), System.currentTimeMillis());
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        if (concurrentHashMap.get(scene) == null) {
            concurrentHashMap.put(scene, new C778620UZl(scene, str, str2));
        }
        if (ProfilePreloadUserSyncErrorFixSettings.LIZ() && !LJIIJJI((C778620UZl) concurrentHashMap.get(scene), str, str2)) {
            concurrentHashMap.put(scene, new C778620UZl(scene, str, str2));
        }
        C778620UZl c778620UZl = (C778620UZl) concurrentHashMap.get(scene);
        if (c778620UZl != null && (list = c778620UZl.LIZLLL) != null) {
            ProfilePreloadManagerKt.LIZ(list, c1251800iZT);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetchPostInfo: uid: ");
        sb.append(str);
        sb.append(", secUid: ");
        sb.append(str2);
        sb.append(", scene: ");
        sb.append(scene);
        PandaLog.LIZLLL("ProfilePrefetchHelper", StringBuilderCache.release(sb));
    }
}
