package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2feed.helper.DataUtils;
import com.ss.android.ugc.aweme.c2page.common.flow.RequestType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.hubble.dynamic.doublelist.LynxHubbleDoubleList;
import com.ss.android.ugc.aweme.hubble.feed.ab.MiddlePageC2FeedHistoryQueryExp;
import com.ss.android.ugc.aweme.hubble.feed.mob.Constants$C2CardShowType;
import com.ss.android.ugc.aweme.hubble.feed.mob.Constants$C2MiddlePageRefreshType;
import com.ss.android.ugc.aweme.hubble.feed.mob.Constants$C2MiddlePageRequestType;
import com.ss.android.ugc.aweme.hubble.feed.network.HubbleSearchFeedApi;
import com.ss.android.ugc.aweme.hubble.feed.network.PageC2FeedResponse;
import com.ss.android.ugc.aweme.hubble.feed.repository.updateaweme.AwemeUpdateManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0hrv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1224800hrv extends C0ME1 {
    public static volatile String LIZLLL;
    public static volatile String LJ;
    public static volatile int LJFF;
    public static volatile int LJI;
    public static volatile long LJIIIIZZ;
    public static volatile long LJIIIZ;
    public static volatile long LJIIJ;
    public static boolean LJIIJJI;
    public int LIZIZ = Constants$C2MiddlePageRequestType.PULL_DOWN.getType();
    public String LIZJ = Constants$C2CardShowType.NORMAL.getType();
    public static final AtomicInteger LJII = new AtomicInteger(0);
    public static final ReentrantReadWriteLock LJIIL = new ReentrantReadWriteLock();

    public static boolean LJ(Map map) {
        Boolean bool;
        Object obj = map.get("is_retry");
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static void LJIIJJI(List list) {
        IImageModel cover;
        String uri;
        String uri2;
        List<String> urlList;
        String uri3;
        UrlModel avatarLarger;
        UrlModel avatarLarger2;
        UrlModel cover2;
        UrlModel cover3;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                if (aweme != null) {
                    List<String> urls = null;
                    if (aweme.isLive()) {
                        IRoom liveRoom = aweme.getLiveRoom();
                        if (liveRoom != null) {
                            cover = liveRoom.getCover();
                        } else {
                            cover = null;
                        }
                        if (cover != null) {
                            uri = cover.getUri();
                            urls = cover.getUrls();
                        } else {
                            uri = null;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(uri, urls));
                        Lazy lazy = DataUtils.LIZ;
                        lightenImageRequestBuilderLoad.callerId(DataUtils.LIZLLL("search_middle_page"));
                    } else {
                        Video video = aweme.getVideo();
                        if (video != null && (cover3 = video.getCover()) != null) {
                            uri2 = cover3.getUri();
                        } else {
                            uri2 = null;
                        }
                        Video video2 = aweme.getVideo();
                        if (video2 != null && (cover2 = video2.getCover()) != null) {
                            urlList = cover2.getUrlList();
                        } else {
                            urlList = null;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new C2226908hE(uri2, urlList));
                        Lazy lazy2 = DataUtils.LIZ;
                        lightenImageRequestBuilderLoad2.callerId(DataUtils.LIZLLL("search_middle_page"));
                        lightenImageRequestBuilderLoad2.loadBitmap();
                        User author = aweme.getAuthor();
                        if (author != null && (avatarLarger2 = author.getAvatarLarger()) != null) {
                            uri3 = avatarLarger2.getUri();
                        } else {
                            uri3 = null;
                        }
                        User author2 = aweme.getAuthor();
                        if (author2 != null && (avatarLarger = author2.getAvatarLarger()) != null) {
                            urls = avatarLarger.getUrlList();
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(new C2226908hE(uri3, urls));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(DataUtils.LIZIZ("search_middle_page"));
                        sb.append("_preload");
                        lightenImageRequestBuilderLoad3.callerId(StringBuilderCache.release(sb));
                        lightenImageRequestBuilderLoad3.loadBitmap();
                    }
                }
            }
        }
    }

    public final PageC2FeedResponse LJFF(RequestType requestType) throws Exception {
        int i;
        String aid;
        boolean z;
        String string;
        JSONArray jSONArray;
        Aweme awemeAl1;
        HubbleSearchFeedApi.LIZ.getClass();
        HubbleSearchFeedApi hubbleSearchFeedApi = C1224760hrr.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AhaUtil.Companion.getClass();
        Context context = C840820Wrt.LIZJ();
        int iLIZIZ = C1865690yXc.LIZIZ(C553640Lgl.LIZIZ(context));
        Intrinsics.checkNotNullParameter(context, "context");
        C1865690yXc.LIZIZ(UIUtils.getScreenHeight(context));
        int iIntValue = Integer.valueOf(iLIZIZ).intValue();
        ReentrantReadWriteLock.ReadLock lock = LJIIL.readLock();
        lock.lock();
        try {
            String str = LIZLLL;
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("page_id", str);
            linkedHashMap.put("offset", Integer.valueOf(LJFF));
            linkedHashMap.put("request_count", Integer.valueOf(LJI));
            lock.unlock();
            if (requestType == RequestType.REFRESH) {
                i = 1;
            } else {
                i = 2;
            }
            linkedHashMap.put("pull_type", Integer.valueOf(i));
            linkedHashMap.put("content_width", Integer.valueOf(iIntValue));
            linkedHashMap.put("search_session_id", new C1170670gSc(LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(403))).toString());
            Activity mainActivity = ActivityStack.getMainActivity();
            if (mainActivity != null && (awemeAl1 = C2002107m4.al1((FragmentActivity) mainActivity)) != null) {
                aid = awemeAl1.getAid();
            } else {
                aid = null;
            }
            linkedHashMap.put("last_feed_doc_id", String.valueOf(aid));
            int iIntValue2 = ((Number) MiddlePageC2FeedHistoryQueryExp.LIZ.getValue()).intValue();
            C1IUN c1iun = C1IUN.LIZJ;
            if (c1iun.LLJI() != null) {
                z = true;
            } else {
                z = false;
            }
            if (z && iIntValue2 > 0) {
                JSONArray jSONArrayLLJI = c1iun.LLJI();
                Intrinsics.checkNotNull(jSONArrayLLJI);
                if (iIntValue2 >= jSONArrayLLJI.length()) {
                    iIntValue2 = jSONArrayLLJI.length();
                }
                new JSONArray();
                if (jSONArrayLLJI.length() != 0 && iIntValue2 > 0) {
                    jSONArray = new JSONArray();
                    int i2 = 0;
                    do {
                        JSONObject jSONObject = new JSONObject();
                        Object obj = jSONArrayLLJI.get(i2);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                        JSONObject jSONObject2 = (JSONObject) obj;
                        jSONObject.put("time", jSONObject2.optLong("timeStamp"));
                        jSONObject.put("query", jSONObject2.optString("word"));
                        jSONArray.put(i2, jSONObject.put("type", jSONObject2.optString("type")));
                        i2++;
                    } while (i2 < iIntValue2);
                } else {
                    jSONArray = new JSONArray();
                }
                string = GsonProtectorUtils.parse(new JsonParser(), jSONArray.toString()).getAsJsonArray().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            } else {
                string = "{}";
            }
            linkedHashMap.put("history_search_query", string);
            Map<String, ? extends Object> map = LynxHubbleDoubleList.a;
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            SsResponse<PageC2FeedResponse> ssResponseExecute = hubbleSearchFeedApi.getPageFeed(linkedHashMap).execute();
            if (ssResponseExecute.isSuccessful()) {
                PageC2FeedResponse pageC2FeedResponseBody = ssResponseExecute.body();
                if (pageC2FeedResponseBody.status_code == 0) {
                    List<Aweme> feedList = pageC2FeedResponseBody.getFeedList();
                    if (feedList != null && !feedList.isEmpty()) {
                        Intrinsics.checkNotNull(pageC2FeedResponseBody);
                        return pageC2FeedResponseBody;
                    }
                    String strValueOf = String.valueOf(this.LIZIZ);
                    HashMap map2 = new HashMap();
                    map2.put("type", strValueOf);
                    C1231880i3L.LIZ("fetchGuessList aweme_list empty", map2);
                    throw new Exception("fetchGuessList aweme_list为空");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchGuessList status_code error: ");
                sb.append(pageC2FeedResponseBody.status_code);
                String strRelease = StringBuilderCache.release(sb);
                String strValueOf2 = String.valueOf(this.LIZIZ);
                HashMap map3 = new HashMap();
                map3.put("type", strValueOf2);
                C1231880i3L.LIZ(strRelease, map3);
                throw new Exception("fetchGuessList请求失败");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetchGuessList请求失败: ");
            sb2.append(ssResponseExecute.code());
            throw new Exception(StringBuilderCache.release(sb2));
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x010a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0037 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.hubble.feed.network.PageC2FeedResponse LJIIIZ(com.ss.android.ugc.aweme.c2page.common.flow.RequestType r16) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1224800hrv.LJIIIZ(com.ss.android.ugc.aweme.c2page.common.flow.RequestType):com.ss.android.ugc.aweme.hubble.feed.network.PageC2FeedResponse");
    }

    public static C09I5 LJIIJ(PageC2FeedResponse pageC2FeedResponse, RequestType requestType) {
        List<Aweme> feedList = pageC2FeedResponse.getFeedList();
        if (feedList != null && !feedList.isEmpty()) {
            LIZLLL(requestType, pageC2FeedResponse.getFeedList());
            LJIIJJI(pageC2FeedResponse.getFeedList());
            return new C09I9(new C569200MDz(pageC2FeedResponse.getFeedList(), true));
        }
        return C09IB.LIZ(new Exception("feedList is empty"));
    }

    public static Constants$C2CardShowType LJI(RequestType requestType, Map map) {
        int type;
        Integer num;
        if (requestType == RequestType.LOAD_MORE) {
            return Constants$C2CardShowType.NORMAL;
        }
        if (LJ(map)) {
            return Constants$C2CardShowType.RETRY_REFRESH;
        }
        Object obj = map.get("refresh_type");
        if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
            type = num.intValue();
        } else {
            type = Constants$C2MiddlePageRefreshType.UNKNOWN.getType();
        }
        if (type == Constants$C2MiddlePageRefreshType.DOUBLE_CLICK_TAB_REFRESH.getType()) {
            return Constants$C2CardShowType.INITIATIVE_REFRESH;
        }
        if (type == Constants$C2MiddlePageRefreshType.RETURN_REFRESH.getType()) {
            return Constants$C2CardShowType.OTHER_PAGE_RETURN_REFRESH;
        }
        if (type == Constants$C2MiddlePageRefreshType.PULL_REFRESH.getType()) {
            return Constants$C2CardShowType.INITIATIVE_REFRESH;
        }
        if (type == Constants$C2MiddlePageRefreshType.HOT_OPEN.getType()) {
            return Constants$C2CardShowType.HOTSTART_REFRESH;
        }
        return Constants$C2CardShowType.NORMAL;
    }

    public static Constants$C2MiddlePageRequestType LJII(RequestType requestType, Map map) {
        int type;
        Integer num;
        if (requestType == RequestType.LOAD_MORE) {
            return Constants$C2MiddlePageRequestType.LOAD_MORE;
        }
        if (LJ(map)) {
            return Constants$C2MiddlePageRequestType.RETRY;
        }
        Object obj = map.get("refresh_type");
        if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
            type = num.intValue();
        } else {
            type = Constants$C2MiddlePageRefreshType.DOUBLE_CLICK_TAB_REFRESH.getType();
        }
        if (type == Constants$C2MiddlePageRefreshType.DOUBLE_CLICK_TAB_REFRESH.getType()) {
            return Constants$C2MiddlePageRequestType.DB_TAP;
        }
        if (type == Constants$C2MiddlePageRefreshType.PULL_REFRESH.getType()) {
            return Constants$C2MiddlePageRequestType.PULL_DOWN;
        }
        if (type == Constants$C2MiddlePageRefreshType.RETURN_REFRESH.getType()) {
            return Constants$C2MiddlePageRequestType.RETURN;
        }
        if (type == Constants$C2MiddlePageRefreshType.HOT_OPEN.getType()) {
            return Constants$C2MiddlePageRequestType.HOT_OPEN;
        }
        return Constants$C2MiddlePageRequestType.PULL_DOWN;
    }

    public static void LJIILIIL(RequestType requestType, Map map) {
        int type;
        Integer num;
        if (requestType == RequestType.LOAD_MORE) {
            return;
        }
        Object obj = map.get("refresh_type");
        if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
            type = num.intValue();
        } else {
            type = Constants$C2MiddlePageRefreshType.DOUBLE_CLICK_TAB_REFRESH.getType();
        }
        if (LJ(map)) {
            type = Constants$C2MiddlePageRefreshType.UNKNOWN.getType();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1231880i3L.LIZLLL(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("enter_from", "search_middle_page");
        eventMapBuilderNewBuilder.appendParam("refresh_type", type);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("middle_page_content_refresh", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hubble.feed.mob.MobEventsKt", "com.ss.android.ugc.aweme.hubble.feed.mob.MobEventsKt", "C2MobMiddlePageRefresh", "(I)V", ProfileManager.VERSION);
    }

    public static void LIZLLL(RequestType requestType, List list) {
        if (list.isEmpty()) {
            return;
        }
        synchronized (C1224800hrv.class) {
            int i = 0;
            if (requestType == RequestType.REFRESH) {
                LJII.set(0);
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Aweme aweme = (Aweme) obj;
                    Intrinsics.checkNotNullParameter(aweme, "<this>");
                    aweme.putOtherParams("C2_CARD_RECOMMEND_RANK", Integer.valueOf(i));
                    i = i2;
                }
                LJII.set(list.size());
            } else {
                int i3 = LJII.get();
                for (Object obj2 : list) {
                    int i4 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Aweme aweme2 = (Aweme) obj2;
                    Intrinsics.checkNotNullParameter(aweme2, "<this>");
                    aweme2.putOtherParams("C2_CARD_RECOMMEND_RANK", Integer.valueOf(i + i3));
                    i = i4;
                }
                AtomicInteger atomicInteger = LJII;
                atomicInteger.set(i3 + list.size());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("after awemeRank:");
                sb.append(atomicInteger.get());
                StringBuilderCache.release(sb);
            }
        }
    }

    @Override // X.C0ME1
    public final C09I5<C569200MDz> LIZIZ(RequestType requestType, Map<String, ? extends Object> extraParam) {
        Exception exc;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(extraParam, "extraParam");
        try {
            this.LIZIZ = LJII(requestType, extraParam).getType();
            this.LIZJ = LJI(requestType, extraParam).getType();
            if (!LJ(extraParam)) {
                LJIIJJI = false;
                PageC2FeedResponse pageC2FeedResponseLJIIIZ = LJIIIZ(requestType);
                if (pageC2FeedResponseLJIIIZ != null) {
                    return LJIIJ(pageC2FeedResponseLJIIIZ, requestType);
                }
            } else {
                LJIIJJI = true;
            }
            LJIIIIZZ = 0L;
            LJIIIZ = 0L;
            if (this.LIZIZ == Constants$C2MiddlePageRequestType.PRESS_PREFETCH.getType()) {
                this.LIZIZ = Constants$C2MiddlePageRequestType.INIT_FETCH.getType();
            }
            PageC2FeedResponse pageC2FeedResponseLJFF = LJFF(requestType);
            if (requestType == RequestType.REFRESH) {
                LJIILIIL(requestType, extraParam);
            }
            return LJIIIIZZ(pageC2FeedResponseLJFF, requestType);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hub1.f.rep.HubblePageC2FeedRepository", "ore", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                if (this.LIZIZ == Constants$C2MiddlePageRequestType.INIT_FETCH.getType()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GuessPrefetch race error: ");
                    sb.append(thM1869exceptionOrNullimpl.getMessage());
                    String strRelease = StringBuilderCache.release(sb);
                    String strValueOf = String.valueOf(this.LIZIZ);
                    HashMap map = new HashMap();
                    map.put("type", strValueOf);
                    C1231880i3L.LIZ(strRelease, map);
                }
                EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, thM1869exceptionOrNullimpl.getMessage());
                if (!(thM1869exceptionOrNullimpl instanceof Exception) || (exc = (Exception) thM1869exceptionOrNullimpl) == null) {
                    exc = new Exception("Unknown error");
                }
                objCreateFailure = C09IB.LIZ(exc);
            }
            return (C09I5) objCreateFailure;
        }
    }

    /* JADX WARN: Finally extract failed */
    public final C09I5<C569200MDz> LJIIIIZZ(PageC2FeedResponse pageC2FeedResponse, RequestType requestType) {
        int readHoldCount;
        int iIntValue;
        String imprId;
        ReentrantReadWriteLock reentrantReadWriteLock = LJIIL;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i = 0; i < readHoldCount; i++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            LJI++;
            LIZLLL = pageC2FeedResponse.LJJLIIIJLJLI();
            Integer offset = pageC2FeedResponse.getOffset();
            if (offset != null) {
                iIntValue = offset.intValue();
            } else {
                iIntValue = 0;
            }
            LJFF = iIntValue;
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.lock();
            }
            writeLock.unlock();
            LogPbBean logPb = pageC2FeedResponse.getLogPb();
            if (logPb == null || (imprId = logPb.getImprId()) == null) {
                imprId = "";
            }
            List<Aweme> feedList = pageC2FeedResponse.getFeedList();
            if (feedList != null && !feedList.isEmpty()) {
                Iterator<T> it = pageC2FeedResponse.getFeedList().iterator();
                while (it.hasNext()) {
                    LJIIL((Aweme) it.next(), imprId, requestType);
                }
                LJ = imprId;
                C1972707hK.LIZ.LJII(pageC2FeedResponse.getLogPb(), LJ);
                LIZLLL(requestType, pageC2FeedResponse.getFeedList());
                LJIIJJI(pageC2FeedResponse.getFeedList());
                return new C09I9(new C569200MDz(pageC2FeedResponse.getFeedList(), true));
            }
            return C09IB.LIZ(new Exception("feedList is empty"));
        } catch (Throwable th) {
            for (int i3 = 0; i3 < readHoldCount; i3++) {
                lock.lock();
            }
            writeLock.unlock();
            throw th;
        }
    }

    public final void LJIIL(Aweme aweme, String str, RequestType requestType) {
        int i;
        aweme.setRequestId(str);
        if (requestType == RequestType.REFRESH) {
            i = 1;
        } else {
            i = 2;
        }
        aweme.setPullType(i);
        String value = this.LIZJ;
        Intrinsics.checkNotNullParameter(value, "value");
        aweme.putOtherParams("MIDDLE_PAGE_C2_CARD_SHOW_TYPE", value);
        Lazy lazy = AwemeUpdateManager.LIZ;
        Object value2 = AwemeUpdateManager.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((IAwemeService) value2).LLIIIZ(aweme);
    }
}
